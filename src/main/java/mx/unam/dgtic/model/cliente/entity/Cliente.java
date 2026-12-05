package mx.unam.dgtic.model.cliente.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import mx.unam.dgtic.model.pedido.entity.Pedido;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Builder
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private int id;

    @Column
    @Size(max = 100, message = "{notationEntityMessages.nameOverflow}")
    @NotBlank(message = "{notationEntityMessages.nameBlank}")
    private String nombre;

    @Column
    @Size(max = 100, message = "{notationEntityMessages.lastNameOverflow}")
    @NotBlank(message = "{notationEntityMessages.lastNameBlank}")
    private String apellidos;

    @Column
    @Email(message = "{notationEntityMessages.emailInvalid}")
    @NotBlank(message = "{notationEntityMessages.emailBlank}")
    private String correo;

    @Column(name = "telefono_de_contacto")
    @Size(max = 14, message = "{notationEntityMessages.mobileNumberOverflow}")
    @Pattern(regexp = "^[0-9+#]*$",
            message = "{notationEntityMessages.mobileNumberInvalid}")
    private String telefono;

    @OneToMany(mappedBy = "cliente")
    @JsonManagedReference("pedidos-cliente")
    private List<Pedido> pedidos;

    public Cliente(int id) {
        this.id = id;
    }

    public Cliente(Integer id_cliente, String nombre, String apellidos, String correo, String telefono) {
        this.id = id_cliente;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correo = correo;
        this.telefono = telefono;
    }

    public Integer getId() {
        return id;
    }
}
