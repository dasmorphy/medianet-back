package ec.clients.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Clase base con los atributos comunes de una persona.
 * Se mapea como {@link MappedSuperclass} para que las entidades hijas
 * (p. ej. {@link Cliente}) hereden sus columnas dentro de su propia tabla.
 */
@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
public abstract class Persona {

    @Column(nullable = false)
    private String nombre;

    private String genero;

    private Integer edad;

    @Column(nullable = false, unique = true)
    private String identificacion;

    private String direccion;

    private String telefono;
}
