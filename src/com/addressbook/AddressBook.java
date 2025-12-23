package com.addressbook;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class AddressBook {
    private List<ContactPerson> contacts = new ArrayList<ContactPerson>();

    public void addContact(ContactPerson contact) {
        contacts.add(contact);
        System.out.println("Contact added successfully.");
    }

    public void showAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts in Address Book.");
            return;
        }
        for (ContactPerson c : contacts) {
            System.out.println(c);
        }
    }
    public void editContact(String name, Scanner sc) {
        for (ContactPerson c : contacts) {
            if (c.getFirstName().equalsIgnoreCase(name)) {
                System.out.println("Editing contact: " + c);

                System.out.println("Enter new Address: ");
                c.setAddress(sc.nextLine());

                System.out.println("Enter new City: ");
                c.setCity(sc.nextLine());

                System.out.println("Enter new State: ");
                c.setState(sc.nextLine());

                System.out.println("Enter new Zip: ");
                c.setZip(sc.nextLine());

                System.out.println("Enter new Phone Number: ");
                c.setPhoneNumber(sc.nextLine());

                System.out.println("Enter new Email: ");
                c.setEmail(sc.nextLine());

                System.out.println("Contact updated.");
                return;
            }
        }
        System.out.println("Contact not found with name: " + name);
    }


    public void deleteContact(String name) {
        Iterator<ContactPerson> it = contacts.iterator();
        while (it.hasNext()) {
            ContactPerson c = it.next();
            if (c.getFirstName().equalsIgnoreCase(name)) {
                it.remove();
                System.out.println("Contact deleted.");
                return;
            }
        }
        System.out.println("Contact not found with name: " + name);
    }



}
