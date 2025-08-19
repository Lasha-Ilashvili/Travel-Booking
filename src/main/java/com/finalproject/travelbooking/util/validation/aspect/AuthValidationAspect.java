package com.finalproject.travelbooking.util.validation.aspect;

import com.finalproject.travelbooking.user.data.entity.UserEntity;
import com.finalproject.travelbooking.user.data.repository.UserRepository;
import com.finalproject.travelbooking.util.validation.annotation.RequiresAuth;
import com.finalproject.travelbooking.util.validation.annotation.Uid;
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

    public static final ThreadLocal<UserEntity> currentUser = new ThreadLocal<>();

    @Around("@annotation(com.finalproject.travelbooking.util.validation.annotation.RequiresAuth)")
    public Object validateUser(ProceedingJoinPoint joinPoint) throws Throwable {
        try {
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            Method method = signature.getMethod();

            String uid = findUidParamValue(method, joinPoint.getArgs());

            userRepository.findByUid(uid).ifPresentOrElse(currentUser::set, () -> {
                throw TravelBookingException.unauthorized(ErrorMessages.ACCESS_DENIED);
            });

            return joinPoint.proceed();
        } finally {
            currentUser.remove();
        }
    }

    private String findUidParamValue(Method method, Object[] args) {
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