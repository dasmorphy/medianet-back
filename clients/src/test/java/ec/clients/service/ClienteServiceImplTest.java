package ec.clients.service;

import ec.clients.dto.ClienteRequest;
import ec.clients.dto.ClienteResponse;
import ec.clients.entity.Cliente;
import ec.clients.exception.DuplicateResourceException;
import ec.clients.exception.ResourceNotFoundException;
import ec.clients.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClienteServiceImplTest {

    @Mock
    private ClienteRepository repository;

    @InjectMocks
    private ClienteServiceImpl service;

    private ClienteRequest sampleRequest() {
        ClienteRequest req = new ClienteRequest();
        req.setClienteId("CLI-001");
        req.setNombre("Jose Lema");
        req.setIdentificacion("1712345678");
        req.setPassword("1234");
        req.setEstado(true);
        return req;
    }

    @Test
    void create_persistsAndReturnsCliente() {
        ClienteRequest req = sampleRequest();
        when(repository.existsById("CLI-001")).thenReturn(false);
        when(repository.existsByIdentificacion("1712345678")).thenReturn(false);
        when(repository.save(any(Cliente.class))).thenAnswer(inv -> inv.getArgument(0));

        ClienteResponse response = service.create(req);

        assertThat(response.getClienteId()).isEqualTo("CLI-001");
        assertThat(response.getNombre()).isEqualTo("Jose Lema");
        assertThat(response.getEstado()).isTrue();
        verify(repository).save(any(Cliente.class));
    }

    @Test
    void create_whenIdAlreadyExists_throwsDuplicate() {
        ClienteRequest req = sampleRequest();
        when(repository.existsById("CLI-001")).thenReturn(true);

        assertThatThrownBy(() -> service.create(req))
                .isInstanceOf(DuplicateResourceException.class);

        verify(repository, never()).save(any());
    }

    @Test
    void findById_whenMissing_throwsNotFound() {
        when(repository.findById("NOPE")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById("NOPE"))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
