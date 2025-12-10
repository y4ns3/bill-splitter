package uz.spring.billsplitter.service;

import uz.spring.billsplitter.dto.request.CreatePersonRequest;
import uz.spring.billsplitter.dto.response.PersonDto;

public interface PersonService {

    PersonDto createPerson(CreatePersonRequest request);
    PersonDto getPersonById(Long id);
}
