package tn.esprit.autoloc.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(2)
public class PerformanceAspect {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceAspect.class);
    private static final long SEUIL_MILLISECONDES = 1000;

    @Pointcut("execution(* tn.esprit.autoloc.services.*.*(..))")
    public void methodesService() {
    }

    @Around("methodesService()")
    public Object mesurerTempsExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            String nomMethode = joinPoint.getSignature().getName();
            logger.info("Temps d'exécution de la méthode {} : {} ms", nomMethode, duree);
            if (duree > SEUIL_MILLISECONDES) {
                logger.warn("La méthode {} dépasse 1000 ms ({} ms)", nomMethode, duree);
            }
        }
    }
}
