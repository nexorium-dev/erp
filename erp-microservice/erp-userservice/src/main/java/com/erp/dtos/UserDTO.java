package com.erp.dtos;

import com.erp.enums.UserRole;
import com.erp.enums.UserStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)

public class UserDTO {

    private Long id;
    private String name;
    private String email;
    @JsonIgnore
    private String password;
    private String phone;
    private UserRole userRole;
    private UserStatus status;
    private LocalDateTime createdAt;


}
