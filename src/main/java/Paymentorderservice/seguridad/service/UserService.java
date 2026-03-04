package Paymentorderservice.seguridad.service;

import Paymentorderservice.seguridad.dto.AccionObjetoDTO;
import Paymentorderservice.seguridad.dto.SaveUser;
import Paymentorderservice.seguridad.dto.SaveUsuarioRol;
import Paymentorderservice.seguridad.persistence.entities.Usuario;

import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<Usuario> findByUsername(String username);

    Optional<Usuario> findByCorreo(String correo);

    List<Usuario> getUsers();

    Usuario crearUsuario(SaveUser newUser);

    Boolean asignarRol(SaveUsuarioRol saveUsuarioRol);

    Boolean actualizarPrivilegio(AccionObjetoDTO permiso);

    boolean quitarRol(Long usuarioId, Long rolId);

    boolean eliminarUsuario(Long usuarioId);
}

