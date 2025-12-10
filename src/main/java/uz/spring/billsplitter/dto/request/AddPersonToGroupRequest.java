package uz.spring.billsplitter.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddPersonToGroupRequest {
    private Long personId;
    private Long groupId;
}
