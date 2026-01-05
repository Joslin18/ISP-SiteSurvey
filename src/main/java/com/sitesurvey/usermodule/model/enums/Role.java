package com.sitesurvey.usermodule.model.enums;

import lombok.Getter;

@Getter
public enum Role {
    SUPER_ADMIN("Super Admin"),
    ORG_ADMIN("Organization Admin"),
    ENGINEER("Engineer");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }
}

