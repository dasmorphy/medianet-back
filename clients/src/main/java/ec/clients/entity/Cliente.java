package ec.clients.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Cliente del banco. Hereda los datos personales de {@link Persona}.
 * El identificador {@code clienteId} es a la vez clave primaria y única.
 */
@Entity
@Table(name = "clientes")
@Getter
@Setter
@NoArgsConstructor
public class Cliente extends Persona {

    @Id
    @Column(name = "cliente_id")
    private String clienteId;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private Boolean estado = Boolean.TRUE;
}
