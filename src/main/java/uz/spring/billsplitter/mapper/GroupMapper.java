package uz.spring.billsplitter.mapper;

import org.mapstruct.Mapper;
import uz.spring.billsplitter.dto.request.CreateGroupRequest;
import uz.spring.billsplitter.dto.response.GroupDto;
import uz.spring.billsplitter.entity.Group;

@Mapper(componentModel = "spring")
public interface GroupMapper {

    Group toEntity(CreateGroupRequest request);

    GroupDto toDto(Group group);
}
