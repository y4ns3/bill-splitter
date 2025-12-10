package uz.spring.billsplitter.service.impl;

import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import uz.spring.billsplitter.dto.request.AddPersonToGroupRequest;
import uz.spring.billsplitter.dto.request.CreateGroupRequest;
import uz.spring.billsplitter.dto.response.GroupDto;
import uz.spring.billsplitter.dto.response.PersonDto;
import uz.spring.billsplitter.entity.Group;
import uz.spring.billsplitter.entity.GroupMember;
import uz.spring.billsplitter.entity.Person;
import uz.spring.billsplitter.exception.NotFoundException;
import uz.spring.billsplitter.mapper.GroupMapper;
import uz.spring.billsplitter.repository.GroupMemberRepository;
import uz.spring.billsplitter.repository.GroupRepository;
import uz.spring.billsplitter.repository.PersonRepository;
import uz.spring.billsplitter.service.GroupService;

import java.util.List;
@Service
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class GroupServiceImpl implements GroupService {

    GroupRepository groupRepository;
    PersonRepository personRepository;
    GroupMemberRepository groupMemberRepository;
    GroupMapper groupMapper;

    @Override
    @Transactional
    public GroupDto createGroup(CreateGroupRequest request) {
        Group group = groupMapper.toEntity(request);
        groupRepository.save(group);

        return groupMapper.toDto(group);
    }

    @Override
    @Transactional
    public PersonDto addPersonToGroup(AddPersonToGroupRequest request) {
        Person p = personRepository.findById(request.getPersonId())
            .orElseThrow(() -> new NotFoundException("Person not found"));

        Group g = groupRepository.findById(request.getGroupId())
            .orElseThrow(() -> new NotFoundException("Group not found"));

        GroupMember gm = new GroupMember();
        gm.setGroup(g);
        gm.setPerson(p);
        groupMemberRepository.save(gm);

        return new PersonDto(p.getId(), p.getName());
    }

    @Override
    public List<PersonDto> getPersonsByGroup(Long groupId) {
        List<Person> members = groupMemberRepository.findPersonsByGroupId(groupId);

        return members.stream()
            .map(p -> new PersonDto(p.getId(), p.getName()))
            .toList();
    }

}
