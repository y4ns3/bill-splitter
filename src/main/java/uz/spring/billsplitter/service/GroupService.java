package uz.spring.billsplitter.service;

import uz.spring.billsplitter.dto.request.AddPersonToGroupRequest;
import uz.spring.billsplitter.dto.request.CreateGroupRequest;
import uz.spring.billsplitter.dto.response.GroupDto;
import uz.spring.billsplitter.dto.response.PersonDto;

import java.util.List;

public interface GroupService {

    GroupDto createGroup(CreateGroupRequest request);

    PersonDto addPersonToGroup(AddPersonToGroupRequest request);

    List<PersonDto> getPersonsByGroup(Long groupId);
}
