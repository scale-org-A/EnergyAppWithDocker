package ro.tuc.dtos;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class UserRequestDTO {
    private String username;
    private String firstName;
    private String lastName;
    private Integer age;
    private String email;
    private Long roleId;
}

