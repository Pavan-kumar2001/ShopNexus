package com.ecom.ShopNexus.security.config.entity.enums;

import java.util.Set;

public enum Roles {
    ADMIN(Set.of(Permissions.READ_PERMISSION,Permissions.WRITE_PERMISSION,Permissions.DELETE_PERMISSION)),
    USER(Set.of(Permissions.READ_PERMISSION));

   private final Set<Permissions> permissions;

    Roles(Set<Permissions> permissions) {
        this.permissions = permissions;
    }

    public Set<Permissions> getPermissions() {
        return permissions;
    }
}
