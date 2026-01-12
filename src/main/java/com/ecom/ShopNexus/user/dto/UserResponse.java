package com.ecom.ShopNexus.user.dto;

import com.ecom.ShopNexus.security.config.entity.enums.Roles;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
public class UserResponse {

    private Long Id;
    private String username;
    private Roles role;

}
