package com.example.studentlist;

public class Student {
    private String id;
    private String name;
    private String phone;
    private String address;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.phone = "";
        this.address = "";
    }

    public Student(String id, String name, String phone, String address) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.address = address;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
