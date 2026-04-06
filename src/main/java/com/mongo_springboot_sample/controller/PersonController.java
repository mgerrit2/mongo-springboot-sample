package com.mongo_springboot_sample.controller;

import com.mongo_springboot_sample.domain.object.Person;
import com.mongo_springboot_sample.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/persons")
@RequiredArgsConstructor // Zorgt voor constructor injection van de repository
public class PersonController {

    private final PersonRepository personRepository;

    // 1. Haal alle personen op
    @GetMapping
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    // 2. Haal één persoon op via ID
    @GetMapping("/{id}")
    public ResponseEntity<Person> getPersonById(@PathVariable String id) {
        return personRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Maak een nieuwe persoon aan
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Person createPerson(@RequestBody Person person) {
        return personRepository.save(person);
    }

    // 4. Zoek op achternaam (gebruikt je custom repository methode)
    @GetMapping("/search")
    public List<Person> findByLastName(@RequestParam String name) {
        return personRepository.findByLastName(name);
    }

    // 5. Verwijder een persoon
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePerson(@PathVariable String id) {
        personRepository.deleteById(id);
    }
}