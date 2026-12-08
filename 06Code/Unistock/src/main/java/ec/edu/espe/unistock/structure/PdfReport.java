package ec.edu.espe.unistock.structure;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.text.Normalizer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Generador mínimo de PDF (tablas con paginación) sin librerías externas. Usa
 * las fuentes estándar Helvetica / Helvetica-Bold, codificación WinAnsi (tildes
 * y ñ).
 */
public class PdfReport {

    // Anchos AFM de Helvetica y Helvetica-Bold para los caracteres 32..126 (unidades de 1/1000 em)
    private static final int[] W_REG = {278, 278, 355, 556, 556, 889, 667, 221, 333, 333, 389, 584, 278, 333, 278, 278, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 278, 278, 584, 584, 584, 556, 1015, 667, 667, 722, 722, 667, 611, 778, 722, 278, 500, 667, 556, 833, 722, 778, 667, 778, 722, 667, 611, 722, 667, 944, 667, 667, 611, 278, 278, 278, 469, 556, 222, 556, 556, 500, 556, 556, 278, 556, 556, 222, 222, 500, 222, 833, 556, 556, 556, 556, 333, 500, 278, 556, 500, 722, 500, 500, 500, 334, 260, 334, 584};
    private static final int[] W_BOLD = {278, 333, 474, 556, 556, 889, 722, 278, 333, 333, 389, 584, 278, 333, 278, 278, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 333, 333, 584, 584, 584, 611, 975, 722, 722, 722, 722, 667, 611, 778, 722, 278, 556, 722, 611, 833, 722, 778, 667, 778, 722, 667, 611, 722, 667, 944, 667, 667, 611, 333, 278, 333, 584, 556, 278, 556, 611, 556, 611, 556, 333, 611, 611, 278, 278, 556, 278, 889, 611, 611, 611, 611, 389, 556, 333, 611, 556, 778, 556, 556, 500, 389, 280, 389, 584};

    private static final Charset WIN = Charset.forName("windows-1252");
    private static final String NAVY = "0.039 0.137 0.318";
    private static final String BLUE = "0.098 0.235 0.490";
    private static final String ZEBRA = "0.937 0.953 0.973";
    private static final String TOTAL = "0.847 0.898 0.961";
    private static final String GRID = "0.80 0.84 0.90";

    private final String title;
    private final String subtitle;
    private final float pw;
    private final float ph;
    private final float margin = 36f;
    private final List<StringBuilder> pages = new ArrayList<>();
    private StringBuilder cur;
    private float y;

    public PdfReport(String title, String subtitle, boolean landscape) {
        this.title = title;
        this.subtitle = subtitle;
        this.pw = landscape ? 842f : 595f;
        this.ph = landscape ? 595f : 842f;
        newPage(true);
    }

    /**
     * Párrafo de texto simple (una línea).
     */
    public void heading(String text) {
        ensure(34);
        y -= 8;
        text(margin, y - 12, text, true, 12, NAVY);
        y -= 22;
    }

    public void note(String text) {
        ensure(16);
        text(margin, y - 9, text, false, 9, "0.35 0.40 0.48");
        y -= 15;
    }

    /**
     * @param weights proporción del ancho de cada columna
     * @param right true = alinear a la derecha (números)
     * @param totals fila final en negrita (puede ser null)
     */
    public void table(String[] headers, float[] weights, boolean[] right, List<String[]> rows, String[] totals) {
        float usable = pw - 2 * margin;
        float sum = 0;
        for (float w : weights) {
            sum += w;
        }
        float[] cw = new float[weights.length];
        for (int i = 0; i < cw.length; i++) {
            cw[i] = usable * weights[i] / sum;
        }
        drawHeader(headers, cw, right);
        int n = 0;
        for (String[] row : rows) {
            if (y - 18 < margin + 24) {
                newPage(false);
                drawHeader(headers, cw, right);
            }
            if (n++ % 2 == 1) {
                rect(margin, y - 18, usable, 18, ZEBRA);
            }
            drawRow(row, cw, right, false);
            line(margin, y - 18, margin + usable, y - 18);
            y -= 18;
        }
        if (rows.isEmpty()) {
            ensure(24);
            text(margin + 6, y - 14, "Sin registros para mostrar.", false, 9, "0.35 0.40 0.48");
            y -= 24;
        }
        if (totals != null) {
            ensure(24);
            rect(margin, y - 20, usable, 20, TOTAL);
            drawRowAt(totals, cw, right, true, y - 14);
            y -= 20;
        }
        y -= 6;
    }

