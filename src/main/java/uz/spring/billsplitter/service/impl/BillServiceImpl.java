package uz.spring.billsplitter.service.impl;

import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import uz.spring.billsplitter.dto.request.CreateBillRequest;
import uz.spring.billsplitter.dto.response.BillDto;
import uz.spring.billsplitter.dto.response.BillSplitDto;
import uz.spring.billsplitter.entity.Bill;
import uz.spring.billsplitter.entity.Group;
import uz.spring.billsplitter.entity.Person;
import uz.spring.billsplitter.mapper.BillMapper;
import uz.spring.billsplitter.repository.BillRepository;
import uz.spring.billsplitter.repository.GroupMemberRepository;
import uz.spring.billsplitter.repository.GroupRepository;
import uz.spring.billsplitter.service.BillService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BillServiceImpl implements BillService {

    BillRepository billRepository;
    GroupRepository groupRepository;
    GroupMemberRepository groupMemberRepository;
    BillMapper billMapper;

    @Override
    @Transactional
    public BillDto createBill(CreateBillRequest request) {
        Group group = groupRepository.findById(request.getGroupId())
            .orElseThrow(() -> new RuntimeException("Group not found"));

        BigDecimal totalPrice = calculateTotalPrice(request.getPrice(), request.getServiceFeePercent());

        Bill bill = billMapper.toEntity(request,group);
        bill.setTotalPrice(totalPrice);

        billRepository.save(bill);

        return billMapper.toDto(bill);
    }

    @Override
    public List<BillSplitDto> getBillShares(Long billId) {

    Bill bill = billRepository.findById(billId)
            .orElseThrow(() -> new RuntimeException("Bill not found"));

        Group group = bill.getGroup();

        List<Person> persons = groupMemberRepository.findPersonsByGroupId(group.getId());

        if (persons.isEmpty()) {
            throw new RuntimeException("Group has no members");
        }

        BigDecimal shared = bill.getTotalPrice()
            .divide(BigDecimal.valueOf(persons.size()), 2, RoundingMode.HALF_UP);

        List<String> names = persons.stream()
            .map(Person::getName)
            .toList();

        return List.of(new BillSplitDto(names, shared));
    }

    private BigDecimal calculateTotalPrice(BigDecimal price, BigDecimal serviceFeePercent) {
        BigDecimal serviceFee = price.multiply(serviceFeePercent)
            .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return price.add(serviceFee);
    }
}

