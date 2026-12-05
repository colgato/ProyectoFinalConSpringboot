package mx.unam.dgtic.mod6E2Junit;

import jakarta.transaction.Transactional;
import mx.unam.dgtic.model.pago.entity.Pago;
import mx.unam.dgtic.repository.PagoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

@SpringBootTest
@Transactional
public class ConsultasNombradasEnEntidad {
    private final static String NOMBRE="Luis Angel Romo Aldaco";

    @Autowired
    PagoRepository pagoRepository;

    @Test
    void operacionesDePagos() throws ParseException {
        System.out.println(NOMBRE);

        List<Pago> pago= pagoRepository.buscarPorMetodoPago(Pago.MetodoPago.EFECTIVO);
        System.out.println("Buscar id pagos con "+Pago.MetodoPago.EFECTIVO);
        pago.forEach(p->{
            System.out.println(p.getId()+" "+p.getMetodoPago());
        });
        System.out.println("Buscar id pagos con estado "+Pago.EstadoPago.APROBADO);
        pago=pagoRepository.buscarPagosPorEstado(Pago.EstadoPago.APROBADO);
        pago.forEach(p->{
            System.out.println(p.getId()+" "+ p.getEstado());
        });

        System.out.println("Pagos por fecha descendente");
        pagoRepository.buscarPagosDescPorFecha().forEach(p->{
            String fecha = p.getFecha()
                    .toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            System.out.println("Id: "+p.getId()+", fecha: "+fecha);
        });

        System.out.println(NOMBRE);
        BigDecimal promedio= pagoRepository.calcularPromedioMonto();
        System.out.println("Calcular histórico promedio de ventas: "+(promedio != null ? "$"+promedio : "No existe histórico"));


        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

        Date fechaInicio = formato.parse("2024-01-01");
        Date fechaFin = formato.parse("2024-02-28");
        System.out.println("Mostrar pagos de enero a febrero: ");
        pago = pagoRepository.buscarPorRangoFechas(fechaInicio, fechaFin);
        pago.forEach(p->{
            System.out.println("Id: "+ p.getId()+ " fecha: "+formato.format(p.getFecha()));
        });
    }
}
