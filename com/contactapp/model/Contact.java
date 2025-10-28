package com.contactapp.model;

import java.io.Serializable;

/**
 * Contact Model
 * ----------------
 * Represents a single contact entry.
 */
public class Contact implements Serializable {
    private String id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private boolean favourite;
    private String birthday;

    // ---- Default Constructor ----
    public Contact() {
        // Empty constructor (for blank or temporary contacts)
    }

    // ---- Parameterized Constructor ----
    public Contact(String id, String name, String phone, String email,
                   String address, boolean favourite, String birthday) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.favourite = favourite;
        this.birthday = birthday;
    }

    // ---- Getters and Setters ----
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public boolean isFavourite() { return favourite; }
    public void setFavourite(boolean favourite) { this.favourite = favourite; }

    public String getBirthday() { return birthday; }
    public void setBirthday(String birthday) { this.birthday = birthday; }

    @Override
    public String toString() {
        return name + " (" + phone + ")";
    }
}
