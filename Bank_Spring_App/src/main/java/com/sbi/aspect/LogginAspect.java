package com.sbi.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogginAspect {
	
	private static final Logger logger = LoggerFactory.getLogger(LogginAspect.class);
	
	@Before("execution(* com.sbi.service.*.*(..))")
	public void beforeExecution(JoinPoint joinPoint) {

		logger.info(joinPoint.getSignature().getName() + " method started..");
	}

	@After("execution(* com.sbi.service.*.*(..))")
	public void afterExecution(JoinPoint joinPoint) {

		logger.info(joinPoint.getSignature().getName() + " method end..");
	}
	

}
