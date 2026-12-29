package ro.tuc.dtos;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class UserDTO {
    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private Integer age;
    private String email;
    private Long roleId;

    public UserDTO(Long id, String username) {
        this.id = id;
        this.username = username;
    }
}

