package uz.spring.billsplitter.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import uz.spring.billsplitter.dto.request.CreateBillRequest;
import uz.spring.billsplitter.dto.response.BillDto;
import uz.spring.billsplitter.entity.Bill;
import uz.spring.billsplitter.entity.Group;

@Mapper(componentModel = "spring")
public interface BillMapper {

    @Mapping(source = "group.id", target = "groupId")
    BillDto toDto(Bill bill);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "group", source = "group")
    Bill toEntity(CreateBillRequest request, Group group);
}
