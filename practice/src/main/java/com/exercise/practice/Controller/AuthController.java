//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.exercise.practice.Controller;

import com.exercise.practice.Dto.LoginRequest;
import com.exercise.practice.Utility.JwtUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    public AuthController() {
    }

    @PostMapping({"/login"})
    public String login(@RequestBody LoginRequest request) {
        return "ranjith".equals(request.getUsername()) && "1234".equals(request.getPassword()) ? JwtUtil.generateToken(request.getUsername()) : "invalid credentials";
    }

    @GetMapping({"/hello"})
    public String hello(@RequestHeader("Authorization") String token) {
        String username = JwtUtil.validateToken(token.replace("Bearer", ""));
        return "hello" + username;
    }
}
