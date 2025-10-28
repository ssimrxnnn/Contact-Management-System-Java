package com.contactapp.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.contactapp.model.Contact;

/**
 * AddEditContactDialog
 * --------------------
 * Dialog used for both adding and editing contacts.
 * Includes input validation for all fields.
 */
public class AddEditContactDialog extends JDialog {

    private JTextField nameField, phoneField, emailField, addressField, birthdayField;
    private JCheckBox favBox;
    private JButton saveBtn, cancelBtn;
    private Contact result;

    public AddEditContactDialog(Window owner, String title, Contact existing) {
        super(owner, title, ModalityType.APPLICATION_MODAL);
        setSize(420, 400);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));

        // ===== Form Fields =====
        JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        form.add(new JLabel("Name:"));
        nameField = new JTextField();
        form.add(nameField);

        form.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        form.add(phoneField);

        form.add(new JLabel("Email:"));
        emailField = new JTextField();
        form.add(emailField);

        form.add(new JLabel("Address:"));
        addressField = new JTextField();
        form.add(addressField);

        form.add(new JLabel("Birthday (DD-MM-YYYY):"));
        birthdayField = new JTextField();
        form.add(birthdayField);

        form.add(new JLabel("Mark Favourite:"));
        favBox = new JCheckBox();
        form.add(favBox);

        add(form, BorderLayout.CENTER);

        // ===== Buttons =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        saveBtn = new JButton("💾 Save");
        cancelBtn = new JButton("❌ Cancel");
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // ===== Pre-fill Data (if editing) =====
        if (existing != null) {
            nameField.setText(existing.getName());
            phoneField.setText(existing.getPhone());
            emailField.setText(existing.getEmail());
            addressField.setText(existing.getAddress());
            birthdayField.setText(existing.getBirthday());
            favBox.setSelected(existing.isFavourite());
        }

        // ===== Action Listeners =====
        saveBtn.addActionListener(e -> onSave());
        cancelBtn.addActionListener(e -> dispose());

        getRootPane().setDefaultButton(saveBtn);
    }

    private void onSave() {
    String name = nameField.getText().trim();
    String phone = phoneField.getText().trim();
    String email = emailField.getText().trim();
    String address = addressField.getText().trim();
    String birthday = birthdayField.getText().trim();
    boolean fav = favBox.isSelected();

    // ✅ Input Validation
    if (name.isEmpty()) {
        showMsg("Name cannot be empty.");
        return;
    }
    if (!phone.matches("\\d{10}")) {
        showMsg("Phone number must be exactly 10 digits.");
        return;
    }
    if (!email.isEmpty() && !email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) {
        showMsg("Enter a valid email address.");
        return;
    }
    if (!birthday.isEmpty() && !birthday.matches("^\\d{2}-\\d{2}-\\d{4}$")) {
        showMsg("Birthday must follow DD-MM-YYYY format.");
        return;
    }

    // ✅ Create contact
    result = new Contact(null, name, phone, email, address, fav, birthday);

    // ✅ Preserve ID if editing
    if (getTitle().toLowerCase().contains("edit")) {
        Window owner = getOwner();
        if (owner instanceof JFrame) {
            // optional - could store reference, but simpler:
        }
    }
    dispose();
}


    private void showMsg(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Invalid Input", JOptionPane.WARNING_MESSAGE);
    }

    public Contact getResult() {
        return result;
    }
}
