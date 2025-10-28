package com.contactapp.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.List;
import com.contactapp.model.Contact;
import com.contactapp.service.ContactService;

/**
 * MainFrame — main application window.
 * 
 * Features included (all syllabus-safe):
 * ✅ Splash screen on startup
 * ✅ Clean pastel UI with white toolbar
 * ✅ Emoji buttons with tooltips
 * ✅ Add / Edit / Delete / Favourite toggle
 * ✅ Real-time search (filters as you type)
 * ✅ Sort + Export + Contact counter
 * ✅ Error handling and field validations
 */
public class MainFrame extends JFrame implements ActionListener {

    private final ContactService service;
    private final ViewContactsPanel viewPanel;
    private final JTextField searchField;
    private final JButton addBtn, editBtn, deleteBtn, favBtn, sortBtn, searchBtn, exportBtn;

    public MainFrame() throws Exception {

        // ==== SPLASH SCREEN ====
        JWindow splash = new JWindow();
        JLabel splashLabel = new JLabel("Contact Management System", SwingConstants.CENTER);
        splashLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        splashLabel.setForeground(Color.DARK_GRAY);
        splash.getContentPane().setBackground(Color.WHITE);
        splash.getContentPane().add(splashLabel, BorderLayout.CENTER);
        splash.setSize(500, 200);
        splash.setLocationRelativeTo(null);
        splash.setVisible(true);
        Thread.sleep(1500);
        splash.dispose();

        // ==== WINDOW SETTINGS ====
        setTitle("Contact Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ==== TOOLBAR (white background) ====
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        toolbar.setBackground(Color.WHITE);

        addBtn = new JButton("➕ Add");
        editBtn = new JButton("✏️ Edit");
        deleteBtn = new JButton("🗑 Delete");
        favBtn = new JButton("⭐ Toggle Favourite");
        sortBtn = new JButton("🔃 Sort");
        searchField = new JTextField(20);
        searchBtn = new JButton("🔍 Search");
        exportBtn = new JButton("💾 Export");

        // Tooltips for better presentation
        addBtn.setToolTipText("Add a new contact");
        editBtn.setToolTipText("Edit selected contact");
        deleteBtn.setToolTipText("Delete selected contact");
        favBtn.setToolTipText("Mark or unmark as Favourite");
        sortBtn.setToolTipText("Sort contacts alphabetically");
        searchBtn.setToolTipText("Click to search manually");
        exportBtn.setToolTipText("Export contacts to CSV & TXT");

        // Add components neatly
        toolbar.add(addBtn);
        toolbar.add(editBtn);
        toolbar.add(deleteBtn);
        toolbar.add(favBtn);
        toolbar.add(sortBtn);
        toolbar.add(new JLabel("Search:"));
        toolbar.add(searchField);
        toolbar.add(searchBtn);
        toolbar.add(exportBtn);
        add(toolbar, BorderLayout.NORTH);

        // ==== CORE PANEL ====
        service = new ContactService();
        viewPanel = new ViewContactsPanel(service);
        add(viewPanel, BorderLayout.CENTER);

        // ==== STATUS BAR ====
        JLabel status = new JLabel("Contacts Loaded: " + service.getAllContacts().size());
        status.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(status, BorderLayout.SOUTH);

        // ==== ACTIONS ====
        addBtn.addActionListener(this);
        editBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        favBtn.addActionListener(this);
        sortBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        exportBtn.addActionListener(this);

        // ==== REAL-TIME SEARCH ====
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String query = searchField.getText().trim().toLowerCase();
                viewPanel.displayFiltered(service.searchByName(query));
            }
        });

        setVisible(true);
    }

   @Override
public void actionPerformed(ActionEvent e) {
    try {
        if (e.getSource() == addBtn) {
            AddEditContactDialog dialog = new AddEditContactDialog(this, "Add Contact", null);
            dialog.setVisible(true); // 👈 Make sure dialog actually opens
            Contact c = dialog.getResult();
            if (c != null) {
                service.addContact(c);
                showMsg("Contact added successfully!");
                viewPanel.refresh(); // 👈 Instant update
            }
        } 
        else if (e.getSource() == editBtn) {
            Contact selected = viewPanel.getSelectedContact();
            if (selected != null) {
                AddEditContactDialog dialog = new AddEditContactDialog(this, "Edit Contact", selected);
                dialog.setVisible(true); // 👈 Make sure dialog opens
                Contact updated = dialog.getResult();
                if (updated != null) {
                    updated.setId(selected.getId()); // 👈 Preserve ID for editing
                    service.updateContact(updated);
                    showMsg("Contact updated successfully!");
                    viewPanel.refresh(); // 👈 Instant refresh
                }
            } else {
                showMsg("Please select a contact to edit.");
            }
        } 
        else if (e.getSource() == deleteBtn) {
            Contact selected = viewPanel.getSelectedContact();
            if (selected != null) {
                service.deleteContact(selected.getId());
                showMsg("Contact deleted successfully!");
                viewPanel.refresh();
            } else showMsg("Select a contact to delete.");
        } 
        else if (e.getSource() == favBtn) {
            Contact selected = viewPanel.getSelectedContact();
            if (selected != null) {
                service.toggleFavourite(selected.getId());
                viewPanel.refresh();
            } else showMsg("Select a contact to toggle favourite.");
        } 
        else if (e.getSource() == sortBtn) {
            viewPanel.displaySorted();
        } 
        else if (e.getSource() == searchBtn) {
            String query = searchField.getText().trim().toLowerCase();
            viewPanel.displayFiltered(service.searchByName(query));
        } 
        else if (e.getSource() == exportBtn) {
            service.exportContacts();
            showMsg("Contacts exported successfully!");
        }

    } catch (IOException ex) {
        showError(ex);
    } catch (Exception ex) {
        showError(ex);
    }
}

    private void showMsg(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    private void showError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ==== MAIN ====
    public static void main(String[] args) {
        try {
            new MainFrame();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
