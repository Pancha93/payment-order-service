/**
 * Ordenpago.java
 * Generado automáticamente el 04/03/2026 10:26:55
 */

package Paymentorderservice.entity.entities;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import Paymentorderservice.entity.annotations.FilePath;
import lombok.*;
import java.util.*;
import java.math.*;
import java.time.*;
import java.io.Serializable;
import Paymentorderservice.seguridad.persistence.entities.Objeto;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

/**
 * Entidad que representa ordenpago en el sistema.
 * Esta clase es una entidad JPA que se mapea a la tabla correspondiente en la base de datos.
 *
 * @author EntityWriter
 * @version 1.0
 */
@Table(name="ordenpago")
@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@FilterDef(name = "filtroCreador", parameters = @ParamDef(name = "creador", type = String.class))
@Filter(name = "filtroCreador", condition = "creador = :creador")
public class Ordenpago implements Serializable {

    /**
     * Identificador unico de la entidad. Este campo representa la clave primaria de la tabla en la base de datos.
     * 
     * Restricciones:
     */
    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ordenpago_id", nullable=false)
    private long id;

    /**
     * Atributo numeroOrden de la entidad OrdenPago
     * 
     * Restricciones:
     */
    @Column(name="numeroOrden", unique=true, nullable=false)
    private String numeroOrden;

    /**
     * Atributo estado de la entidad OrdenPago
     * 
     * Restricciones:
     */
    @Column(name="estado", unique=false, nullable=false)
    private String estado;

    /**
     * Atributo facturaUrl de la entidad OrdenPago
     * 
     * Restricciones:
     */
    @FilePath(type = "file")
    @Column(name="facturaUrl", unique=false, nullable=false)
    private String facturaUrl;

    /**
     * Atributo facturaImagen de la entidad OrdenPago
     * 
     * Restricciones:
     */
    @FilePath(type = "image")
    @Column(name="facturaImagen", unique=false, nullable=false)
    private String facturaImagen;

    /**
     * Atributo fechaCreacion de la entidad OrdenPago
     * 
     * Restricciones:
     */
    @Temporal(TemporalType.DATE)
    @Column(name="fechaCreacion", unique=false, nullable=false)
    private LocalDate fechaCreacion;

    /**
     * Atributo fechaDecision de la entidad OrdenPago
     * 
     * Restricciones:
     */
    @Temporal(TemporalType.DATE)
    @Column(name="fechaDecision", unique=false, nullable=false)
    private LocalDate fechaDecision;

    /**
     * Columna que representa el creador de la entidad.
     */
    @Column(name = "creador")
    private String creador;

    /**
     * Constructor con parámetros.
     * Inicializa una nueva instancia de Ordenpago con los valores especificados.
     *
     * @param numeroOrden Atributo numeroOrden de la entidad OrdenPago
     * @param estado Atributo estado de la entidad OrdenPago
     * @param facturaUrl Atributo facturaUrl de la entidad OrdenPago
     * @param facturaImagen Atributo facturaImagen de la entidad OrdenPago
     * @param fechaCreacion Atributo fechaCreacion de la entidad OrdenPago
     * @param fechaDecision Atributo fechaDecision de la entidad OrdenPago
     * @param creador Columna que representa el creador de la entidad.
     */
    public Ordenpago(String numeroOrden, String estado, String facturaUrl, String facturaImagen, LocalDate fechaCreacion, LocalDate fechaDecision, String creador) {
        this.numeroOrden = numeroOrden;
        this.estado = estado;
        this.facturaUrl = facturaUrl;
        this.facturaImagen = facturaImagen;
        this.fechaCreacion = fechaCreacion;
        this.fechaDecision = fechaDecision;
        this.creador = creador;
    }

}
