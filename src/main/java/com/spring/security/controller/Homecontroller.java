package com.spring.security.controller;

import com.spring.security.config.JwtUtils;
import com.spring.security.config.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Homecontroller {

    @Autowired
    AuthenticationManager authenticationManager=null;
    @Autowired
    JwtUtils jwtUtils;

@GetMapping("/hello")

    public String hello(){
    return "Hello";
}

    @GetMapping("/admin/hello")
    public String sayAdminHello(){
        return "Hello Admin";
    }
    @GetMapping("/user/hello")
    public String sayUserHello(){
        return "Hello User";
    }

    @PostMapping("/singin")
    public String login(@RequestBody LoginRequest loginRequest) {
        Authentication authentication;
        try {

            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );
        } catch (AuthenticationException e) {
            e.printStackTrace();
            return "Could not authentication";
        }

        SecurityContextHolder.getContext().setAuthentication(authentication);
       UserDetails userDetails= (UserDetails) authentication.getPrincipal();
      String jwtToken= jwtUtils.generateTokenFromusername(userDetails);
      return jwtToken;
}


}
