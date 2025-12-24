package todolist;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class contact {
    private String name;
    private String phoneNumber;

    public contact(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "Tên: " + name + ", Số điện thoại: " + phoneNumber;
    }
}

