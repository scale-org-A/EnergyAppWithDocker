package ro.tuc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.tuc.entities.DeviceMirror;

public interface DeviceMirrorRepository extends JpaRepository<DeviceMirror, Long> { }

