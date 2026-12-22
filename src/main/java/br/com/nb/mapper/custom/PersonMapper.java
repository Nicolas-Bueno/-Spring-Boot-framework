package br.com.nb.mapper.custom;

import java.util.Date;

import org.springframework.stereotype.Service;

import br.com.nb.data.dto.v2.PersonDTOV2;
import br.com.nb.model.Person;

@Service
public class PersonMapper {

    public PersonDTOV2 convertEntityToDto(Person entity) {
        PersonDTOV2 dto = new PersonDTOV2();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setAddress(entity.getAddress());
        dto.setGender(entity.getGender());
        dto.setBirthDate(new Date());
        return dto;
    }

    public Person convertDTOtoEntity(PersonDTOV2 person) {
        Person entity = new Person();
        entity.setId(person.getId());
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());
        //entity.setBirthDate(new Date());
        return entity;
    }
}
