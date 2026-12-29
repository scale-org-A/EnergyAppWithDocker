package com.example.demo.dtos.credidentials;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class CredentialDTO {
    private Long id;
    private String username;
    private String password;
    private String role;
}
