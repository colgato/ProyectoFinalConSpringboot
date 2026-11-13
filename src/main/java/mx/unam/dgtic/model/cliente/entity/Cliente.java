package mx.unam.dgtic.model.cliente.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import mx.unam.dgtic.model.entity.Pedido;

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
    @Size(max = 100, message = "${notationEntityMessages.nameOverflow}")
    @NotBlank(message = "${notationEntityMessages.nameBlank}")
    private String nombre;

    @Column
    @Size(max = 100, message = "${notationEntityMessages.lastNameOverflow}")
    @NotBlank(message = "${notationEntityMessages.lastNameBlank}")
    private String apellidos;

    @Column
    @Email
    @NotBlank(message = "${notationEntityMessages.emailBlank}")
    private String correo;

    @Column(name = "telefono_de_contacto")
    @Size(max = 14, message = "${notationEntityMessages.mobileNumberOverflow}")
    private String telefono_de_contacto;

    @OneToMany(mappedBy = "cliente")
    private List<Pedido> pedidos;

    public Cliente(int id) {
        this.id = id;
    }

    public Cliente(Integer id_cliente, String nombre, String apellidos, String correo, String telefono_de_contacto) {
        this.id = id_cliente;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correo = correo;
        this.telefono_de_contacto = telefono_de_contacto;
    }

    public Integer getId() {
        return id;
    }
}
