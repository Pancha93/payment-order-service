package Paymentorderservice.seguridad.persistence.repository;

import Paymentorderservice.seguridad.persistence.entities.TipoObjeto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TipoObjetoRepository extends JpaRepository<TipoObjeto, Long> {

    Optional<TipoObjeto> findByDescripcion(String descripcion);
}
