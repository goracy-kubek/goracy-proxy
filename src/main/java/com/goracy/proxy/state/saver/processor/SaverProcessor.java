package com.goracy.proxy.state.saver.processor;

import com.goracy.proxy.exception.StateException;
import com.goracy.proxy.state.MainState;
import com.goracy.proxy.state.saver.Saver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class SaverProcessor {
    private final MainState mainState;
    private final Saver saver;

    @Around("@annotation(saveState)")
    public Object logTime(ProceedingJoinPoint joinPoint, @SuppressWarnings("unused") SaveState saveState) {
        try {
            Object proceed = joinPoint.proceed();

            log.debug("Save state: {}", mainState);
            saver.saveState(mainState);

            return proceed;
        } catch (Throwable ex) {
            throw new StateException("Save state failed", ex);
        }
    }
}
