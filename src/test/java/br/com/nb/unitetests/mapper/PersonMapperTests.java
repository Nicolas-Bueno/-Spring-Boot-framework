package br.com.nb.unitetests.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import br.com.nb.data.dto.v2.PersonDTOV2;
import br.com.nb.mapper.custom.PersonMapper;
import br.com.nb.model.Person;
import org.junit.jupiter.api.Test;

class PersonMapperTests {

    private final PersonMapper personMapper = new PersonMapper();

    @Test
    void convertEntityToDtoCopiesFieldsAndSetsBirthDate() {
        Person source = person();

        PersonDTOV2 result = personMapper.convertEntityToDto(source);

        assertEquals(source.getId(), result.getId());
        assertEquals(source.getFirstName(), result.getFirstName());
        assertEquals(source.getLastName(), result.getLastName());
        assertEquals(source.getAddress(), result.getAddress());
        assertEquals(source.getGender(), result.getGender());
        assertNotNull(result.getBirthDate());
    }

    @Test
    void convertDtoToEntityCopiesFields() {
        PersonDTOV2 source = new PersonDTOV2();
        source.setId(2L);
        source.setFirstName("First");
        source.setLastName("Last");
        source.setAddress("Address");
        source.setGender("Female");

        Person result = personMapper.convertDTOtoEntity(source);

        assertEquals(source.getId(), result.getId());
        assertEquals(source.getFirstName(), result.getFirstName());
        assertEquals(source.getLastName(), result.getLastName());
        assertEquals(source.getAddress(), result.getAddress());
        assertEquals(source.getGender(), result.getGender());
    }

    private static Person person() {
        return new Person(1L, "First", "Last", "Address", "Female");
    }
}