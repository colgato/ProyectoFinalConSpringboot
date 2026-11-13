package mx.unam.dgtic.model.establecimiento.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import mx.unam.dgtic.model.entity.Producto;
import mx.unam.dgtic.model.entity.Trabajador;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Builder
public class Establecimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_establecimiento")
    private int id;

    @Column
    @Size(max = 100, message = "${notationEntityMessages.businessNameOverflow}")
    @NotBlank(message = "${notationEntityMessages.businessNameBlank}")
    private String nombre;

    @Column(name = "telefono_de_contacto")
    @Size(min = 1, max = 14, message = "${notationEntityMessages.mobileNumberOverflow}")
    @NotBlank(message = "${notationEntityMessages.mobileNumberBlank}")
    private String telefono_de_contacto;

    @Column
    @Email
    @NotBlank(message = "${notationEntityMessages.emailBlank}")
    private String correo;

    // Estos atributos no existen directamente en mi modelo relacional,
    // pero son necesarios para establecer las relaciones entre entidades.

    @OneToMany(mappedBy = "establecimiento")
    private List<Trabajador> trabajadores;

    @OneToMany(mappedBy = "establecimiento")
    private List<Producto> productos;

    public Establecimiento(int id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}
