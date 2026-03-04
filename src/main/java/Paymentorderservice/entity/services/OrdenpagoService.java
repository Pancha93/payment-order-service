package Paymentorderservice.entity.services;

import java.util.*;
import java.util.Collection;
import java.util.Optional;
import Paymentorderservice.entity.dto.OrdenpagoDTO;
import Paymentorderservice.entity.entities.Ordenpago;
import Paymentorderservice.entity.repositories.OrdenpagoRepository;
import Paymentorderservice.entity.services.OrdenpagoService;
import Paymentorderservice.seguridad.Interceptor.HibernateFilterActivator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio que gestiona las operaciones de negocio para la entidad {@link Ordenpago}.
 * <p>Este servicio proporciona una capa de abstracción entre la capa de repositorio y la capa de controlador,
 * implementando la lógica de negocio necesaria para el manejo de entidades Ordenpago.</p>
 */
public interface OrdenpagoService {

    /**
     * Recupera todas las entidades Ordenpago almacenadas.
     * @return Lista de todas las entidades Ordenpago encontradas
     */
    List<Ordenpago> findAll();

    /**
     * Busca una entidad Ordenpago por su identificador.
     * @param id Identificador único de la entidad
     * @return Optional que contiene la entidad si existe, vacío si no se encuentra
     */
    Optional<Ordenpago> findById(Long id);

    /**
     * Guarda una nueva entidad Ordenpago en la base de datos.
     * @param dto DTO con los datos de la entidad a crear
     * @return La entidad Ordenpago creada y persistida
     */
    Ordenpago save(OrdenpagoDTO dto);

    /**
     * Actualiza una entidad Ordenpago existente.
     * @param id Identificador de la entidad a actualizar
     * @param updateDTO DTO con los nuevos datos de la entidad
     * @return La entidad Ordenpago actualizada
     * @throws RuntimeException si no se encuentra la entidad
     */
    Ordenpago update(long id, OrdenpagoDTO updateDTO);

    /**
     * Elimina una entidad Ordenpago por su identificador.
     * @param id Identificador de la entidad a eliminar
     */
    void deleteById(Long id);

}
