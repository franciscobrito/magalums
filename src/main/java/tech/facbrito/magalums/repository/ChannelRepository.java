package tech.facbrito.magalums.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.facbrito.magalums.entity.Channel;

public interface ChannelRepository extends JpaRepository<Channel, Long> {
}
