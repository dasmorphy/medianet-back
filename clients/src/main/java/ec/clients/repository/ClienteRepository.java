package ec.clients.repository;

import ec.clients.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, String> {

    boolean existsByIdentificacion(String identificacion);
}
