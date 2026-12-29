package ro.tuc.mapper;

import org.springframework.stereotype.Component;
import ro.tuc.dtos.UserRequestDTO;
import ro.tuc.dtos.UserResponseDTO;
import ro.tuc.dtos.UserUpdateDTO;
import ro.tuc.entities.User;
import java.util.Optional;

@Component
public class UserMapper {

    public User toEntity(UserRequestDTO dto) {
        return User.builder()
                .username(dto.getUsername())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .age(dto.getAge())
                .email(dto.getEmail())
                .roleId(dto.getRoleId())
                .build();
    }


    public UserResponseDTO toResponseDTO(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .age(user.getAge())
                .email(user.getEmail())
                .roleId(user.getRoleId())
                .build();
    }

    public User applyUpdate(User existingUser, UserUpdateDTO updateDTO) {
        Optional.ofNullable(updateDTO.getUsername()).ifPresent(existingUser::setUsername);
        Optional.ofNullable(updateDTO.getFirstName()).ifPresent(existingUser::setFirstName);
        Optional.ofNullable(updateDTO.getLastName()).ifPresent(existingUser::setLastName);
        Optional.ofNullable(updateDTO.getAge()).ifPresent(existingUser::setAge);
        Optional.ofNullable(updateDTO.getEmail()).ifPresent(existingUser::setEmail);
        Optional.ofNullable(updateDTO.getRoleId()).ifPresent(existingUser::setRoleId);
        return existingUser;
    }
}
