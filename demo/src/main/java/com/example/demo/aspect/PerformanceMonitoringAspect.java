package com.example.demo.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceMonitoringAspect {
    
    private static final Logger logger = LoggerFactory.getLogger(PerformanceMonitoringAspect.class);
    
    @Around("within(@org.springframework.stereotype.Service *)")
    public Object monitorServicePerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        
        long startTime = System.currentTimeMillis();
        
        try {
            Object result = joinPoint.proceed();
            
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            
            logger.info("PERFORMANCE: {}.{}() executed in {} ms", 
                       className, methodName, executionTime);
            
            if (executionTime > 1000) {
                logger.warn("SLOW PERFORMANCE: {}.{}() took {} ms (threshold: 1000 ms)", 
                           className, methodName, executionTime);
            }
            
            return result;
        } catch (Exception e) {
            long endTime = System.currentTimeMillis();
            logger.error("PERFORMANCE ERROR: {}.{}() failed after {} ms", 
                        className, methodName, endTime - startTime);
            throw e;
        }
    }
    
    @Around("within(@org.springframework.stereotype.Repository *)")
    public Object monitorRepositoryPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        
        long startTime = System.currentTimeMillis();
        
        try {
            Object result = joinPoint.proceed();
            
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            
            logger.info("DATABASE PERFORMANCE: {}.{}() executed in {} ms", 
                       className, methodName, executionTime);
            
            if (executionTime > 500) {
                logger.warn("SLOW DATABASE: {}.{}() took {} ms (threshold: 500 ms)", 
                           className, methodName, executionTime);
            }
            
            return result;
        } catch (Exception e) {
            long endTime = System.currentTimeMillis();
            logger.error("DATABASE ERROR: {}.{}() failed after {} ms", 
                        className, methodName, endTime - startTime);
            throw e;
        }
    }
}
