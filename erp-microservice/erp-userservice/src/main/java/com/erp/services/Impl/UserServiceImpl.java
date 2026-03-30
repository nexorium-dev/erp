package com.erp.services.Impl;

import com.erp.dtos.LoginRequestDTO;
import com.erp.dtos.Response;
import com.erp.dtos.RegisterRequestDTO;
import com.erp.dtos.UserDTO;
import com.erp.enums.UserRole;
import com.erp.enums.UserStatus;
import com.erp.exceptions.InvalidCredentialsException;
import com.erp.exceptions.NotFoundException;
import com.erp.models.User;
import com.erp.repositories.UserRepository;
import com.erp.security.JwtUtils;
import com.erp.services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;
    private final JwtUtils jwtUtils;

    @Override
    public Response registerUser(RegisterRequestDTO registerRequestDTO) {

        UserRole role = registerRequestDTO.getRole() != null ? registerRequestDTO.getRole() : UserRole.MANAGER;
        UserStatus status = registerRequestDTO.getRole() != null ? registerRequestDTO.getStatus() : UserStatus.Active;

        User userToSave = User.builder()
                .name(registerRequestDTO.getName())
                .email(registerRequestDTO.getEmail())
                .password(passwordEncoder.encode(registerRequestDTO.getPassword()))
                .phoneNumber(registerRequestDTO.getPhoneNumber())
                .role(role)
                .status(status)
                .build();

        userRepository.save(userToSave);

        String token = jwtUtils.generateToken(registerRequestDTO.getEmail());

        return Response.builder()
                .status(200)
                .message("User was successfully registered")
                .token(token)
                .role(role)
                .build();
    }

    @Override
    public Response loginUser(LoginRequestDTO loginRequestDTO) {
        User user = userRepository.findByEmail(loginRequestDTO.getEmail())
                .orElseThrow(() -> new NotFoundException("Email Not Found"));
        if (!passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Password Does Not Match");
        }
        String token = jwtUtils.generateToken(user.getEmail());

        return Response.builder()
                .status(200)
                .message("User Logged in Successfully")
                .userName(user.getName())
                .role(user.getRole())
                .token(token)
                .expirationTime("6 Months")
                .build();
    }

    @Override
    public Response getAllUsers() {

        List<User> users = userRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));

        //users.forEach(user -> user.setTransactions(null));

        List<UserDTO> userDTOS = modelMapper.map(users, new TypeToken<List<UserDTO>>() {
        }.getType());

        return Response.builder()
                .status(200)
                .message("Success")
                .users(userDTOS)
                .build();
    }

    @Override
    public User getCurrentLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new NotFoundException("User Not Found"));
        //user.setTransactions(null);
        return user;
    }

    @Override
    public Response getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User Not Found"));

        UserDTO userDTO = modelMapper.map(user, UserDTO.class);

        //userDTO.setTransactions(null);

        return Response.builder()
                .status(200)
                .message("Success")
                .user(userDTO)
                .build();
    }

    @Override
    public Response updateUser(Long id, UserDTO userDTO) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User Not Found"));
        if (userDTO.getEmail() != null) existingUser.setEmail(userDTO.getEmail());
        if (userDTO.getPhone() != null) existingUser.setPhoneNumber(userDTO.getPhone());
        if (userDTO.getName() != null) existingUser.setName(userDTO.getName());
        if (userDTO.getUserRole() != null) existingUser.setRole(userDTO.getUserRole());

        if (userDTO.getPassword() != null && !userDTO.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        }

        userRepository.save(existingUser);

        return Response.builder()
                .status(200)
                .message("User Successfully Updated")
                .build();

    }

    @Override
    public Response deleteUser(Long id) {
        userRepository.findById(id).orElseThrow(() -> new NotFoundException("User Not Found"));
        userRepository.deleteById(id);
        return Response.builder()
                .status(200)
                .message("User Successfully Deleted")
                .build();
    }



//    @Override
//    public ResponseDTO getUserTransactions(Long id) {
//        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User Not Found"));
//
//        UserDTO userDTO = modelMapper.map(user, UserDTO.class);
//
//        userDTO.getTransactions().forEach(transactionDTO -> {
//            transactionDTO.setUser(null);
//            transactionDTO.setSupplier(null);
//        });
//
//        return ResponseDTO.builder()
//                .status(200)
//                .message("Success")
//                .user(userDTO)
//                .build();
//
//    }

}
