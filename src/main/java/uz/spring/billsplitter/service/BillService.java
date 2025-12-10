package uz.spring.billsplitter.service;

import uz.spring.billsplitter.dto.request.CreateBillRequest;
import uz.spring.billsplitter.dto.response.BillDto;
import uz.spring.billsplitter.dto.response.BillSplitDto;

import java.util.List;

public interface BillService {

    BillDto createBill(CreateBillRequest request);

    List<BillSplitDto> getBillShares(Long billId);
}
