package com.tka.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAscpect {

	private static final Logger logger = LoggerFactory.getLogger(LoggingAscpect.class);

	@Before("execution(* com.tka.service.*.*(..))")
	public void beforeExecution(JoinPoint joinPoint) {

		logger.info(joinPoint.getSignature().getName() + " method started..");
	}

	@After("execution(* com.tka.service.*.*(..))")
	public void afterExecution(JoinPoint joinPoint) {

		logger.info(joinPoint.getSignature().getName() + " method end..");
	}
}
