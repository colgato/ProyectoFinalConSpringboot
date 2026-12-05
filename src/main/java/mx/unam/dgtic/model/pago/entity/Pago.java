package mx.unam.dgtic.model.pago.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import mx.unam.dgtic.model.pedido.entity.Pedido;
import mx.unam.dgtic.converter.EstadoPagoConverter;
import mx.unam.dgtic.converter.MetodoPagoConverter;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString

@NamedQueries({
        @NamedQuery(name = "Pago.calcularPromedioMonto",
                query = """
            SELECT AVG(p.monto)
            FROM Pago p
            """
        ),
        @NamedQuery(
                name = "Pago.buscarPagosDescPorFecha",
                query = """
            SELECT p
            FROM Pago p
            ORDER BY p.fecha DESC
            """
        ),

        @NamedQuery(
                name = "Pago.buscarPagosPorEstado",
                query = """
            SELECT p
            FROM Pago p
            WHERE p.estado = :estado
            """
        ),
        @NamedQuery(
                name = "Pago.buscarPorMetodoPago",
                query = """
            SELECT p
            FROM Pago p
            WHERE p.metodoPago = :metodoPago
            """
        )
})
@NamedNativeQuery(
        name = "Pago.buscarPorRangoFechas",
        query = """
        SELECT *
        FROM pago
        WHERE fecha_pago BETWEEN :fechaInicio AND :fechaFin
        ORDER BY fecha_pago DESC
        """,
        resultClass = Pago.class
)
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_pago")
    private int id;
    @NotNull(message = "{notationEntityMessages.paymentNotNull}")
    @Column(name="fecha_pago")
    private Date fecha;

    @Column(precision = 10, scale = 2)
    @NotNull(message = "{notationEntityMessages.paymentNotNull}")
    @Min(value = 0, message = "{notationEntityMessages.paymentInvalidAmount}")
    private BigDecimal monto;

    @Column(name = "metodo_pago")
    @NotNull(message = "{notationEntityMessages.paymentMethodNotNull}")
    @Convert(converter = MetodoPagoConverter.class)
    private MetodoPago metodoPago;
    @Column(name = "estado_pago")
    @NotNull(message = "{notationEntityMessages.paymentNotNull}")
    @Convert(converter = EstadoPagoConverter.class)
    private EstadoPago estado = EstadoPago.PENDIENTE;


    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pedido", nullable = false)
    private Pedido pedido;


    public enum EstadoPago {

        PENDIENTE("pendiente"),
        APROBADO("aprobado"),
        RECHAZADO("rechazado");

        private final String valor;

        EstadoPago(String valor) {
            this.valor = valor;
        }

        public String getValor() {
            return valor;
        }
    }

    public enum MetodoPago {

        EFECTIVO("efectivo"),
        TARJETA("tarjeta"),
        TRANSFERENCIA("transferencia"),
        OTRO("otro");


        private final String valor;

        MetodoPago(String valor) {
            this.valor = valor;
        }

        public String getValor() {
            return valor;
        }
    }
}
