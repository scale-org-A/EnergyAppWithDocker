package ro.tuc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="users_local")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LocalUser {
    @Id
    private Long userId;
}

