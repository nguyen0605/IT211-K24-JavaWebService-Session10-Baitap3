package com.example.bt3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    /**
     * AOP @Around Performance: Đo thời gian thực thi các phương thức trong InventoryService.
     * - INFO: In thời gian thực thi dạng "Hàm {tên_hàm} chạy mất {x} ms"
     * - WARN: Khi thời gian > 500ms: "[Performance Alert] Hàm {methodName} quá chậm ({time} ms)"
     * - WARN: Khi xảy ra lỗi nghiệp vụ (IllegalArgumentException)
     * - ERROR: Khi xảy ra lỗi hệ thống (DataAccessException, LockTimeoutException, etc.)
     */
    @Around("execution(* com.example.bt3.service.InventoryService.*(..))")
    public Object measurePerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long startTime = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - startTime;

            log.info("Hàm {} chạy mất {} ms", methodName, executionTime);

            if (executionTime > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)", methodName, executionTime);
            }

            return result;
        } catch (IllegalArgumentException e) {
            long executionTime = System.currentTimeMillis() - startTime;
            log.warn("Hàm {} gặp lỗi nghiệp vụ sau {} ms: {}", methodName, executionTime, e.getMessage());
            throw e;
        } catch (org.springframework.dao.DataAccessException e) {
            long executionTime = System.currentTimeMillis() - startTime;
            log.error("Hàm {} gặp lỗi hệ thống DB sau {} ms: {}", methodName, executionTime, e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            long executionTime = System.currentTimeMillis() - startTime;
            log.error("Hàm {} gặp lỗi hệ thống sau {} ms: {}", methodName, executionTime, e.getMessage(), e);
            throw e;
        }
    }
}
