package ec.edu.espe.unistock.controller;

import ec.edu.espe.unistock.structure.SimpleList;

/**
 *
 * @author Dennis Criollo, Leslye Cuichan, Francisco Demera, Byte & Fabric Devs,
 * @ESPE
 */
public class UniformController {

    private final CatalogController catalogController;

    public UniformController() {
        this.catalogController = new CatalogController();
    }

    public void registerSize(String size) {
        catalogController.addByIndex(3, size);
    }

    public boolean existsSize(String size) {
        if (size == null) {
            return false;
        }
        SimpleList<String> list = catalogController.getByIndex(3);
        list.resetIteration();
        while (list.hasNext()) {
            if (list.next().equalsIgnoreCase(size.trim())) {
                return true;
            }
        }
        return false;
    }

    public void registerSchool(String school) {
        catalogController.addByIndex(2, school);
    }

    public boolean existsSchool(String school) {
        if (school == null) {
            return false;
        }
        SimpleList<String> list = catalogController.getByIndex(2);
        list.resetIteration();
        while (list.hasNext()) {
            if (list.next().equalsIgnoreCase(school.trim())) {
                return true;
            }
        }
        return false;
    }

    public SimpleList<String> getRegisteredSizes() {
        return catalogController.getByIndex(3);
    }

    public SimpleList<String> getRegisteredSchools() {
        return catalogController.getByIndex(2);
    }
}
