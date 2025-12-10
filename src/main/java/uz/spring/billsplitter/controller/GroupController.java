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
import org.springframework.web.bind.annotation.RestController;
import uz.spring.billsplitter.dto.request.AddPersonToGroupRequest;
import uz.spring.billsplitter.dto.request.CreateGroupRequest;
import uz.spring.billsplitter.dto.response.GroupDto;
import uz.spring.billsplitter.dto.response.PersonDto;
import uz.spring.billsplitter.service.GroupService;
import uz.spring.billsplitter.service.PersonService;

import java.util.List;

@RestController
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/groups")
public class GroupController {

    GroupService groupService;

    @PostMapping
    public ResponseEntity<GroupDto> createGroup(@RequestBody CreateGroupRequest request){
        return ResponseEntity.ok(groupService.createGroup(request));
    }

    @PostMapping("/add-to-group")
    public ResponseEntity<PersonDto> addPersonToGroup(@RequestBody AddPersonToGroupRequest request){
        return ResponseEntity.ok(groupService.addPersonToGroup(request));
    }

    @GetMapping("/{id}/persons")
    public ResponseEntity<List<PersonDto>> getPersonsByGroup(@PathVariable("id") Long groupId){
        return ResponseEntity.ok(groupService.getPersonsByGroup(groupId));
    }

}
