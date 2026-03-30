package com.erp.controllers;


import com.erp.dtos.Response;
import com.erp.dtos.UserDTO;
import com.erp.models.User;
import com.erp.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

//    @PostMapping("/create")
//    public ResponseEntity<Response> createUser(@RequestBody @Valid RegisterRequest registerRequest){
//        return  ResponseEntity.ok(userService.registerUser(registerRequest));
//    }

    @GetMapping("/all")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Response> getAllusers(){
        return  ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response> getUserById(@PathVariable Long id){
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Response> updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO){
        return ResponseEntity.ok(userService.updateUser(id,userDTO));
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Response> deleteUser(@PathVariable Long id){
        return ResponseEntity.ok(userService.deleteUser(id));
    }

//    @GetMapping("/transaction/{userId}")
//    public ResponseEntity<ResponseDTO> getUserTransactions(@PathVariable Long userId){
//        return ResponseEntity.ok(userService.getUserTransactions(userId));
//    }

    @GetMapping("/current")
    public ResponseEntity<User> getCurrentLoggedInUser(){
        return ResponseEntity.ok(userService.getCurrentLoggedInUser());
    }

}
