package Paymentorderservice.seguridad.service;

import Paymentorderservice.seguridad.dto.AccionObjetoDTO;
import Paymentorderservice.seguridad.dto.RolDTO;
import Paymentorderservice.seguridad.dto.SaveRolRol;
import Paymentorderservice.seguridad.dto.SaveUsuarioRol;
import Paymentorderservice.seguridad.persistence.entities.Rol;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface RoleService {
    Optional<Rol> findDefaultRole();

    Optional<Rol> findByNombre(String name);

    Rol crearRol(Rol rol);


    List<RolDTO> getRoles();

    Boolean agregarRol(SaveRolRol saveRolRol);

    List<AccionObjetoDTO> getPermisosPorRolOUsuario(Long rolId, Long userId);

    Optional<Rol> findById(Long id);

    boolean quitarRolHijo(Long rolPadreId, Long rolHijoId);

    boolean eliminarRolPadre(Long rolPadreId);
}
