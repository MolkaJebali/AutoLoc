package tn.esprit.autoloc.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceAspect.class);
    private static final long SLOW_METHOD_THRESHOLD_MS = 1000L;

    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long executionTime = System.currentTimeMillis() - startTime;

        String methodName = joinPoint.getSignature().getName();
        LOGGER.info("Temps d'exécution de la méthode {} : {} ms", methodName, executionTime);

        if (executionTime > SLOW_METHOD_THRESHOLD_MS) {
            LOGGER.warn("La méthode {} a dépassé {} ms", methodName, SLOW_METHOD_THRESHOLD_MS);
        }

        return result;
    }
}
