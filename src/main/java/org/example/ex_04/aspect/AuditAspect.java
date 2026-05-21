package org.example.ex_04.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditAspect {

    @AfterThrowing(
            pointcut =
                    "execution(* org.example.ex_04.*.*(..))",
            throwing = "ex"
    )
    public void logError(
            JoinPoint joinPoint,
            Exception ex
    ){

        System.out.println(
                "[AUDIT LOG]"
        );

        System.out.println(
                "Method: "
                        + joinPoint.getSignature().getName()
        );

        System.out.println(
                "Error: "
                        + ex.getMessage()
        );
    }

}