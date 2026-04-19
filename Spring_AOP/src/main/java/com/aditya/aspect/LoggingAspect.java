package com.aditya.aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	
	private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);
	
	@Before("execution(* com.aditya.service.*.*(..))")
	public void beforeExecution(JoinPoint jp) {
//		System.out.println("Before method execution..");
		//System.out.println(jp.getSignature().getName() +" Method Execution started..");
		logger.info("Method Execution started..");
	}
	
	@After("execution(* com.aditya.service.*.*(..))")
	public void afterExecution(JoinPoint jp) {
		//System.out.println(jp.getSignature().getName() +" Method execution end..");
		logger.info("Method Execution end..");
	}


}
