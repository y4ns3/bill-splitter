package uz.spring.billsplitter.dto.request;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class CreateBillRequest {

    private Long groupId;
    private BigDecimal price;
    private BigDecimal serviceFeePercent;

}
