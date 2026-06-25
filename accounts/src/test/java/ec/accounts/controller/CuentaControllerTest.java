package ec.accounts.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import ec.accounts.dto.CuentaRequest;
import ec.accounts.dto.CuentaResponse;
import ec.accounts.entity.TipoCuenta;
import ec.accounts.exception.ResourceNotFoundException;
import ec.accounts.service.CuentaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CuentaController.class)
class CuentaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CuentaService service;

    @Test
    void post_createsCuenta_returns201() throws Exception {
        CuentaRequest req = new CuentaRequest();
        req.setNumeroCuenta("478758");
        req.setTipoCuenta(TipoCuenta.AHORRO);
        req.setSaldoInicial(new BigDecimal("2000.00"));
        req.setEstado(true);
        req.setClienteId("CLI-001");

        CuentaResponse response = CuentaResponse.builder()
                .numeroCuenta("478758").tipoCuenta(TipoCuenta.AHORRO)
                .saldoInicial(new BigDecimal("2000.00")).estado(true).clienteId("CLI-001").build();
        when(service.create(any(CuentaRequest.class))).thenReturn(response);

        mockMvc.perform(post("/cuentas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.numeroCuenta").value("478758"))
                .andExpect(jsonPath("$.tipoCuenta").value("AHORRO"));
    }

    @Test
    void get_whenNotFound_returns404() throws Exception {
        when(service.findById(eq("000"))).thenThrow(new ResourceNotFoundException("No existe"));

        mockMvc.perform(get("/cuentas/000"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
