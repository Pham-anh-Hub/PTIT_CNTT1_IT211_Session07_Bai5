package session07_bai5.ptit_cntt1_it211_session07_bai5.aspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import session07_bai5.ptit_cntt1_it211_session07_bai5.entity.TransactionRequest;
import session07_bai5.ptit_cntt1_it211_session07_bai5.exceptions.InvalidAddressException;

@Aspect
@Component
@Order(1)
public class ValidationAspect {

    @Before("execution(* session07_bai5.ptit_cntt1_it211_session07_bai5.service.*.*(..)) && args(request)")
    public void validate(TransactionRequest request) {

        if(request.getAmount() <= 0) {
            throw new IllegalArgumentException("Số tiền phải > 0");
        }

        if(request.getToWallet().length() < 5) {
            throw new InvalidAddressException("Địa chỉ ví tiền chưa hợp lệ");
        }
    }
}