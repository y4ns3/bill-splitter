package uz.spring.billsplitter.exception;

import org.springframework.http.HttpStatus;
import uz.spring.billsplitter.constant.enums.ErrorType;

public class NotFoundException extends ApplicationException{
    public NotFoundException(String message) {
        super(10011, message, ErrorType.INTERNAL, HttpStatus.NOT_FOUND);
    }
}
