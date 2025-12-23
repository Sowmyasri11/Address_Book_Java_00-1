package com.addressbook;

import java.util.Scanner;

public class AddressBookMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AddressBook addressBook = new AddressBook();

        while (true) {
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Show All");
            System.out.println("5. Exit");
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
                    // UC4
                    System.out.println("Enter first name of contact to delete: ");
                    String nameToDelete = sc.nextLine();
                    addressBook.deleteContact(nameToDelete);
                    break;


                case 4:
                    addressBook.showAllContacts();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }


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
