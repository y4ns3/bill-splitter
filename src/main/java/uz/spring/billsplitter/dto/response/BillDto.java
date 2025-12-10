package uz.spring.billsplitter.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.spring.billsplitter.entity.Group;

import java.math.BigDecimal;

@Setter
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class BillDto {

    private Long id;
    private BigDecimal serviceFeePercent;
    private BigDecimal price;
    private BigDecimal totalPrice;
    private Long groupId;
}
