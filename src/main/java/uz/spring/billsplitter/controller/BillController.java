package uz.spring.billsplitter.controller;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.spring.billsplitter.dto.request.CreateBillRequest;
import uz.spring.billsplitter.dto.response.BillDto;
import uz.spring.billsplitter.dto.response.BillSplitDto;
import uz.spring.billsplitter.service.BillService;

import java.util.List;

@Slf4j
@RestController
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/bills")
public class BillController {

    BillService billService;

    @PostMapping
    public ResponseEntity<BillDto> createBill(@RequestBody CreateBillRequest request){

        return ResponseEntity.ok(billService.createBill(request));
    }

    @GetMapping("/groups/{id}")
    public ResponseEntity<List<BillSplitDto>> getAllBills(@PathVariable Long id){
        return ResponseEntity.ok(billService.getBillShares(id));
    }
}
