package mx.unam.dgtic.service;


import mx.unam.dgtic.model.establecimiento.dto.EstablecimientoDTO;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;

import java.util.List;
import java.util.Optional;

public interface IEstablecimientoService {
     Long countEstablecimientos();
     List<Establecimiento> showEstablecimientosNames();
     Optional<Establecimiento> findEstablecimientoByCorreo(String correo);
     void guardar(EstablecimientoDTO establecimientoDto);
}
