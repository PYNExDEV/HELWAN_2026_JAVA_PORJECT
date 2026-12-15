package main;

import model.Admin;
import model.Staff;
import model.User;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<User> users = new ArrayList<>();
        users.add(new Admin(1, "Ahmed Admin", "admin", "123", "A-01"));
        users.add(new Staff(2, "Helmy Staff", "staff", "1234", "C-05"));

        System.out.println("=== Metro Management - Login ===");
        System.out.print("Username: ");
        String username = input.nextLine().trim();
        System.out.print("Password: ");
        String password = input.nextLine();

        User current = null;
        for (User u : users) {
            if (u.login(username, password)) {
                current = u;
                break;
            }
        }

        if (current == null) {
            System.out.println("Wrong username or password");
            return;
        }

        System.out.println("Welcome " + current.getName());
        System.out.println("Role: " + current.getRoleName());
        System.out.println("Logged in: " + current.isLoggedin());

        if (current instanceof Admin) {
            Admin admin = (Admin) current;
            System.out.println("Admin code: " + admin.getAdminCode());
        } else if (current instanceof Staff) {
            Staff staff = (Staff) current;
            System.out.println("Counter code: " + staff.getCounterCode());
        }

        current.logout();
        System.out.println("Logged out. Logged in: " + current.isLoggedin());
    }
}