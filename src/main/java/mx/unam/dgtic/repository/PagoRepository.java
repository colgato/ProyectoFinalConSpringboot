package mx.unam.dgtic.repository;

import mx.unam.dgtic.model.pago.entity.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

//Todos estos queries están en entidad pago
@Repository("pagoRepository")
public interface PagoRepository extends JpaRepository<Pago, Integer> {

    BigDecimal calcularPromedioMonto();
    List<Pago> buscarPagosDescPorFecha();
    List<Pago> buscarPagosPorEstado(@Param("estado")Pago.EstadoPago estadoPago);
    List<Pago> buscarPorMetodoPago(@Param("metodoPago")Pago.MetodoPago metodoPago);

    //esta es native
    @Query(name = "Pago.buscarPorRangoFechas", nativeQuery = true)
    List<Pago> buscarPorRangoFechas(
            @Param("fechaInicio")Date fechaInicio,
            @Param("fechaFin")Date fechaFin
            );
}
