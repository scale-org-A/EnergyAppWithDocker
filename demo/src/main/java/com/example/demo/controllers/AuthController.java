package com.example.demo.controllers;

import com.example.demo.dtos.credidentials.LoginRequestDTO;
import com.example.demo.dtos.credidentials.RegisterRequestDTO;
import com.example.demo.entities.Credential;
import com.example.demo.handlers.exceptions.model.InvalidCredentialException;
import com.example.demo.services.CredentialsService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping(value = "/api/auth")
@RequiredArgsConstructor
public class AuthController {
    @Autowired
    private CredentialsService credentialsService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequestDTO request) {
        return credentialsService.register(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDTO request) throws InvalidCredentialException {
        return credentialsService.login(request);
    }

    @PostMapping("/get-ids")
    public Map<String, Long> getCredentialIds(@RequestBody List<String> usernames) {
        List<Credential> credentials = credentialsService.findByUsernames(usernames);
        return credentials.stream()
                .collect(Collectors.toMap(Credential::getUsername, Credential::getId));
    }
}
