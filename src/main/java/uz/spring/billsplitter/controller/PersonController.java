package uz.spring.billsplitter.controller;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uz.spring.billsplitter.dto.request.CreatePersonRequest;
import uz.spring.billsplitter.dto.response.PersonDto;
import uz.spring.billsplitter.entity.Person;
import uz.spring.billsplitter.service.PersonService;

@RestController
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/persons")
public class PersonController {

    PersonService personService;

    @PostMapping
    public ResponseEntity<PersonDto> create(@RequestBody CreatePersonRequest request){
        return ResponseEntity.ok(personService.createPerson(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonDto> getPersonById(@PathVariable Long id){
        return ResponseEntity.ok(personService.getPersonById(id));
    }
}
