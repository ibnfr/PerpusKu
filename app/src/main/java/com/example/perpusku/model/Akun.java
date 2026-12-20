package com.example.perpusku.model;

/** Data akun yang bisa login ke aplikasi. */
public class Akun {

    private final String username;
    private final String password;
    private final String nama;
    private final String status; // "Admin" atau "User"

    public Akun(String username, String password, String nama, String status) {
        this.username = username;
        this.password = password;
        this.nama = nama;
        this.status = status;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getNama() { return nama; }
    public String getStatus() { return status; }
}
