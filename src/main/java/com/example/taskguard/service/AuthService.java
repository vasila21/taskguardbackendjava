
package com.example.taskguard.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.taskguard.entity.SystemAccountEntity;
import com.example.taskguard.repositories.SystemAccountRepository;

@Service
public class AuthService {

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private SystemAccountRepository repo;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

  
    public SystemAccountEntity register(SystemAccountEntity user) {

        user.setPasswordhash(encoder.encode(user.getPasswordhash()));

        return repo.save(user);
    }

    
    public ResponseEntity<?> login(SystemAccountEntity user) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getGmail(),
                        user.getPasswordhash()
                )
        );

        String token = jwtService.generateToken(user.getGmail());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login Successful");
        response.put("token", token);

        return ResponseEntity.ok(response);
    }

    
    public boolean verifyPassword(String gmail, String password) {

        SystemAccountEntity user = repo.findByGmail(gmail)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        return encoder.matches(password, user.getPasswordhash());
    }
}