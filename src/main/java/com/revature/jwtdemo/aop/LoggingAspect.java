package com.revature.jwtdemo.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingAspect.class);

    // Pointcut for all controllers
    @Pointcut("within(com.revature.jwtdemo.controller..*)")
    public void controllerLayer() {}

    // Pointcut for all services
    @Pointcut("within(com.revature.jwtdemo.service..*)")
    public void serviceLayer() {}

    @Before("controllerLayer() || serviceLayer()")
    public void logBefore(JoinPoint joinPoint) {
        logger.info("Entering method: {}",
                joinPoint.getSignature().toShortString());
    }

    @AfterReturning("controllerLayer() || serviceLayer()")
    public void logAfter(JoinPoint joinPoint) {
        logger.info("Exiting method: {}",
                joinPoint.getSignature().toShortString());
    }

    @AfterThrowing(
            pointcut = "controllerLayer() || serviceLayer()",
            throwing = "ex"
    )
    public void logException(JoinPoint joinPoint, Throwable ex) {
        logger.error("Exception in method: {} - {}",
                joinPoint.getSignature().toShortString(),
                ex.getMessage());
    }
}
