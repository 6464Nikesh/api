package com.api.api.services;

import com.api.api.models.LoginModel;
import com.api.api.models.User;
import com.api.api.models.AuthResponseModel;
import com.api.api.models.UserDTO;
import com.api.api.repository.AuthRepository;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.jspecify.annotations.NullMarked;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServices implements UserDetailsService {
    private static final Log log = LogFactory.getLog(AuthServices.class);
    private static final Log log1 = LogFactory.getLog(AuthServices.class);

    private final AuthRepository authRepository;
    private String validationMsg;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    public AuthServices(AuthRepository authRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.authRepository = authRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponseModel login(LoginModel lm) {
        AuthResponseModel authResponseModel = null;

        if (!loginValidation(lm)) {
            authResponseModel = new AuthResponseModel(422, validationMsg, null, "");
        } else {


            User user = authRepository.findByEmailId(lm.getEmailId().trim());
            if (user != null) {

                boolean match = passwordEncoder.matches(lm.getPassword().trim(), user.getPassword());


                if (match) {
                    String token = jwtService.generateToken(user.getEmailId());
                    UserDTO userDTO = new UserDTO(user.getId(), user.getUserName(), user.getUserType(), user.getEmailId(), user.getMobileNumber());
                    authResponseModel = new AuthResponseModel(200, "User Logged-in", userDTO, token);
                } else {
                    authResponseModel = new AuthResponseModel(200, "Password is incorrect", null, "");
                }


            } else {
                authResponseModel = new AuthResponseModel(401, "User not found.", null, "");
            }
        }
        return authResponseModel;
    }


    public AuthResponseModel signUp(User user) {
        AuthResponseModel authResponseModel = null;

        if (!signUpValidation(user)) {
            authResponseModel = new AuthResponseModel(422, validationMsg, null, "");
        } else {
            if (!authRepository.existsByEmailId(user.getEmailId())) {


                user.setPassword(passwordEncoder.encode(user.getPassword().trim()));

                String token = jwtService.generateToken(user.getEmailId());
                authRepository.save(user);
                UserDTO userDTO = new UserDTO(user.getId(), user.getUserName(), user.getUserType(), user.getEmailId(), user.getMobileNumber());
                authResponseModel = new AuthResponseModel(201, "User has been created !", userDTO, token);

            } else {
                authResponseModel = new AuthResponseModel(422, "User has already been created !", null, "");
            }
        }
        return authResponseModel;
    }


    boolean signUpValidation(User user) {
        boolean isValidate = true;


        if (user.getUserName().isBlank()) {
            validationMsg = "Enter username.";
            return false;
        } else if (user.getEmailId().isBlank()) {
            validationMsg = "Enter email address.";
            return false;
        } else if (user.getPassword().isBlank()) {
            validationMsg = "Enter password.";
            return false;
        } else if (user.getMobileNumber().isBlank()) {
            validationMsg = "Enter mobile number.";
            return false;
        } else if (user.getUserType().isBlank()) {
            validationMsg = "Enter user type.";
            return false;
        }


        return isValidate;
    }

    boolean loginValidation(LoginModel signUpModel) {
        boolean isValidate = true;


        if (signUpModel.getEmailId().trim().isBlank()) {
            validationMsg = "Enter email.";
            return false;
        } else if (signUpModel.getPassword().trim().isBlank()) {
            validationMsg = "Enter password.";
            return false;
        }


        return isValidate;
    }

    @NullMarked
    @Override
    public UserDetails loadUserByUsername(String userName) {
        User user = authRepository.findByEmailId(userName);

        if (user != null) {
            return org.springframework.security.core.userdetails.User.builder().username(user.getEmailId()).password(user.getPassword()).roles(user.getUserType()).build();
        } else {
            return null;
        }
    }
}
