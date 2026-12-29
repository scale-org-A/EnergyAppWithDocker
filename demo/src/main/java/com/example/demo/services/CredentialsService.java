package com.example.demo.services;

import com.example.demo.dtos.UserCreateDTO;
import com.example.demo.dtos.credidentials.CredentialDTO;
import com.example.demo.dtos.credidentials.LoginRequestDTO;
import com.example.demo.dtos.credidentials.RegisterRequestDTO;
import com.example.demo.entities.Credential;
import com.example.demo.entities.Role;
import com.example.demo.handlers.exceptions.model.InvalidCredentialException;
import com.example.demo.repositories.CredentialsRepository;
import com.example.demo.repositories.RoleRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class CredentialsService {
    private final CredentialsRepository credentialsRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;
    private final WebClient userServiceWebClient;

    public CredentialsService(CredentialsRepository credentialsRepository,
                              RoleRepository roleRepository,
                              PasswordEncoder passwordEncoder,
                              JWTService jwtService, WebClient userServiceWebClient) {
        this.credentialsRepository = credentialsRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.userServiceWebClient = userServiceWebClient;
    }

    @Transactional
    public String register(RegisterRequestDTO request) {
        Role role = roleRepository.findRoleByName(request.getRoleName())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        Credential user = Credential.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();

        credentialsRepository.save(user);

        UserCreateDTO userCreateDTO = UserCreateDTO.builder()
                .username(request.getUsername())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .age(request.getAge())
                .email(request.getEmail())
                .roleId(role.getId())
                .build();

        userServiceWebClient.post()
                .uri("")
                .bodyValue(userCreateDTO)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return "User registered successfully!";
    }

        public String login(LoginRequestDTO request) throws InvalidCredentialException {
        Credential user = credentialsRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new InvalidCredentialException("Username or password is incorrect"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialException("Username or password is incorrect");
        }

        CredentialDTO dto = CredentialDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .role(user.getRole().getName().name())
                .build();

        return jwtService.generateToken(dto);
    }

    public List<Credential> findByUsernames(List<String> usernames) {
        return credentialsRepository.findAllByUsernameIn(usernames);
    }
}
