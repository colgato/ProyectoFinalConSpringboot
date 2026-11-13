package mx.unam.dgtic.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class Trabajador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_trabajador")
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
    @Email(message = "${notationEntityMessages.emailInvalid}")
    @NotBlank(message = "${notationEntityMessages.emailBlank}")
    private String correo;

    @Column(name = "telefono_de_contacto")
    @Size(max = 14, message = "${notationEntityMessages.mobileNumberOverflow}")
    @NotBlank(message = "${notationEntityMessages.mobileNumberBlank}")
    private String telefono_de_contacto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="id_establecimiento",nullable = false)
    private Establecimiento establecimiento;



    public Trabajador(int id) {
        this.id = id;
    }
}
