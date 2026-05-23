package session07_bai5.ptit_cntt1_it211_session07_bai5.aspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import session07_bai5.ptit_cntt1_it211_session07_bai5.entity.TransactionRequest;
import session07_bai5.ptit_cntt1_it211_session07_bai5.exceptions.HighRiskException;

@Aspect
@Component
@Order(2)
public class RiskAuditAspect {

    @Before("execution(* session07_bai5.ptit_cntt1_it211_session07_bai5.service.*.*(..)) && args(request)")
    public void checkHighRisk(TransactionRequest request) {
        if(request.getAmount() > 10000) {
            throw new HighRiskException("Rủi ro cao trong giao dịch");
        }
    }
}