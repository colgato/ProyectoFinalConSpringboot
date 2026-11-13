package mx.unam.dgtic.repository;

import mx.unam.dgtic.model.entity.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

//Todos estos queries están en entidad pago
public interface PagoRepository extends JpaRepository<Pago, Integer> {

    BigDecimal calcularPromedioMonto();
    List<Pago> buscarPagosDescPorFecha();
    List<Pago> buscarPagosPorEstado(@Param("estado")Pago.EstadoPago estadoPago);
    List<Pago> buscarPorMetodoPago(@Param("metodoPago")Pago.MetodoPago metodoPago);

    //esta es native
    List<Pago> buscarPorRangoFechas(
            @Param("fechaInicio")Date fechaInicio,
            @Param("fechaFin")Date fechaFin
            );
}
