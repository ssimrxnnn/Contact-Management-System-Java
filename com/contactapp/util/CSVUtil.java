package com.contactapp.util;

import com.contactapp.model.Contact;
import java.io.*;
import java.util.*;

/**
 * CSVUtil
 * -------
 * Utility class to export contact data to CSV and text formats.
 * Demonstrates package creation and modular design.
 */
public class CSVUtil {

    public static void exportToCSV(String filename, List<Contact> contacts) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Contact c : contacts) {
                bw.write(String.join(",", Arrays.asList(
                        c.getId(), c.getName(), c.getPhone(), c.getEmail(),
                        c.getAddress(), String.valueOf(c.isFavourite()), c.getBirthday()
                )));
                bw.newLine();
            }
        }
    }

    public static void exportToText(String filename, List<Contact> contacts) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            bw.write("------ CONTACT LIST ------\n\n");
            for (Contact c : contacts) {
                bw.write("Name: " + c.getName() + "\n");
                bw.write("Phone: " + c.getPhone() + "\n");
                bw.write("Email: " + c.getEmail() + "\n");
                bw.write("Address: " + c.getAddress() + "\n");
                bw.write("Favourite: " + (c.isFavourite() ? "Yes" : "No") + "\n");
                bw.write("Birthday: " + c.getBirthday() + "\n");
                bw.write("--------------------------\n\n");
            }
        }
    }
}
