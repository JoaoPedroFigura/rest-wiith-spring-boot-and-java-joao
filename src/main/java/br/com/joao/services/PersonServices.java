package br.com.joao.services;

import br.com.joao.exception.ResourceNotFoundException;
import br.com.joao.model.Person;
import br.com.joao.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@Service
public class PersonServices {

    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger((PersonServices.class.getName()));

    @Autowired
    PersonRepository repository;



    public List<Person> findAll() {

        logger.info("Finding all People!");
        return repository.findAll();
    }

    public Person findById(Long id) {
        logger.info("Finding one Person!");
        return repository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));
    }


    public Person create(Person person){
        logger.info("Creating one Person!");
        return repository.save(person);
    }

    public Person update(Person person){
        logger.info("Updating one Person!");

        Person entitty = repository.findById(person.getId()).
                orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));

        entitty.setFirstName(person.getFirstName());
        entitty.setLastName(person.getLastName());
        entitty.setAddress(person.getAddress());
        entitty.setGender(person.getGender());

        return repository.save(person);
    }

    public void delete(Long id) {
        logger.info("Deleting one person!");

        Person entitty = repository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));

        repository.delete(entitty);

    }
}
