package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
public class ExceptionHandlingAspect {

    private static final Logger logger = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    @Pointcut("execution(* tn.esprit.autoloc.services.*.*(..))")
    public void methodesService() {
    }

    @AfterThrowing(pointcut = "methodesService()", throwing = "exception")
    public void gererException(JoinPoint joinPoint, Throwable exception) {
        String nomMethode = joinPoint.getSignature().getName();
        String typeException = exception.getClass().getSimpleName();
        String message = exception.getMessage();
        logger.error("Exception dans la méthode : {}", nomMethode);
        logger.error("Type de l'exception : {}", typeException);
        logger.error("Message de l'exception : {}", message);
    }
}
