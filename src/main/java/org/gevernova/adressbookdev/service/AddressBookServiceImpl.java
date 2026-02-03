package org.gevernova.adressbookdev.service;

import lombok.extern.slf4j.Slf4j;

import org.gevernova.adressbookdev.dto.request.AddressBookRequest;
import org.gevernova.adressbookdev.dto.response.AddressBookResponse;
import org.gevernova.adressbookdev.entity.AddressBook;
import org.gevernova.adressbookdev.exception.AddressBookNotFoundException;
import org.gevernova.adressbookdev.repository.AddressBookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class AddressBookServiceImpl implements AddressBookService {

    private final AddressBookRepository repository;

    public AddressBookServiceImpl(AddressBookRepository repository) {
        this.repository = repository;
    }

    @Override
    public AddressBookResponse addContact(AddressBookRequest request) {
        log.info("Adding contact {}", request.getEmail());

        AddressBook addressBook = new AddressBook(
                null,
                request.getName(),
                request.getEmail(),
                request.getPhone()
        );

        return mapToResponse(repository.save(addressBook));
    }

    @Override
    public AddressBookResponse getContact(Long id) {
        log.info("Fetching contact {}", id);

        AddressBook addressBook = repository.findById(id)
                .orElseThrow(() -> new AddressBookNotFoundException(
                        "Contact not found with id: " + id));

        return mapToResponse(addressBook);
    }

    @Override
    public List<AddressBookResponse> getAllContacts() {
        log.info("Fetching all contacts");

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AddressBookResponse updateContact(Long id, AddressBookRequest request) {
        log.info("Updating contact {}", id);

        AddressBook addressBook = repository.findById(id)
                .orElseThrow(() -> new AddressBookNotFoundException(
                        "Contact not found with id: " + id));

        addressBook.setName(request.getName());
        addressBook.setEmail(request.getEmail());
        addressBook.setPhone(request.getPhone());

        return mapToResponse(repository.save(addressBook));
    }

    @Override
    public void deleteContact(Long id) {
        log.info("Deleting contact {}", id);

        if (!repository.existsById(id)) {
            throw new AddressBookNotFoundException(
                    "Contact not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private AddressBookResponse mapToResponse(AddressBook addressBook) {
        return new AddressBookResponse(
                addressBook.getName(),
                addressBook.getEmail()
        );
    }
}

