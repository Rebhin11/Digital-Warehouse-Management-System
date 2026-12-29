package warehouse.service;

import java.util.ArrayList;

import warehouse.model.Supplier;
import warehouse.util.FileHandler;
import warehouse.util.IDGenerator;
import warehouse.util.Validator;

public class SupplierService {

    private ArrayList<Supplier> suppliers;

    public SupplierService() {
        suppliers = new ArrayList<>();
        loadSuppliers();
    }

    private void loadSuppliers() {

        ArrayList<String> records =
                FileHandler.readData("suppliers.txt");

        for (String record : records) {

            try {
                String[] data = record.split("\\|", -1);

                if (data.length == 6) {

                    Supplier supplier = new Supplier(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        data[3],
                        data[4],
                        data[5]
                    );

                    suppliers.add(supplier);
                }

            } catch (Exception e) {
                System.out.println("Invalid supplier record found.");
            }
        }
    }

    private void saveSuppliers() {

        ArrayList<String> records = new ArrayList<>();

        for (Supplier supplier : suppliers) {

            String record =
                    supplier.getSupplierId() + "|" +
                    supplier.getSupplierName() + "|" +
                    supplier.getContactPerson() + "|" +
                    supplier.getPhoneNumber() + "|" +
                    supplier.getEmail() + "|" +
                    supplier.getAddress();

            records.add(record);
        }

        FileHandler.overwriteData("suppliers.txt", records);
    }

    public boolean addSupplier(String name, String contactPerson,
                               String phone, String email,
                               String address) {

        if (!Validator.isNotEmpty(name)
                || !Validator.isNotEmpty(contactPerson)
                || !Validator.isValidPhone(phone)
                || !Validator.isValidEmail(email)
                || !Validator.isNotEmpty(address)
                || containsSeparator(name, contactPerson, email, address)) {

            System.out.println("Invalid supplier details.");
            return false;
        }

        int supplierId = IDGenerator.generateSupplierID();

        Supplier supplier = new Supplier(
            supplierId,
            name,
            contactPerson,
            phone,
            email,
            address
        );

        suppliers.add(supplier);
        saveSuppliers();

        System.out.println("Supplier added successfully!");
        System.out.println("Supplier ID: " + supplierId);

        return true;
    }

    public void displayAllSuppliers() {

        if (suppliers.isEmpty()) {
            System.out.println("No suppliers available.");
            return;
        }

        for (Supplier supplier : suppliers) {
            supplier.displaySupplier();
        }
    }

    public Supplier searchSupplierById(int supplierId) {

        for (Supplier supplier : suppliers) {

            if (supplier.getSupplierId() == supplierId) {
                return supplier;
            }
        }

        return null;
    }

    public boolean updateSupplier(int supplierId,
                                  String name,
                                  String contactPerson,
                                  String phone,
                                  String email,
                                  String address) {

        Supplier supplier = searchSupplierById(supplierId);

        if (supplier == null) {
            System.out.println("Supplier not found.");
            return false;
        }

        if (!Validator.isNotEmpty(name)
                || !Validator.isNotEmpty(contactPerson)
                || !Validator.isValidPhone(phone)
                || !Validator.isValidEmail(email)
                || !Validator.isNotEmpty(address)
                || containsSeparator(name, contactPerson, email, address)) {

            System.out.println("Invalid supplier details.");
            return false;
        }

        supplier.setSupplierName(name);
        supplier.setContactPerson(contactPerson);
        supplier.setPhoneNumber(phone);
        supplier.setEmail(email);
        supplier.setAddress(address);

        saveSuppliers();

        System.out.println("Supplier updated successfully!");
        return true;
    }

    public boolean deleteSupplier(int supplierId) {

        Supplier supplier = searchSupplierById(supplierId);

        if (supplier == null) {
            System.out.println("Supplier not found.");
            return false;
        }

        suppliers.remove(supplier);
        saveSuppliers();

        System.out.println("Supplier deleted successfully!");
        return true;
    }

    private boolean containsSeparator(String... values) {

        for (String value : values) {

            if (value.contains("|")
                    || value.contains("\n")
                    || value.contains("\r")) {
                return true;
            }
        }

        return false;
    }
}