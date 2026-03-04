package Paymentorderservice.entity.dto;

import java.time.LocalDate;
import lombok.*;
import Paymentorderservice.entity.entities.*;

/**
 * DTO (Data Transfer Object) para la entidad Ordenpago.
 * Esta clase se utiliza para transferir datos de Ordenpago entre diferentes capas de la aplicación.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrdenpagoDTO {

    /**
     * Campo que representa numeroOrden
     */
    private String numeroOrden;

    /**
     * Campo que representa estado
     */
    private String estado;

    /**
     * Campo que representa facturaUrl
     */
    private String facturaUrl;

    /**
     * Campo que representa facturaImagen
     */
    private String facturaImagen;

    /**
     * Campo que representa fechaCreacion
     */
    private LocalDate fechaCreacion;

    /**
     * Campo que representa fechaDecision
     */
    private LocalDate fechaDecision;

    /**
     * Campo que representa el creador del registro.
     */
    private String creador;

}
