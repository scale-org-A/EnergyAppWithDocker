package com.example.demo.dtos;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class UserCreateDTO {
    private String username;
    private String firstName;
    private String lastName;
    private Integer age;
    private String email;
    private Long roleId;
}
