package org.gevernova.adressbookdev.service;

import org.gevernova.adressbookdev.dto.request.AddressBookRequest;
import org.gevernova.adressbookdev.dto.response.AddressBookResponse;

import java.util.List;

// Service interface defining business logic for AddressBook operations
public interface AddressBookService {

    // Adds a new contact to the address book
    AddressBookResponse addContact(AddressBookRequest request);

    // Retrieves a contact by its unique ID
    AddressBookResponse getContact(Long id);

    // Retrieves all contacts from the address book
    List<AddressBookResponse> getAllContacts();

    // Updates an existing contact using its ID
    AddressBookResponse updateContact(Long id, AddressBookRequest request);

    // Deletes a contact from the address book using its ID
    void deleteContact(Long id);
}

