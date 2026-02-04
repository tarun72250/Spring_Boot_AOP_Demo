package com.example.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);
    
    @Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
    public void controllerPointcut() {}
    
    @Pointcut("within(@org.springframework.stereotype.Service *)")
    public void servicePointcut() {}
    
    @Pointcut("within(@org.springframework.stereotype.Repository *)")
    public void repositoryPointcut() {}
    
    @Pointcut("@annotation(com.example.demo.aspect.Loggable)")
    public void loggableMethod() {}
    
    @Before("controllerPointcut() || servicePointcut()")
    public void logBeforeMethod(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        
        logger.info("Entering {}.{}() with arguments: {}", 
                   className, methodName, args);
    }
    
    @AfterReturning(pointcut = "controllerPointcut() || servicePointcut()", returning = "result")
    public void logAfterMethod(JoinPoint joinPoint, Object result) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        
        logger.info("Exiting {}.{}() with result: {}", 
                   className, methodName, result);
    }
    
    @AfterThrowing(pointcut = "controllerPointcut() || servicePointcut() || repositoryPointcut()", throwing = "exception")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        
        logger.error("Exception in {}.{}(): {}", 
                    className, methodName, exception.getMessage(), exception);
    }
    
    @Around("loggableMethod()")
    public Object logAroundLoggableMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        Loggable loggable = ((org.aspectj.lang.reflect.MethodSignature) joinPoint.getSignature())
                            .getMethod()
                            .getAnnotation(Loggable.class);
        
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String customName = loggable.value().isEmpty() ? methodName : loggable.value();
        
        logger.info("=== LOGGABLE METHOD START: {} ===", customName);
        
        if (loggable.logParams()) {
            Object[] args = joinPoint.getArgs();
            logger.info("Parameters: {}", args);
        }
        
        long startTime = System.currentTimeMillis();
        
        try {
            Object result = joinPoint.proceed();
            
            if (loggable.logResult()) {
                logger.info("Result: {}", result);
            }
            
            long endTime = System.currentTimeMillis();
            logger.info("Execution time: {} ms", endTime - startTime);
            logger.info("=== LOGGABLE METHOD END: {} ===", customName);
            
            return result;
        } catch (Exception e) {
            long endTime = System.currentTimeMillis();
            logger.error("Exception in {}: {}", customName, e.getMessage());
            logger.error("Execution time before exception: {} ms", endTime - startTime);
            logger.info("=== LOGGABLE METHOD END (WITH EXCEPTION): {} ===", customName);
            throw e;
        }
    }
}
