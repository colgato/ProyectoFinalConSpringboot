package mx.unam.dgtic.service;

import mx.unam.dgtic.model.pago.entity.Pago;

import java.time.LocalDate;
import java.util.List;

public interface IPagoService {
    List<Pago> buscarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin);
}
