package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Person;
import com.example.demo.repository.PersonRepository;

@service
public class PersonService {

    private final PersonRepository repository;

    public PersonService personService(PersonRepository repository){
        this.repository = repository;
    }


    public List<Person> findAllServ(){
        return repository.findAll();
    }

    public Person findByIdPerson(Person person, Long id){
        
    }
    
}
