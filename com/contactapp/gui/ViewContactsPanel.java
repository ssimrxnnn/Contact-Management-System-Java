package com.contactapp.gui;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.io.IOException;
import java.util.List;

import com.contactapp.model.Contact;
import com.contactapp.service.ContactService;

/**
 * ViewContactsPanel
 * -----------------
 * Displays all contacts in a table and provides methods for
 * refreshing, sorting, deleting, searching, and filtering.
 */
public class ViewContactsPanel extends JPanel {

    private final ContactService service;
    private final JTable table;
    private final DefaultTableModel model;

    public ViewContactsPanel(ContactService service) {
    this.service = service;
    setLayout(new BorderLayout(10, 10));

    String[] columns = {"ID", "Name", "Phone", "Email", "Address", "Favourite", "Birthday"};
    model = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };

    table = new JTable(model);
    table.setRowHeight(24);
    table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    add(new JScrollPane(table), BorderLayout.CENTER);

    // ---- Hide ID Column visually but keep it for logic ----
    table.removeColumn(table.getColumnModel().getColumn(0));

    refresh();
}

    // ---- Refreshes all contacts in table ----
    public void refresh() {
        try {
            model.setRowCount(0);
            List<Contact> list = service.getAllContacts();
            for (Contact c : list) addRow(c);
        } catch (Exception e) {
            showError(e);
        }
    }

    // ---- Adds a contact to the table ----
    private void addRow(Contact c) {
        model.addRow(new Object[] {
                c.getId(),
                c.getName(),
                c.getPhone(),
                c.getEmail(),
                c.getAddress(),
                c.isFavourite() ? "⭐" : "",
                c.getBirthday()
        });
    }

    // ---- Returns the selected contact ----
    public Contact getSelectedContact() {
        int row = table.getSelectedRow();
        if (row == -1) return null;

        Contact c = new Contact();
        c.setId((String) model.getValueAt(row, 0));
        c.setName((String) model.getValueAt(row, 1));
        c.setPhone((String) model.getValueAt(row, 2));
        c.setEmail((String) model.getValueAt(row, 3));
        c.setAddress((String) model.getValueAt(row, 4));
        c.setFavourite("⭐".equals(model.getValueAt(row, 5)));
        c.setBirthday((String) model.getValueAt(row, 6));
        return c;
    }

    // ---- Display a specific filtered list ----
    public void displayFiltered(List<Contact> list) {
        model.setRowCount(0);
        for (Contact c : list) addRow(c);
    }

    // ---- Display sorted contacts (persistent order) ----
    public void displaySorted() {
        try {
            List<Contact> sorted = service.getSortedContacts();
            model.setRowCount(0);
            for (Contact c : sorted) addRow(c);
            showMsg("Contacts sorted alphabetically.");
        } catch (Exception e) {
            showError(e);
        }
    }

    // ---- Utility message helpers ----
    private void showMsg(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    private void showError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
