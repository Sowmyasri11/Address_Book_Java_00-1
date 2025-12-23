package com.addressbook;

import java.util.Scanner;

public class AddressBookMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AddressBook addressBook = new AddressBook();

        ContactPerson contact = createContactFromConsole(sc);
        addressBook.addContact(contact);

        System.out.println("All Contacts:");
        addressBook.showAllContacts();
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
