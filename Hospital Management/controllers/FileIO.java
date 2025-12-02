package controllers;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileIO {

    public static List<String> readFile(String filePath) {
        List<String> lines = new ArrayList<>();
        
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                file.createNewFile();
                return lines;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
            reader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return lines;
    }

    public static boolean writeFile(String filePath, List<String> lines) {
        try {
            FileWriter writer = new FileWriter(filePath, false);
            BufferedWriter buffer = new BufferedWriter(writer);
            
            for (String line : lines) {
                buffer.write(line);
                buffer.newLine();
            }
            
            buffer.close();
            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean appendToFile(String filePath, String data) {
        try {
            FileWriter writer = new FileWriter(filePath, true);
            BufferedWriter buffer = new BufferedWriter(writer);
            
            buffer.write(data);
            buffer.newLine();
            buffer.close();
            
            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean fileExists(String filePath) {
        File file = new File(filePath);
        return file.exists();
    }

    public static boolean createFile(String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                file.createNewFile();
                return true;
            }
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
