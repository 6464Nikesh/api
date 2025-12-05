package com.api.api.controllers;

import com.api.api.models.LoginModel;
import com.api.api.models.User;
import com.api.api.models.AuthResponseModel;
import com.api.api.services.AuthServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController()
public class AuthController {

    @Autowired
    AuthServices authServices;

    @PostMapping("/login")
    public AuthResponseModel login(@RequestBody LoginModel loginModel) {
        return authServices.login(loginModel);
    }

    @PostMapping("/signup")
    public AuthResponseModel signUp(@RequestBody User user) {
        return authServices.signUp(user);
    }
}
