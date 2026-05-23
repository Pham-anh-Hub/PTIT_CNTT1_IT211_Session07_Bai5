package session07_bai5.ptit_cntt1_it211_session07_bai5.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
public class LoggingAspect {

    @Before("execution(* session07_bai5.ptit_cntt1_it211_session07_bai5.service.*.*(..))")
    public void beforeLog(JoinPoint joinPoint) {

        System.out.println("Đang gọi phương thức: " + joinPoint.getSignature().getName());
    }

    @AfterReturning(
      "execution(* session07_bai5.ptit_cntt1_it211_session07_bai5.service.*.*(..))"
    )
    public void afterSuccess() {
        System.out.println("Giao dịch thành công");
    }

    @AfterThrowing(pointcut = "execution(* session07_bai5.ptit_cntt1_it211_session07_bai5.service.*.*(..))",
            throwing = "exception")
    public void afterError(Exception exception) {
        System.out.println("Error: " + exception.getMessage());
    }
}