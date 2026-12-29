package ro.tuc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.tuc.entities.UserMirror;

public interface UserMirrorRepository extends JpaRepository<UserMirror, Long> {
}
