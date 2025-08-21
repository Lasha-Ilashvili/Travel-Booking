package com.finalproject.travelbooking.util.validation.aspect;

import com.finalproject.travelbooking.util.component.CurrentUserContext;
import com.finalproject.travelbooking.user.data.repository.UserRepository;
import com.finalproject.travelbooking.util.validation.annotation.user.RequiresAuth;
import com.finalproject.travelbooking.util.validation.annotation.user.Uid;
import com.finalproject.travelbooking.util.exception.TravelBookingException;
import com.finalproject.travelbooking.util.validation.constants.ErrorMessages;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.stream.IntStream;

import static com.finalproject.travelbooking.util.validation.constants.ErrorMessages.MISSING_UID_PARAMETER;

@Aspect
@Component
@RequiredArgsConstructor
public class AuthValidationAspect {

    private final UserRepository userRepository;
    private final CurrentUserContext currentUserContext;

    @Around("@annotation(com.finalproject.travelbooking.util.validation.annotation.user.RequiresAuth)")
    public Object validateUser(final ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();

        String uid = findUidParamValue(method, joinPoint.getArgs());

        userRepository.findByUidAndActiveTrue(uid).ifPresentOrElse(currentUserContext::setUser, () -> {
                    throw TravelBookingException.unauthorized(ErrorMessages.ACCESS_DENIED);
                }
        );

        return joinPoint.proceed();
    }

    private String findUidParamValue(final Method method, final Object[] args) {
        Parameter[] parameters = method.getParameters();
        return IntStream.range(0, parameters.length)
                .filter(i -> parameters[i].isAnnotationPresent(Uid.class))
                .mapToObj(i -> (String) args[i])
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(String.format(MISSING_UID_PARAMETER, RequiresAuth.class.getSimpleName(), Uid.class.getSimpleName()))
                );
    }
}