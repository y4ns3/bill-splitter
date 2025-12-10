package uz.spring.billsplitter.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Setter
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class BillSplitDto {

    private List<String> members;
    private BigDecimal sharedPrice;
}
