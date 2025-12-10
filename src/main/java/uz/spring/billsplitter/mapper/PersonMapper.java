package uz.spring.billsplitter.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import uz.spring.billsplitter.dto.request.CreatePersonRequest;
import uz.spring.billsplitter.dto.response.PersonDto;
import uz.spring.billsplitter.entity.Person;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    Person toEntity(CreatePersonRequest person);

    PersonDto toDto(Person person);
}
