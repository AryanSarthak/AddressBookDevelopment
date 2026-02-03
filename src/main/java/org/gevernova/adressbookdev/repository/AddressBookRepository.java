package org.gevernova.adressbookdev.repository;



import org.gevernova.adressbookdev.entity.AddressBook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// Repository interface for performing CRUD operations on AddressBook entity
public interface AddressBookRepository extends JpaRepository<AddressBook, Long> {
}

