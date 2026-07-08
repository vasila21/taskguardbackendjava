
package com.example.taskguard.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.taskguard.entity.SystemAccountEntity;
import com.example.taskguard.exception.ResourceNotFoundException;
import com.example.taskguard.repositories.SystemAccountRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    SystemAccountRepository repository;

    @Override
    public UserDetails loadUserByUsername(String gmail) throws UsernameNotFoundException {

        SystemAccountEntity user = repository.findByGmail(gmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return User.builder()
                .username(user.getGmail())
                .password(user.getPasswordhash())
                .roles(user.getDomainrole().name())
                .build();
    }
}