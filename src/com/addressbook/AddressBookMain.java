package com.addressbook;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AddressBookMain {

    // Dictionary: Address Book Name -> AddressBook object
    private static Map<String, AddressBook> addressBookMap = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===== Address Book System =====");
            System.out.println("1. Create New Address Book");
            System.out.println("2. Use Existing Address Book");
            System.out.println("3. List Address Books");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    createNewAddressBook(sc);
                    break;
                case 2:
                    useExistingAddressBook(sc);
                    break;
                case 3:
                    listAddressBooks();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // UC6: create a new AddressBook with unique name
    private static void createNewAddressBook(Scanner sc) {
        System.out.print("Enter new Address Book name: ");
        String name = sc.nextLine();

        if (addressBookMap.containsKey(name)) {
            System.out.println("Address Book with this name already exists.");
            return;
        }

        AddressBook addressBook = new AddressBook();
        addressBookMap.put(name, addressBook);
        System.out.println("Address Book '" + name + "' created.");
    }

    // UC6: list all existing address books
    private static void listAddressBooks() {
        if (addressBookMap.isEmpty()) {
            System.out.println("No Address Books created yet.");
            return;
        }

        System.out.println("Existing Address Books:");
        for (String name : addressBookMap.keySet()) {
            System.out.println("- " + name);
        }
    }

    // UC1–UC5 logic moved into a submenu that works on ONE selected AddressBook
    private static void useExistingAddressBook(Scanner sc) {
        if (addressBookMap.isEmpty()) {
            System.out.println("No Address Books available. Create one first.");
            return;
        }

        System.out.print("Enter Address Book name to use: ");
        String name = sc.nextLine();

        AddressBook addressBook = addressBookMap.get(name);
        if (addressBook == null) {
            System.out.println("No Address Book found with name: " + name);
            return;
        }

        System.out.println("Now using Address Book: " + name);

        while (true) {
            System.out.println("----- Menu for Address Book: " + name + " -----");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Show All Contacts");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    ContactPerson c = createContactFromConsole(sc);
                    addressBook.addContact(c);
                    break;
                case 2:
                    System.out.println("Enter first name of contact to edit: ");
                    String nameToEdit = sc.nextLine();
                    addressBook.editContact(nameToEdit, sc);
                    break;
                case 3:
                    System.out.println("Enter first name of contact to delete: ");
                    String nameToDelete = sc.nextLine();
                    addressBook.deleteContact(nameToDelete);
                    break;
                case 4:
                    addressBook.showAllContacts();
                    break;
                case 5:
                    return; // go back to main menu
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // same method as previous
    private static ContactPerson createContactFromConsole(Scanner sc) {
        System.out.println("Enter First Name: ");
        String firstName = sc.nextLine();
        System.out.println("Enter Last Name: ");
        String lastName = sc.nextLine();
        System.out.println("Enter Address: ");
        String address = sc.nextLine();
        System.out.println("Enter City: ");
        String city = sc.nextLine();
        System.out.println("Enter State: ");
        String state = sc.nextLine();
        System.out.println("Enter Zip: ");
        String zip = sc.nextLine();
        System.out.println("Enter Phone Number: ");
        String phoneNumber = sc.nextLine();
        System.out.println("Enter Email: ");
        String email = sc.nextLine();

        return new ContactPerson(firstName, lastName, address,
                city, state, zip, phoneNumber, email);
    }
}
