package com.medisoft.bt01.aspect;

import com.medisoft.bt01.model.entity.InventoryLog;
import com.medisoft.bt01.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;

@Aspect
@Controller
@RequiredArgsConstructor
public class LoggingAspect {
    private final InventoryLogRepository  inventoryLogRepository;

    @AfterReturning("""
            execution(* com.medisoft.bt01.service.ProductService.stockIn(..)) 
            && args(sku, quantity, username, role)
            """)
    public void logStockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {
        InventoryLog log = new InventoryLog();

        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction("STOCK_IN");

        log.setDetail(
                "User: " + username +
                        " performed STOCK_IN successfully. " +
                        "Quantity changed: " + quantity
        );

        inventoryLogRepository.save(log);
    }

    @AfterReturning("""
        execution(* com.medisoft.bt01.service.ProductService.stockOut(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        InventoryLog log = new InventoryLog();

        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction("STOCK_OUT");

        log.setDetail(
                "User: " + username +
                        " performed STOCK_OUT successfully. " +
                        "Quantity changed: " + quantity
        );

        inventoryLogRepository.save(log);
    }
}
