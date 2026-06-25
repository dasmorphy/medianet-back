package ec.accounts.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import ec.accounts.client.ClienteClient;
import ec.accounts.dto.ClienteDto;
import ec.accounts.dto.CuentaRequest;
import ec.accounts.dto.MovimientoRequest;
import ec.accounts.entity.TipoCuenta;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * F6 - Prueba de integración del flujo completo: persistencia de cuenta y
 * movimientos sobre H2, incluyendo la validación de saldo (F3).
 * El microservicio de clientes se simula con un {@link MockBean}.
 */
@SpringBootTest
@AutoConfigureMockMvc
class MovimientoFlowIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ClienteClient clienteClient;

    @BeforeEach
    void setUp() {
        ClienteDto cliente = new ClienteDto();
        cliente.setClienteId("CLI-001");
        cliente.setNombre("Jose Lema");
        cliente.setEstado(true);
        when(clienteClient.getCliente(anyString())).thenReturn(cliente);
    }

    @Test
    void flujoCompleto_creaCuenta_deposita_retira_yValidaSaldo() throws Exception {
        CuentaRequest cuenta = new CuentaRequest();
        cuenta.setNumeroCuenta("999999");
        cuenta.setTipoCuenta(TipoCuenta.AHORRO);
        cuenta.setSaldoInicial(new BigDecimal("1000.00"));
        cuenta.setEstado(true);
        cuenta.setClienteId("CLI-001");

        mockMvc.perform(post("/cuentas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cuenta)))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/movimientos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(movimiento("999999", "-600.00"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.saldo").value(400.00))
                .andExpect(jsonPath("$.tipoMovimiento").value("DEBITO"));

        mockMvc.perform(post("/movimientos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(movimiento("999999", "100.00"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.saldo").value(500.00))
                .andExpect(jsonPath("$.tipoMovimiento").value("CREDITO"));

        mockMvc.perform(post("/movimientos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(movimiento("999999", "-600.00"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Saldo no disponible"))
                .andExpect(jsonPath("$.status").value(400));
    }

    private MovimientoRequest movimiento(String numeroCuenta, String valor) {
        MovimientoRequest req = new MovimientoRequest();
        req.setNumeroCuenta(numeroCuenta);
        req.setValor(new BigDecimal(valor));
        return req;
    }
}