    public void save(File file) throws IOException {
        List<byte[]> streams = new ArrayList<>();
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        for (int i = 0; i < pages.size(); i++) {
            StringBuilder sb = new StringBuilder(pages.get(i));
            cur = sb;
            line(margin, margin - 8, pw - margin, margin - 8);
            text(margin, margin - 20, "UniStock - Uniformes y Papelería  |  Generado: " + stamp, false, 8, "0.35 0.40 0.48");
            String pg = "Página " + (i + 1) + " de " + pages.size();
            text(pw - margin - width(pg, false, 8), margin - 20, pg, false, 8, "0.35 0.40 0.48");
            streams.add(sb.toString().getBytes(StandardCharsets.ISO_8859_1));
        }
        // objetos: 1 catálogo, 2 páginas, 3 Helvetica, 4 Helvetica-Bold, luego (página, contenido) por página
        List<byte[]> objs = new ArrayList<>();
        objs.add("<< /Type /Catalog /Pages 2 0 R >>".getBytes(StandardCharsets.ISO_8859_1));
        StringBuilder kids = new StringBuilder();
        for (int i = 0; i < streams.size(); i++) {
            kids.append(5 + 2 * i).append(" 0 R ");
        }
        objs.add(("<< /Type /Pages /Count " + streams.size() + " /Kids [" + kids + "] >>").getBytes(StandardCharsets.ISO_8859_1));
        objs.add("<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica /Encoding /WinAnsiEncoding >>".getBytes(StandardCharsets.ISO_8859_1));
        objs.add("<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica-Bold /Encoding /WinAnsiEncoding >>".getBytes(StandardCharsets.ISO_8859_1));
        for (int i = 0; i < streams.size(); i++) {
            objs.add(("<< /Type /Page /Parent 2 0 R /MediaBox [0 0 " + pw + " " + ph + "] /Resources << /Font << /F1 3 0 R /F2 4 0 R >> >> /Contents "
                    + (6 + 2 * i) + " 0 R >>").getBytes(StandardCharsets.ISO_8859_1));
            ByteArrayOutputStream o = new ByteArrayOutputStream();
            o.write(("<< /Length " + streams.get(i).length + " >>\nstream\n").getBytes(StandardCharsets.ISO_8859_1));
            o.write(streams.get(i));
            o.write("\nendstream".getBytes(StandardCharsets.ISO_8859_1));
            objs.add(o.toByteArray());
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        out.write("%PDF-1.4\n".getBytes(StandardCharsets.ISO_8859_1));
        int[] offsets = new int[objs.size()];
        for (int i = 0; i < objs.size(); i++) {
            offsets[i] = out.size();
            out.write(((i + 1) + " 0 obj\n").getBytes(StandardCharsets.ISO_8859_1));
            out.write(objs.get(i));
            out.write("\nendobj\n".getBytes(StandardCharsets.ISO_8859_1));
        }
        int xref = out.size();
        StringBuilder x = new StringBuilder("xref\n0 " + (objs.size() + 1) + "\n0000000000 65535 f \n");
        for (int off : offsets) {
            x.append(String.format("%010d 00000 n \n", off));
        }
        x.append("trailer\n<< /Size ").append(objs.size() + 1).append(" /Root 1 0 R >>\nstartxref\n").append(xref).append("\n%%EOF");
        out.write(x.toString().getBytes(StandardCharsets.ISO_8859_1));
        Files.write(file.toPath(), out.toByteArray());
    }

    // ---------------------------------------------------------------- internos
    private void newPage(boolean first) {
        cur = new StringBuilder();
        pages.add(cur);
        if (first) {
            rect(0, ph - 70, pw, 70, NAVY);
            text(margin, ph - 38, "UniStock", true, 22, "1 1 1");
            text(margin, ph - 56, "Uniformes y Papelería", false, 9, "0.80 0.87 0.96");
            String right = "Reporte";
            text(pw - margin - width(right, true, 11), ph - 38, right, true, 11, "0.96 0.65 0.14");
            y = ph - 70 - 22;
            text(margin, y - 14, title, true, 16, NAVY);
            y -= 24;
            if (subtitle != null && !subtitle.isBlank()) {
                text(margin, y - 8, subtitle, false, 9, "0.35 0.40 0.48");
                y -= 16;
            }
            y -= 8;
        } else {
            rect(0, ph - 28, pw, 28, NAVY);
            text(margin, ph - 18, "UniStock  -  " + title, true, 10, "1 1 1");
            y = ph - 28 - 18;
        }
    }

    private void ensure(float h) {
        if (y - h < margin + 24) {
            newPage(false);
        }
    }

    private void drawHeader(String[] headers, float[] cw, boolean[] right) {
        ensure(60);
        float usable = pw - 2 * margin;
        rect(margin, y - 20, usable, 20, BLUE);
        drawRowAt(headers, cw, right, true, y - 14, "1 1 1");
        y -= 20;
    }

    private void drawRow(String[] row, float[] cw, boolean[] right, boolean bold) {
        drawRowAt(row, cw, right, bold, y - 12, "0.10 0.14 0.22");
    }

    private void drawRowAt(String[] row, float[] cw, boolean[] right, boolean bold, float ty) {
        drawRowAt(row, cw, right, bold, ty, NAVY);
    }

    private void drawRowAt(String[] row, float[] cw, boolean[] right, boolean bold, float ty, String color) {
        float x = margin;
        for (int i = 0; i < cw.length && i < row.length; i++) {
            String t = fit(row[i] == null ? "" : row[i], cw[i] - 12, bold, 9);
            float tx = right[i] ? x + cw[i] - 6 - width(t, bold, 9) : x + 6;
            text(tx, ty, t, bold, 9, color);
            x += cw[i];
        }
    }

    private String fit(String s, float max, boolean bold, float size) {
        if (width(s, bold, size) <= max) {
            return s;
        }
        String t = s;
        while (t.length() > 1 && width(t + "...", bold, size) > max) {
            t = t.substring(0, t.length() - 1);
        }
        return t + "...";
    }

    static float width(String s, boolean bold, float size) {
        int[] w = bold ? W_BOLD : W_REG;
        String base = Normalizer.normalize(s, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        float total = 0;
        for (char c : base.toCharArray()) {
            total += (c >= 32 && c <= 126) ? w[c - 32] : 556;
        }
        return total * size / 1000f;
    }

    private void text(float x, float yy, String s, boolean bold, float size, String rgb) {
        String enc = new String(s.getBytes(WIN), StandardCharsets.ISO_8859_1)
                .replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)");
        cur.append(rgb).append(" rg BT /").append(bold ? "F2" : "F1").append(' ').append(size)
                .append(" Tf ").append(f(x)).append(' ').append(f(yy)).append(" Td (").append(enc).append(") Tj ET\n");
    }

    private void rect(float x, float yy, float w, float h, String rgb) {
        cur.append(rgb).append(" rg ").append(f(x)).append(' ').append(f(yy)).append(' ')
                .append(f(w)).append(' ').append(f(h)).append(" re f\n");
    }

    private void line(float x1, float y1, float x2, float y2) {
        cur.append(GRID).append(" RG 0.5 w ").append(f(x1)).append(' ').append(f(y1)).append(" m ")
                .append(f(x2)).append(' ').append(f(y2)).append(" l S\n");
    }

    private static String f(float v) {
        return String.format(java.util.Locale.US, "%.2f", v);
    }
}
