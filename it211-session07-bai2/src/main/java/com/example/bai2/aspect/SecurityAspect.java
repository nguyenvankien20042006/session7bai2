package com.example.bai2.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class SecurityAspect {
    private String currentUserRole = "VIP";

    @Before("execution(* com.example.bai2.service.ProductService.add(..))")
    public void verifyUser() {
        if (!currentUserRole.equals("ADMIN")) {
            throw new RuntimeException("Unauthorized");
        }
    }
}
