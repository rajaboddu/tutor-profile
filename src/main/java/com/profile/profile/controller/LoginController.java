package com.profile.profile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.profile.profile.request.LoginRequest;
import com.profile.profile.response.LoginResponse;
import com.profile.profile.template.LoginService;

@RestController
@RequestMapping(path = "/login")
@CrossOrigin(origins = "http://localhost:5173")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/user")
    public LoginResponse login(@RequestBody LoginRequest loginRequest) {
        return loginService.login(loginRequest);
    }
    

    @GetMapping("/userCheck")
    public boolean checkUserExists(@RequestParam String userName) {
        return loginService.checkUserExists(userName);
    }
}
