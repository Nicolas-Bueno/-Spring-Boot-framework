package br.com.nb.service;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.nb.data.dto.v1.PersonDTO;
import br.com.nb.data.dto.v2.PersonDTOV2;
import br.com.nb.exception.ResourceNotFoundException;
import br.com.nb.mapper.custom.PersonMapper;
import br.com.nb.model.Person;

import static br.com.nb.mapper.ObjectMapper.parseListObjects;
import static br.com.nb.mapper.ObjectMapper.parseObject;

import br.com.nb.repository.PersonRepository;

@Service
public class PersonService {

    @Autowired
    PersonRepository personRepository;

    @Autowired
    PersonMapper personMapper;

    private Logger logger = Logger.getLogger(PersonService.class.getName());

    public PersonDTO findById(Long id) {
        logger.info("Finding person by ID!");

        var entity = personRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));
        return parseObject(entity, PersonDTO.class);
    }

    public List<PersonDTO> findAll() {
    logger.info("Finding all people!");

    var persons = personRepository.findAll();

    logger.info("Quantidade encontrada no banco: " + persons.size());

    var result = parseListObjects(persons, PersonDTO.class);

    logger.info("Quantidade convertida pelo Dozer: " + result.size());

    return result;
}

    public PersonDTO create(PersonDTO person) {
        logger.info("Creating one person!");
        var entity = parseObject(person, Person.class);
        return parseObject(personRepository.save(entity), PersonDTO.class);
    }

    public PersonDTOV2 createV2(PersonDTOV2 person) {
        logger.info("Creating one person V2!");
        var entity = personMapper.convertDTOtoEntity(person);
        return personMapper.convertEntityToDto(personRepository.save(entity));
    }

    public PersonDTO update(PersonDTO person) {
        logger.info("Updating one person!");

        Person entity = personRepository.findById(person.getId())
            .orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));

        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());

        return parseObject(personRepository.save(entity), PersonDTO.class);
    }

    public void delete(String id) {
        logger.info("Deleting one person!");

        Person entity = personRepository.findById(Long.parseLong(id))
            .orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));

        personRepository.delete(entity);
    }

}
