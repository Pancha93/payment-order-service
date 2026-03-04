package Paymentorderservice.entity.services.impl;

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
 * Implementación del servicio {@link OrdenpagoService} que proporciona
 * la lógica de negocio para gestionar entidades {@link Ordenpago}.
 * <p>Esta implementación se encarga de la gestión completa del ciclo de vida de las entidades,
 * incluyendo operaciones CRUD y métodos de negocio específicos.</p>
 */
@Service
@Transactional
public class OrdenpagoServiceImpl implements OrdenpagoService {

    private static final Logger log = LoggerFactory.getLogger(OrdenpagoServiceImpl.class);

@Autowired
private HibernateFilterActivator filterActivator;     /** Repositorio para acceder a los datos de la entidad */
    private final OrdenpagoRepository repository;

    /**
     * Constructor que inicializa el servicio con su repositorio correspondiente.
     * @param repository Repositorio para la entidad Ordenpago
     */
    @Autowired
    public OrdenpagoServiceImpl(OrdenpagoRepository repository) {
        this.repository = repository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Ordenpago> findAll() {
        filterActivator.activarFiltro(Ordenpago.class);
        return repository.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Ordenpago> findById(Long id) {
        return repository.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Ordenpago save(OrdenpagoDTO dto) {
        Ordenpago entity = new Ordenpago();
        for (java.lang.reflect.Field field : dto.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                java.lang.reflect.Field entityField = entity.getClass().getDeclaredField(field.getName());
                entityField.setAccessible(true);
                entityField.set(entity, field.get(dto));
            } catch (NoSuchFieldException | IllegalAccessException e) {
                log.error("Error al copiar la propiedad '{}' del DTO a la entidad", field.getName(), e);
            }
        }
        return repository.save(entity);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Ordenpago update(long id, OrdenpagoDTO dto) {
        Optional<Ordenpago> optionalEntity = repository.findById(id);
        if (optionalEntity.isPresent()) {
            Ordenpago entity = optionalEntity.get();
            for (java.lang.reflect.Field field : dto.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                try {
                    java.lang.reflect.Field entityField = entity.getClass().getDeclaredField(field.getName());
                    entityField.setAccessible(true);
                    entityField.set(entity, field.get(dto));
                } catch (NoSuchFieldException | IllegalAccessException e) {
                    log.error("Error al copiar la propiedad '{}' del DTO a la entidad", field.getName(), e);
                }
            }
            return repository.save(entity);
        } else {
            throw new RuntimeException("Entity not found");
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

}
