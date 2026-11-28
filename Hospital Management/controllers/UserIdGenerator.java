package controllers;

import java.io.File;
import java.util.List;
import java.util.Random;

public class UserIdGenerator {

    private static String userFilePath = "Hospital Management/controllers/data/Users.txt";
    private static final Random RANDOM = new Random();

    private static String getFilePath() {
        if (!new File("Hospital Management").exists()) {
            return "controllers/data/Users.txt";
        }
        return userFilePath;
    }

    /**
     * Generates an arbitrary (random) unique 6-digit User ID between 100000 and 999999.
     * Ensures the ID does not already exist in Users.txt.
     *
     * @return 6-digit numeric User ID as String
     */
    public static String generateArbitrary6DigitId() {
        String id;
        do {
            int num = 100000 + RANDOM.nextInt(900000);
            id = String.valueOf(num);
        } while (isIdTaken(id));

        return id;
    }

    /**
     * Returns an arbitrary unique 6-digit User ID.
     */
    public static String generateNextUserId() {
        return generateArbitrary6DigitId();
    }

    /**
     * Role-compatible method returning an arbitrary unique 6-digit User ID.
     *
     * @param role User role
     * @return 6-digit numeric User ID as String
     */
    public static String generateNextUserId(int role) {
        return generateArbitrary6DigitId();
    }

    /**
     * Checks if a User ID already exists in Users.txt.
     */
    public static boolean isIdTaken(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            return false;
        }
        List<String> lines = FileIO.readFile(getFilePath());
        for (String line : lines) {
            String uId = extractUserId(line);
            if (uId.equalsIgnoreCase(userId.trim())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Validates whether a given User ID is strictly a 6-digit number.
     */
    public static boolean isValid6DigitId(String userId) {
        return userId != null && userId.trim().matches("\\d{6}");
    }

    private static String extractUserId(String line) {
        if (line == null || line.trim().isEmpty()) {
            return "";
        }
        if (line.contains("User ID:")) {
            int start = line.indexOf("User ID:") + "User ID:".length();
            int end = line.indexOf(", ", start);
            if (end == -1) {
                end = line.length();
            }
            return line.substring(start, end).trim();
        } else {
            String[] parts = line.split(",");
            if (parts.length > 0) {
                return parts[0].trim();
            }
        }
        return "";
    }
}
