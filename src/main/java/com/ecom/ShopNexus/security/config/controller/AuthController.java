package com.ecom.ShopNexus.security.config.controller;



import com.ecom.ShopNexus.security.config.entity.AuthReq;
import com.ecom.ShopNexus.security.config.util.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {


    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JWTUtil jwtUtil;

@PostMapping("/login")
    public String generateToken(@RequestBody AuthReq authReq){

    try {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authReq.getUsername(),authReq.getPassword()));
      return jwtUtil.generateToken(authReq.getUsername());

    }catch (Exception e){
        throw e;
    }

    }

}
