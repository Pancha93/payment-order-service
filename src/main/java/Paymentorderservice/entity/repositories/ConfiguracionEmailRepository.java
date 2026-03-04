package Paymentorderservice.entity.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import Paymentorderservice.entity.entities.ConfiguracionEmail;

public interface ConfiguracionEmailRepository extends JpaRepository<ConfiguracionEmail, Long> {
}
