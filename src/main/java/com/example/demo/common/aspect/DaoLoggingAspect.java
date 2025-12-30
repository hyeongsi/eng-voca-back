package com.example.demo.common.aspect;

import com.example.demo.common.util.LogUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class DaoLoggingAspect {

    @Before("execution(public * com.example.demo.common.dao.CommonDAO.*(..))")
    public void logFirstParamAndProceed(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        log.info("[DAO BEFORE] method: {}, args: {}", LogUtil.toLogString(methodName), LogUtil.toLogString(args));
    }
}
