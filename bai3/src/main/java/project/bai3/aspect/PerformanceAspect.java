package project.bai3.aspect;

import jakarta.persistence.LockTimeoutException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* project.bai3.service.*.*(..))")
    public Object measurePerformance(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        try {

            Object result = joinPoint.proceed();

            long time = System.currentTimeMillis() - start;

            log.info("Hàm {} chạy mất {} ms",
                    joinPoint.getSignature().getName(),
                    time);

            if (time > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)",
                        joinPoint.getSignature().getName(),
                        time);
            }

            return result;

        } catch (IllegalArgumentException e) {

            log.warn("Lỗi nghiệp vụ: {}", e.getMessage());

            throw e;

        } catch (DataAccessException | LockTimeoutException e) {

            log.error("Lỗi hệ thống/database: {}", e.getMessage());

            throw e;
        }
    }
}