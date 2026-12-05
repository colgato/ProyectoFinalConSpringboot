package mx.unam.dgtic.model.establecimiento.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import mx.unam.dgtic.model.producto.entity.Producto;
import mx.unam.dgtic.model.trabajador.entity.Trabajador;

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
    @Size(max = 100, message = "{notationEntityMessages.businessNameOverflow}")
    @NotBlank(message = "{notationEntityMessages.businessNameBlank}")
    private String nombre;

    @Column(name = "telefono_de_contacto")
    @Size(min = 8, max = 14, message = "{notationEntityMessages.mobileNumberOverflowAndMin}")
    @NotBlank(message = "{notationEntityMessages.mobileNumberBlank}")
    @Pattern(regexp = "^[0-9+#]*$",
            message = "{notationEntityMessages.mobileNumberInvalid}")
    private String telefono;

    @Column
    @Email(message = "{notationEntityMessages.emailInvalid}")
    private String correo;

    // Estos atributos no existen directamente en mi modelo relacional,
    // pero son necesarios para establecer las relaciones entre entidades.

    @OneToMany(mappedBy = "establecimiento")
    @JsonManagedReference("establecimiento-trabajadores")
    private List<Trabajador> trabajadores;

    @OneToMany(mappedBy = "establecimiento")
    @JsonManagedReference("establecimiento-productos")
    private List<Producto> productos;

    public Establecimiento(int id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}
