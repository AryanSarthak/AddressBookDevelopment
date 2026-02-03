package org.gevernova.adressbookdev.controller;

import jakarta.validation.Valid;

import org.gevernova.adressbookdev.dto.request.AddressBookRequest;
import org.gevernova.adressbookdev.dto.response.AddressBookResponse;
import org.gevernova.adressbookdev.service.AddressBookService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addressbook")
// REST controller to handle AddressBook CRUD operations
public class AddressBookController {

    private final AddressBookService service;

    public AddressBookController(AddressBookService service) {
        this.service = service;
    }

    // Creates a new contact in the address book
    @PostMapping
    public ResponseEntity<AddressBookResponse> addContact(
            @Valid @RequestBody AddressBookRequest request) {
        return new ResponseEntity<>(service.addContact(request), HttpStatus.CREATED);
    }

    // Retrieves a contact by its unique ID
    @GetMapping("/{id}")
    public ResponseEntity<AddressBookResponse> getContact(@PathVariable Long id) {
        return ResponseEntity.ok(service.getContact(id));
    }

    // Retrieves all contacts from the address book
    @GetMapping
    public ResponseEntity<List<AddressBookResponse>> getAllContacts() {
        return ResponseEntity.ok(service.getAllContacts());
    }

    // Updates an existing contact using its ID
    @PutMapping("/{id}")
    public ResponseEntity<AddressBookResponse> updateContact(
            @PathVariable Long id,
            @Valid @RequestBody AddressBookRequest request) {
        return ResponseEntity.ok(service.updateContact(id, request));
    }

    // Deletes a contact from the address book using its ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContact(@PathVariable Long id) {
        service.deleteContact(id);
        return ResponseEntity.noContent().build();
    }
}

