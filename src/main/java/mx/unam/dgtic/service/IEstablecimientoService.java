package mx.unam.dgtic.service;


import mx.unam.dgtic.model.cliente.dto.ClienteBusquedaDTO;
import mx.unam.dgtic.model.cliente.entity.Cliente;
import mx.unam.dgtic.model.establecimiento.dto.EstablecimientoBusquedaDTO;
import mx.unam.dgtic.model.establecimiento.dto.EstablecimientoDTO;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;

import java.util.List;
import java.util.Optional;

public interface IEstablecimientoService {
     Long countEstablecimientos();
     List<Establecimiento> showEstablecimientosNames();
     Optional<Establecimiento> findEstablecimientoByCorreo(String correo);
     Optional<Establecimiento> findEstablecimientoByTelefono(String correo);
     Establecimiento guardar(EstablecimientoDTO establecimientoDto);
     Boolean verificarExistenciaDeTelefono(String telefono_de_contacto);
     List<EstablecimientoBusquedaDTO> findEstablecimientoView(String dato);
     void eliminarPorId(Integer id);
     List<Establecimiento> findAll();
     Optional<Establecimiento> findById(Integer id);
     Optional<Establecimiento> actualizar(Integer id, EstablecimientoDTO establecimientoDTO);
     Establecimiento dtoEntity(EstablecimientoDTO establecimientoDTO);
}
