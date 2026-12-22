package br.com.nb.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import br.com.nb.model.Person;

@Service
public class PersonService {

    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger(PersonService.class.getName());
    
    public Person findById(String id) {
        logger.info("Finding person by ID!");

        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("Nicolas");
        person.setLastName("Bueno");
        person.setAddress("São Paulo - SP - Brasil");
        person.setGender("Male");
        return person;
        
    }

    public List<Person> findAll() {
        logger.info("Finding all people!");

        List<Person> people = new ArrayList<>();

        for(int i=0; i<8; i++){
            Person person = mockPerson(i);
            people.add(person);
        }
        return people;
        
    }

    private Person mockPerson(int i) {
        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("Person name " + i);
        person.setLastName("Last name " + i);
        person.setAddress("Some address in Brasil " + i);
        person.setGender("Male");
        return person;
    }

    public Person create(Person person) {
        logger.info("Creating one person!");
        return person;
    }

    public Person update(Person person) {
        logger.info("Updating one person!");
        return person;
    }

    public void delete(String id) {
        logger.info("Deleting one person!");
    }

}
