package uz.spring.billsplitter.service.impl;

import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import uz.spring.billsplitter.dto.request.CreatePersonRequest;
import uz.spring.billsplitter.dto.response.PersonDto;
import uz.spring.billsplitter.entity.Person;
import uz.spring.billsplitter.exception.NotFoundException;
import uz.spring.billsplitter.mapper.PersonMapper;
import uz.spring.billsplitter.repository.PersonRepository;
import uz.spring.billsplitter.service.PersonService;

@Service
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class PersonServiceImpl implements PersonService {

    PersonRepository personRepository;
    PersonMapper personMapper;

    @Override
    @Transactional
    public PersonDto createPerson(CreatePersonRequest request) {
        Person p = personMapper.toEntity(request);

        Person savedPerson = personRepository.save(p);

        return personMapper.toDto(savedPerson);
    }

    @Override
    public PersonDto getPersonById(Long id) {
        Person p = personRepository
            .findById(id)
            .orElseThrow(()->new NotFoundException("Person not found"));

        return personMapper.toDto(p);
    }


}
