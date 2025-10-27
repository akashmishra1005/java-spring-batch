package com.akash.etl.service;

import com.akash.etl.domain.Person;
import com.akash.etl.dto.PersonDto;
import org.springframework.stereotype.Service;

@Service
public class TransformService {

    public Person transform(PersonDto dto) {
        // Example transformatio : capitalize names, lowercase email
        Person person = new Person();
        person.setFirstName(dto.getFirstName().trim().toUpperCase());
        person.setLastName(dto.getLastName().trim().toUpperCase());
        person.setEmail(dto.getEmail().trim().toUpperCase());

        // validations : skip invalid emails
        if (!person.getEmail().contains("@")) {
            return null; // spring batch will skip null automatically
        }
        System.out.println("************* Transformed to: ************* " + person);
        return person;
    }
}
