package com.example.demo.dtos.credidentials;

import com.example.demo.enums.RoleName;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDTO {
    private String username;
    private String password;
    private RoleName roleName;
    private String firstName;
    private String lastName;
    private Integer age;
    private String email;
}
