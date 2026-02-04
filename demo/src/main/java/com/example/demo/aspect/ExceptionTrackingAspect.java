package com.example.demo.aspect;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionTrackingAspect {
    
    private static final Logger logger = LoggerFactory.getLogger(ExceptionTrackingAspect.class);
    
    @AfterThrowing(pointcut = "within(@org.springframework.stereotype.Service *)", throwing = "exception")
    public void trackServiceExceptions(Exception exception) {
        logger.error("SERVICE EXCEPTION TRACKER: {} occurred", exception.getClass().getSimpleName());
        logger.error("Exception message: {}", exception.getMessage());
        logger.error("Stack trace: ", exception);
        
        if (exception.getCause() != null) {
            logger.error("Root cause: {}", exception.getCause().getMessage());
        }
    }
    
    @AfterThrowing(pointcut = "within(@org.springframework.stereotype.Repository *)", throwing = "exception")
    public void trackRepositoryExceptions(Exception exception) {
        logger.error("REPOSITORY EXCEPTION TRACKER: {} occurred", exception.getClass().getSimpleName());
        logger.error("Exception message: {}", exception.getMessage());
        logger.error("Stack trace: ", exception);
        
        if (exception.getCause() != null) {
            logger.error("Root cause: {}", exception.getCause().getMessage());
        }
        
        if (exception.getMessage() != null && exception.getMessage().contains("SQL")) {
            logger.error("DATABASE ERROR DETECTED: Check SQL syntax or database connection");
        }
    }
    
    @AfterThrowing(pointcut = "within(@org.springframework.web.bind.annotation.RestController *)", throwing = "exception")
    public void trackControllerExceptions(Exception exception) {
        logger.error("CONTROLLER EXCEPTION TRACKER: {} occurred", exception.getClass().getSimpleName());
        logger.error("Exception message: {}", exception.getMessage());
        logger.error("Stack trace: ", exception);
        
        if (exception.getCause() != null) {
            logger.error("Root cause: {}", exception.getCause().getMessage());
        }
    }
}
