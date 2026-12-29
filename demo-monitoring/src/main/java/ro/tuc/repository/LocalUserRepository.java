package ro.tuc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.tuc.entities.LocalUser;

@Repository
public interface LocalUserRepository extends JpaRepository<LocalUser, Long> {}

