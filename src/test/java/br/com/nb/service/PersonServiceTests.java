package br.com.nb.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import br.com.nb.data.dto.v1.PersonDTO;
import br.com.nb.exception.ResourceNotFoundException;
import br.com.nb.model.Person;
import br.com.nb.repository.PersonRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PersonServiceTests {

    @Mock
    private PersonRepository personRepository;

    @InjectMocks
    private PersonService personService;

    @Test
    void findByIdReturnsPersonWithLinks() {
        when(personRepository.findById(1L)).thenReturn(Optional.of(person(1L)));

        PersonDTO result = personService.findById(1L);

        assertEquals(1L, result.getId());
        assertEquals("First", result.getFirstName());
        assertEquals("Last", result.getLastName());
        assertEquals("Address", result.getAddress());
        assertEquals("Female", result.getGender());
        assertEquals(5, result.getLinks().toList().size());
    }

    @Test
    void findByIdThrowsWhenPersonDoesNotExist() {
        when(personRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> personService.findById(1L));
    }

    @Test
    void findAllReturnsMappedPeopleWithLinks() {
        when(personRepository.findAll()).thenReturn(List.of(person(1L), person(2L)));

        List<PersonDTO> result = personService.findAll();

        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());
        result.forEach(dto -> assertEquals(5, dto.getLinks().toList().size()));
    }

    @Test
    void createSavesMappedPersonAndReturnsDTOWithLinks() {
        when(personRepository.save(any(Person.class))).thenAnswer(invocation -> invocation.getArgument(0));

        PersonDTO result = personService.create(personDTO(3L));

        ArgumentCaptor<Person> savedPerson = ArgumentCaptor.forClass(Person.class);
        verify(personRepository).save(savedPerson.capture());
        assertEquals(3L, savedPerson.getValue().getId());
        assertEquals("First", savedPerson.getValue().getFirstName());
        assertEquals(3L, result.getId());
        assertEquals(5, result.getLinks().toList().size());
    }

    @Test
    void updateChangesPersonAndReturnsUpdatedDTO() {
        Person existing = person(4L);
        when(personRepository.findById(4L)).thenReturn(Optional.of(existing));
        when(personRepository.save(existing)).thenAnswer(invocation -> invocation.getArgument(0));
        PersonDTO update = personDTO(4L);
        update.setFirstName("Updated");

        PersonDTO result = personService.update(update);

        assertEquals("Updated", existing.getFirstName());
        assertEquals("Last", existing.getLastName());
        assertEquals("Address", existing.getAddress());
        assertEquals("Female", existing.getGender());
        assertEquals(4L, result.getId());
        assertEquals("Updated", result.getFirstName());
        assertEquals(5, result.getLinks().toList().size());
    }

    @Test
    void updateThrowsWhenPersonDoesNotExist() {
        when(personRepository.findById(5L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> personService.update(personDTO(5L)));
    }

    @Test
    void deleteRemovesExistingPerson() {
        Person existing = person(6L);
        when(personRepository.findById(6L)).thenReturn(Optional.of(existing));

        personService.delete(6L);

        verify(personRepository).delete(existing);
    }

    @Test
    void deleteThrowsWhenPersonDoesNotExist() {
        when(personRepository.findById(7L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> personService.delete(7L));
    }

    private static Person person(Long id) {
        return new Person(id, "First", "Last", "Address", "Female");
    }

    private static PersonDTO personDTO(Long id) {
        PersonDTO dto = new PersonDTO();
        dto.setId(id);
        dto.setFirstName("First");
        dto.setLastName("Last");
        dto.setAddress("Address");
        dto.setGender("Female");
        return dto;
    }
}