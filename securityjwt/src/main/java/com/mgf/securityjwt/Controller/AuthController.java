package com.mgf.securityjwt.Controller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mgf.securityjwt.Entity.User;
import com.mgf.securityjwt.Security.TokenUtil;
import com.mgf.securityjwt.Service.UserService;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private UserService userService;

//    POST http://localhost:8080/auth/signup
    @PostMapping("/signup")
    public User signup(@RequestBody User user) {
        log.info("User signup: {}", user.getEmail());
        return userService.signup(user);
    }

    @PostMapping ("/signin")
    public String signin(@RequestBody User request) {
        log.info("Signin attempt: {}", request.getEmail());

        User user = userService.signin(
                request.getEmail(),
                request.getPassword()
        );
        return TokenUtil.generateToken(user.getId());
    }
}

