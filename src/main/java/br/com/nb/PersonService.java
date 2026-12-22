package br.com.nb;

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

}
