package com.rpg.combat.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementação da Programação Orientada a Aspectos (POA) com AspectJ.
 * Funcionalidade: Logging e Auditoria.
 */
@Aspect
@Component
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    // Aspecto para logging de métodos críticos, como o cálculo de dano
    @Around("execution(* com.rpg.combat.service.DamageCalculator.calculateDamage(..))")
    public Object logDamageCalculation(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        log.info("POA: Iniciando cálculo de dano para método: {}", joinPoint.getSignature().getName());

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        log.info("POA: Cálculo de dano finalizado. Tempo de execução: {}ms. Resultado: {}", (endTime - startTime), result);
        return result;
    }
}
