package mx.unam.dgtic.model.detallepedido.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import mx.unam.dgtic.model.pedido.entity.Pedido;
import mx.unam.dgtic.model.producto.entity.Producto;

import java.math.BigDecimal;
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Entity
@Table(name = "detalle_pedido")
public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private int id;

    @Column
    @Min(value =0, message = "{notationEntityMessages.detailsInvalidQuantity}")
    private int cantidad;
    @Column(precision = 10, scale = 2, name = "precio_unitario")
    @NotNull(message = "{notationEntityMessages.productPriceNull}")
    @Min(value = 0, message = "{notationEntityMessages.productPriceInvalid}")
    private BigDecimal precio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pedido", nullable = false)
    @JsonBackReference("detalle-pedido")
    private Pedido pedido;

    public DetallePedido(int id) {
        this.id = id;
    }
}

