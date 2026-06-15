package com.example.demo.service;

import com.example.demo.repository.PersonRepository;

@service
public class PersonService {

    private final PersonRepository repository;

    public PersonService personService(PersonRepository repository){
        this.repository = repository;
    }
    
}
