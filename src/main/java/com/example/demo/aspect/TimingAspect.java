package com.example.demo.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TimingAspect {
    // I added AOP for the class TimingAspect because it that contains cross-cutting logic and to customize method without changing their code
    // @Around - Run before the method, Run the method itself, Run after the method. Perfect for timing, logging, transactions, security, etc.
    @Around("execution(* com.example.demo.incdec.IncDec.*(..))")
    public Object timeMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        System.out.println(joinPoint.getSignature().getName() + " executed in " + (end - start) + " ms");
        return result;
    }
}