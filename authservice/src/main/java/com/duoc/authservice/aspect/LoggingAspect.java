package com.duoc.authservice.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// Aspecto para logging de métodos en el paquete service
@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.duoc.authservice.service..*(..))")
    public void before(JoinPoint jp) {
        logger.info("[AUTH - INICIO] {}", jp.getSignature());
    }

    @AfterReturning("execution(* com.duoc.authservice.service..*(..))")
    public void success(JoinPoint jp) {
        logger.info("[AUTH - OK] {}", jp.getSignature());
    }

    @AfterThrowing(pointcut = "execution(* com.duoc.authservice.service..*(..))", throwing = "ex")
    public void error(JoinPoint jp, Exception ex) {
        logger.error("[AUTH - ERROR] {}", jp.getSignature());
        logger.error("Mensaje: {}", ex.getMessage());
    }
}