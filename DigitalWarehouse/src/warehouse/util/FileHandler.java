package warehouse.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileHandler {

    private static final String DATA_FOLDER = "data/";

    public static void initializeFiles() {

        File folder = new File(DATA_FOLDER);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String[] fileNames = {
            "users.txt",
            "products.txt",
            "suppliers.txt",
            "orders.txt",
            "transactions.txt"
        };

        for (String fileName : fileNames) {

            File file = new File(DATA_FOLDER + fileName);

            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (IOException e) {
                System.out.println("Error creating file: " + fileName);
            }
        }
    }

    public static void writeData(String fileName, String data) {

        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(DATA_FOLDER + fileName, true))) {

            writer.write(data);
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error writing data: " + e.getMessage());
        }
    }

    public static ArrayList<String> readData(String fileName) {

        ArrayList<String> dataList = new ArrayList<>();

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(DATA_FOLDER + fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    dataList.add(line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading data: " + e.getMessage());
        }

        return dataList;
    }

    public static void overwriteData(String fileName, ArrayList<String> dataList) {

        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(DATA_FOLDER + fileName, false))) {

            for (String data : dataList) {
                writer.write(data);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error updating file: " + e.getMessage());
        }
    }
}