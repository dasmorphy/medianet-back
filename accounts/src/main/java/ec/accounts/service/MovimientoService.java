package ec.accounts.service;

import ec.accounts.dto.MovimientoRequest;
import ec.accounts.dto.MovimientoResponse;

import java.util.List;

public interface MovimientoService {

    List<MovimientoResponse> findAll();

    MovimientoResponse findById(Long id);

    MovimientoResponse create(MovimientoRequest request);

    void delete(Long id);
}
