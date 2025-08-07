package myproject;

import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name;
    String phone;
    String email;
    String address;

    Contact(String name, String phone, String email, String address) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    void display() {
        System.out.println("Name   : " + name);
        System.out.println("Phone  : " + phone);
        System.out.println("Email  : " + email);
        System.out.println("Address: " + address);
        System.out.println("-------------------------");
    }
}

public class ContactManager {
    static ArrayList<Contact> contactList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n------ Contact Management System ------");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact by Phone");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addContact();
                    break;
                case 2:
                    viewContacts();
                    break;
                case 3:
                    searchContact();
                    break;
                case 4:
                    deleteContact();
                    break;
                case 5:
                    System.out.println("Thank you! Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);
    }

    static void addContact() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        Contact c = new Contact(name, phone, email, address);
        contactList.add(c);
        System.out.println("Contact added successfully!");
    }

    static void viewContacts() {
        if (contactList.isEmpty()) {
            System.out.println("No contacts to display.");
        } else {
            for (Contact c : contactList) {
                c.display();
            }
        }
    }

    static void searchContact() {
        System.out.print("Enter phone number to search: ");
        String phone = sc.nextLine();
        boolean found = false;

        for (Contact c : contactList) {
            if (c.phone.equals(phone)) {
                System.out.println("Contact Found:");
                c.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Contact not found!");
        }
    }

    static void deleteContact() {
        System.out.print("Enter phone number to delete: ");
        String phone = sc.nextLine();
        boolean removed = false;

        for (Contact c : contactList) {
            if (c.phone.equals(phone)) {
                contactList.remove(c);
                System.out.println("Contact deleted successfully.");
                removed = true;
                break;
            }
        }

        if (!removed) {
            System.out.println("Contact not found!");
        }
    }
}