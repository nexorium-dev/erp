package com.erp.enums;

public enum UserRole {

    ADMIN("Admin"),
    MANAGER("Manager");

    private String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getRole(){
        return role;
    }

}
