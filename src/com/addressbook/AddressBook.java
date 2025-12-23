package com.addressbook;

import java.util.ArrayList;
import java.util.List;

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
}
