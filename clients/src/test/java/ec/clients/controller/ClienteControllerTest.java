package ec.clients.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import ec.clients.dto.ClienteRequest;
import ec.clients.dto.ClienteResponse;
import ec.clients.exception.ResourceNotFoundException;
import ec.clients.service.ClienteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ClienteController.class)
class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ClienteService service;

    @Test
    void post_createsCliente_returns201() throws Exception {
        ClienteRequest req = new ClienteRequest();
        req.setClienteId("CLI-001");
        req.setNombre("Jose Lema");
        req.setIdentificacion("1712345678");
        req.setPassword("1234");
        req.setEstado(true);

        ClienteResponse response = ClienteResponse.builder()
                .clienteId("CLI-001").nombre("Jose Lema").estado(true).build();
        when(service.create(any(ClienteRequest.class))).thenReturn(response);

        mockMvc.perform(post("/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.clienteId").value("CLI-001"))
                .andExpect(jsonPath("$.nombre").value("Jose Lema"));
    }

    @Test
    void post_withInvalidPayload_returns400() throws Exception {
        ClienteRequest req = new ClienteRequest();

        mockMvc.perform(post("/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void get_whenNotFound_returns404() throws Exception {
        when(service.findById(eq("NOPE"))).thenThrow(new ResourceNotFoundException("No existe"));

        mockMvc.perform(get("/clientes/NOPE"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
