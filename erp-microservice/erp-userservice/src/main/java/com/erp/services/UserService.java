package com.erp.services;

import com.erp.dtos.LoginRequestDTO;
import com.erp.dtos.Response;
import com.erp.dtos.RegisterRequestDTO;
import com.erp.dtos.UserDTO;
import com.erp.models.User;

public interface UserService {
    Response registerUser(RegisterRequestDTO registerRequestDTO);

    Response loginUser(LoginRequestDTO loginRequestDTO);

    Response getAllUsers();

    User getCurrentLoggedInUser();

    Response getUserById(Long id);

    Response updateUser(Long id, UserDTO userDTO);

    Response deleteUser(Long id);

    //ResponseDTO getUserTransactions(Long id);
}
