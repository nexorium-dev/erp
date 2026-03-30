package com.erp.controllers;

import com.erp.dtos.Response;
import com.erp.enums.UserRole;
import com.erp.enums.UserStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

@RestController
@RequiredArgsConstructor
@RequestMapping("/master")
public class MasterController {

    @GetMapping("/roles")
    public ResponseEntity<Response> getuserRoles() {

        ObjectMapper objectMapper = new ObjectMapper();
        try {
            String jsonArray = objectMapper.writeValueAsString(
                    Arrays.stream(UserRole.values())
                            .map(UserRole::getRole)
                            .toArray()
            );
            System.out.println(jsonArray);
            return ResponseEntity.ok(Response.builder()
                    .status(200)
                    .message("Success")
                    .data(jsonArray)
                    .build());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(Response.builder()
                    .status(500)
                    .message("Internal Server Error")
                    .build());
        }
    }

    @GetMapping("/status")
    public ResponseEntity<Response> getUserStaus() {

        ObjectMapper objectMapper = new ObjectMapper();

        try {

            String jsonArray = objectMapper.writeValueAsString(
                    Arrays.stream(UserStatus.values())
                            .map(UserStatus::getStatus)
                            .toArray()
            );
            return ResponseEntity.ok(Response.builder()
                    .status(200)
                    .message("Success")
                    .data(jsonArray)
                    .build());

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(Response.builder()
                    .status(500)
                    .message("Internal Server Error")
                    .build());
        }
    }

}
