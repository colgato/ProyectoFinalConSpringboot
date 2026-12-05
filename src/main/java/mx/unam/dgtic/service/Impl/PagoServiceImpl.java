package mx.unam.dgtic.service.Impl;

import mx.unam.dgtic.model.pago.entity.Pago;
import mx.unam.dgtic.repository.PagoRepository;
import mx.unam.dgtic.service.IPagoService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Service
public class PagoServiceImpl implements IPagoService {
    private final PagoRepository pagoRepository;

    public PagoServiceImpl(PagoRepository pagoRepository) {
        this.pagoRepository = pagoRepository;
    }

    @Override
    public List<Pago> buscarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        Date fechaInicio1 = Date.from(fechaInicio.atStartOfDay(ZoneId.systemDefault()).toInstant()); //parsea a date desde que inicia el dia
        Date fechaFin1 = Date.from(fechaFin.atTime(23, 59, 59).atZone(ZoneId.systemDefault()).toInstant()); //parse a date hasta que termina el dia
        return pagoRepository.buscarPorRangoFechas(fechaInicio1, fechaFin1);
    }
}
