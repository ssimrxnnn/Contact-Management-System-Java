package com.contactapp.service;

import com.contactapp.model.Contact;
import com.contactapp.util.CSVUtil;
import java.io.*;
import java.util.*;

/**
 * ContactService
 * --------------
 * Handles contact management, storage, and export.
 */
public class ContactService {

    private static final String FILE_PATH = "contacts.csv";
    private final List<Contact> contacts = new ArrayList<>();

    public ContactService() {
        loadContacts();
    }

    // ---- Fetch All Contacts ----
    public List<Contact> getAllContacts() {
        return new ArrayList<>(contacts);
    }

    // ---- Add New Contact ----
    public void addContact(Contact c) throws IOException {
        if (c.getId() == null || c.getId().isEmpty()) {
            c.setId(UUID.randomUUID().toString());
        }
        contacts.add(c);
        saveContacts();
    }

    // ---- Update Existing Contact ----
    public void updateContact(Contact updated) throws IOException {
        for (int i = 0; i < contacts.size(); i++) {
            Contact existing = contacts.get(i);
            if (existing.getId().equals(updated.getId())) {
                contacts.set(i, updated);
                saveContacts();
                return;
            }
        }
        System.err.println("⚠ Contact not found for update: " + updated.getId());
    }

    // ---- Delete Contact ----
    public void deleteContact(String id) throws IOException {
        contacts.removeIf(c -> c.getId().equals(id));
        saveContacts();
    }

    // ---- Toggle Favourite ----
    public void toggleFavourite(String id) throws IOException {
        for (Contact c : contacts) {
            if (c.getId().equals(id)) {
                c.setFavourite(!c.isFavourite());
                break;
            }
        }
        saveContacts();
    }

    // ---- Search Contacts ----
    public List<Contact> searchByName(String query) {
        if (query == null || query.isEmpty()) return getAllContacts();
        List<Contact> result = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(query.toLowerCase()) ||
                c.getPhone().contains(query)) {
                result.add(c);
            }
        }
        return result;
    }

    // ---- Sort Alphabetically ----
    public List<Contact> getSortedContacts() {
        List<Contact> sorted = new ArrayList<>(contacts);
        sorted.sort(Comparator.comparing(Contact::getName, String.CASE_INSENSITIVE_ORDER));
        return sorted;
    }

    // ---- Save Contacts to CSV ----
    private void saveContacts() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Contact c : contacts) {
                bw.write(String.join(",", Arrays.asList(
                        c.getId(),
                        c.getName(),
                        c.getPhone(),
                        c.getEmail(),
                        c.getAddress(),
                        String.valueOf(c.isFavourite()),
                        c.getBirthday()
                )));
                bw.newLine();
            }
        }
    }

    // ---- Load Contacts from CSV ----
    private void loadContacts() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                if (p.length >= 7) {
                    contacts.add(new Contact(
                            p[0], p[1], p[2], p[3], p[4],
                            Boolean.parseBoolean(p[5]), p[6]
                    ));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading contacts: " + e.getMessage());
        }
    }

    // ---- Export to CSV + Text ----
    public void exportContacts() throws IOException {
        CSVUtil.exportToCSV("exported_contacts.csv", contacts);
        CSVUtil.exportToText("exported_contacts.txt", contacts);
    }
}
