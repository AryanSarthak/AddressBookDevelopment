package org.gevernova.adressbookdev.dto.response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressBookResponse {

    private Long id;
    private String name;
    private String email;
}
