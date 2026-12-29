package com.example.demo.services;

import com.example.demo.entities.Credential;
import com.example.demo.entities.CredentialPrincipal;
import com.example.demo.repositories.CredentialsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;


@Service
public class MyUserDetailsService implements UserDetailsService{

    @Autowired
    private CredentialsRepository credentialsRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Credential credential = credentialsRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + credential.getRole().getName());
        System.out.println("ROLE_" + credential.getRole().getName());

        return new CredentialPrincipal(credential, Collections.singletonList(authority));

//        return org.springframework.security.core.userdetails.User.builder()
//                .username(credential.getUsername())
//                .password(credential.getPassword())
//                .authorities(authority)
//                .build();
    }

    public UserDetails loadUserByUserId(Long userId) throws UsernameNotFoundException {
        return credentialsRepository.findById(userId)
                .map(credential -> new CredentialPrincipal(credential, Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + credential.getRole().getName()))))
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
