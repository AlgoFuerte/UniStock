package ec.edu.espe.unistock.controller;

import ec.edu.espe.unistock.structure.SimpleList;

/**
 *
 * @author Dennis Criollo, Leslye Cuichan, Francisco Demera, Byte & Fabric Devs,
 * @ESPE
 */
public class StationeryController {

    private final CatalogController catalogController;

    public StationeryController() {
        this.catalogController = new CatalogController();
    }

    public void registerBrand(String brand) {
        catalogController.addByIndex(0, brand);
    }

    public boolean existsBrand(String brand) {
        if (brand == null) {
            return false;
        }
        SimpleList<String> list = catalogController.getByIndex(0);
        list.resetIteration();
        while (list.hasNext()) {
            if (list.next().equalsIgnoreCase(brand.trim())) {
                return true;
            }
        }
        return false;
    }

    public void registerType(String type) {
        catalogController.addByIndex(1, type);
    }

    public boolean existsType(String type) {
        if (type == null) {
            return false;
        }
        SimpleList<String> list = catalogController.getByIndex(1);
        list.resetIteration();
        while (list.hasNext()) {
            if (list.next().equalsIgnoreCase(type.trim())) {
                return true;
            }
        }
        return false;
    }

    public SimpleList<String> getRegisteredBrands() {
        return catalogController.getByIndex(0);
    }

    public SimpleList<String> getRegisteredTypes() {
        return catalogController.getByIndex(1);
    }
}
