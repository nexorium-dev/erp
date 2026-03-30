package com.erp.enums;

public enum UserStatus {

    Active("Active"),
    InActive("In-Active");

    private String Status;

    UserStatus(String status){
        this.Status = status;
    }

    public String getStatus(){
        return Status;
    }

}
