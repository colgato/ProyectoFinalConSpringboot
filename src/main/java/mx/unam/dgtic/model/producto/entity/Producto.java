package mx.unam.dgtic.model.producto.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import mx.unam.dgtic.model.detallepedido.entity.DetallePedido;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;

import java.math.BigDecimal;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Builder
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private int id;

    @Column
    @Size(max = 100, message = "{notationEntityMessages.productNameOverflow}")
    @NotBlank(message = "{notationEntityMessages.productNameBlank}")
    private String nombre;

    @Column
    @Size(max =300, message = "{notationEntityMessages.productDescriptionOverflow}")
    private String descripcion;

    @Column(precision = 10, scale = 2)
    @NotNull(message = "{notationEntityMessages.productPriceNull}")
    @Min(value = 0, message = "{notationEntityMessages.productPriceInvalid}")
    private BigDecimal precio;

    @Column
    private boolean disponibilidad=true; //true por defecto

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_establecimiento")
    @JsonBackReference("establecimiento-productos")
    private Establecimiento establecimiento;

    @JsonProperty("id_establecimiento")
    public Integer getIdEstablecimiento() {
        return establecimiento != null ? establecimiento.getId() : null;
    }

    @OneToMany(mappedBy = "producto", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<DetallePedido> detallePedidos;

    public Producto(int id) {
        this.id = id;
    }
}
