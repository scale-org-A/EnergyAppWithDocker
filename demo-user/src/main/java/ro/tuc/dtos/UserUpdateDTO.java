package ro.tuc.dtos;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class UserUpdateDTO {
    private Long id;
    private Long credentialId;
    private String username;
    private String firstName;
    private String lastName;
    private Integer age;
    private String email;
    private Long roleId;
}

