package tech.facbrito.magalums.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.facbrito.magalums.entity.Status;

public interface StatusRepository  extends JpaRepository<Status, Long> {

}
