package com.medisoft.bt01.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("""
        execution(* com.medisoft.bt01.service.ProductService.deleteProduct(..))
        && args(id, username, role)
    """)
    public void checkAdmin(
            Long id,
            String username,
            String role
    ) {

        if (!role.equalsIgnoreCase("ADMIN")) {
            throw new SecurityException(
                    "Only ADMIN can delete product"
            );
        }
    }
}