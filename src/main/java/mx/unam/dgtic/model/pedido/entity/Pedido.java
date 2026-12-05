package mx.unam.dgtic.model.pedido.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import mx.unam.dgtic.model.cliente.entity.Cliente;
import mx.unam.dgtic.model.detallepedido.entity.DetallePedido;
import mx.unam.dgtic.model.trabajador.entity.Trabajador;
import mx.unam.dgtic.converter.EstadoPedidoConverter;

import java.util.Date;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_pedido")
    private int id;
    @Column
    private Date fecha;
    @Column
    @Convert(converter = EstadoPedidoConverter.class)
    private EstadoPedido estado =EstadoPedido.EN_PROCESO; //no me acuerdo que iba a comentar aquí XD

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    @JsonBackReference("pedidos-cliente")
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_trabajador", nullable = false)
    private Trabajador trabajador;

    @OneToMany(mappedBy = "pedido")
    @JsonManagedReference("detalle-pedido")
    private List<DetallePedido> detallePedidos;

    public Pedido (int id) {
        this.id = id;
    }

    @Getter
    public enum EstadoPedido {

        EN_PROCESO("en proceso"),
        LISTO("listo"),
        CANCELADO("cancelado"),
        ENTREGADO("entregado");

        private final String valor;

        EstadoPedido(String valor) {
            this.valor = valor;
        }

    }
}
