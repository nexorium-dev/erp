package com.erp.dtos;

import com.erp.enums.UserRole;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response {

    //Generic
    private int status;
    private String message;
    private String data;

    //For Login
    private String userName;
    private String token;
    private UserRole role;
    private String expirationTime;

    //For User;
    private UserDTO user;
    private List<UserDTO> users;

    private List<UserRole> roles;

    //For pagination
    private Integer totalPages;
    private Long totalElements;


    private final LocalDateTime  timestamp = LocalDateTime.now();

}
