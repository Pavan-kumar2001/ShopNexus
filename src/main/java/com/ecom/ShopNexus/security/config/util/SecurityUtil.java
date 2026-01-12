package com.ecom.ShopNexus.security.config.util;

import com.ecom.ShopNexus.security.config.service.CustomUserDetailsService;
import com.ecom.ShopNexus.user.entity.Users;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtil {

    public static Long getCurrentUserId() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            throw new RuntimeException("Unauthenticated");
        }

        Users users =
                (Users) auth.getPrincipal();

        return users.getId();
    }
}
