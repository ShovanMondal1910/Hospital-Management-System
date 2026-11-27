package controllers;

import models.Admin;
import java.io.File;

public class AdminController {

    private String filePath = "Hospital Management/controllers/data/Admins.txt";

    public AdminController() {
        // Adjust path if run from inside the "Hospital Management" directory
        if (!new File("Hospital Management").exists()) {
            filePath = "controllers/data/Admins.txt";
        }
    }

    public boolean addAdmin(Admin admin) {
        if (admin == null) {
            return false;
        }
        return FileIO.appendToFile(filePath, admin.toStringAdmin());
    }
}
