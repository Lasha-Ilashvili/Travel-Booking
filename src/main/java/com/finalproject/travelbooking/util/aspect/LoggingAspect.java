package com.finalproject.travelbooking.util.aspect;

import com.finalproject.travelbooking.util.exception.TravelBookingException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Aspect
@Component
@Order(1)
@Slf4j
public class LoggingAspect {

    private static final String NO_ARGS = "no args";

    @Pointcut("execution(* com.finalproject.travelbooking..*.*Service.*(..))")
    public void serviceLayer() {
    }

    @Pointcut("@annotation(org.springframework.web.bind.annotation.ExceptionHandler)")
    public void exceptionHandlerMethods() {
    }

    @Around("serviceLayer()")
    public Object logAroundService(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = extractShortMethodName(joinPoint);

        log.info("Calling {} with {}", methodName, joinPoint.getArgs().length > 0 ? formatArgs(joinPoint) : NO_ARGS);

        Object result = joinPoint.proceed();

        switch (result) {
            case null -> log.info("{} returned null", methodName);
            case Collection<?> c -> log.info("{} returned collection with {} elements", methodName, c.size());
            case Iterable<?> ignored -> log.info("{} returned iterable", methodName);
            default -> log.info("{} returned: {}", methodName, formatValue(result));
        }

        return result;
    }

    @Around(value = "exceptionHandlerMethods() && args(ex, ..)", argNames = "joinPoint,ex")
    public Object logExceptionHandling(ProceedingJoinPoint joinPoint, Exception ex) throws Throwable {
        String handlerName = extractShortMethodName(joinPoint);

        if (ex instanceof TravelBookingException travelEx) {
            if (travelEx.getHttpStatus().is4xxClientError()) {
                log.error("Handler {} - Client error: {}", handlerName, travelEx.getMessage());
            } else {
                log.error("Handler {} - Server error: {}", handlerName, travelEx.getMessage(), travelEx);
            }
        } else {
            log.error("Handler {} handling exception {}: {}",
                    handlerName,
                    ex.getClass().getSimpleName(),
                    ex.getMessage());
        }

        return joinPoint.proceed();
    }

    private static String extractShortMethodName(JoinPoint joinPoint) {
        return joinPoint.getSignature().getDeclaringType().getSimpleName() + "." + joinPoint.getSignature().getName();
    }

    private static String formatArgs(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();

        if (args.length == 0) return NO_ARGS;

        if (args.length == 1) return formatValue(args[0]);

        StringBuilder result = new StringBuilder();
        String[] paramNames = ((MethodSignature) joinPoint.getSignature()).getParameterNames();

        for (int i = 0; i < args.length; i++) {
            if (i > 0) result.append(", ");
            String name = i < paramNames.length ? paramNames[i] : "arg" + i;
            result.append(name).append('=').append(formatValue(args[i]));
        }

        return result.toString();
    }

    private static String formatValue(Object value) {
        if (value == null) return "null";

        if (value.getClass().isArray()) return "Array[...]";

        String resultStr = value.toString();

        return value.getClass().getSimpleName() + "[" + resultStr + "]";
    }
}