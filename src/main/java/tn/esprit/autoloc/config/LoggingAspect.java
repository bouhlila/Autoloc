package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(* tn.esprit.autoloc.services.*.*(..))")
    public void methodesService() {
    }

    @Before("methodesService()")
    public void avantExecution(JoinPoint joinPoint) {
        String nomMethode = joinPoint.getSignature().getName();
        String parametres = Arrays.toString(joinPoint.getArgs());
        logger.info("Appel de la méthode : {}", nomMethode);
        logger.info("Paramètres de la méthode {} : {}", nomMethode, parametres);
    }

    @After("methodesService()")
    public void apresExecution(JoinPoint joinPoint) {
        String nomMethode = joinPoint.getSignature().getName();
        logger.info("Fin de l'exécution de la méthode : {}", nomMethode);
    }
}
