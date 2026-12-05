package mx.unam.dgtic.model.trabajador.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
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
    @Size(max = 100, message = "{notationEntityMessages.lastNameOverflow}")
    @NotBlank(message = "{notationEntityMessages.lastNameBlank}")
    private String apellidos;

    @Column
    @Email(message = "{notationEntityMessages.emailInvalid}")
    @NotBlank(message = "{notationEntityMessages.emailBlank}")
    private String correo;

    @Column(name = "telefono_de_contacto")
    @Size(max = 14, message = "{notationEntityMessages.mobileNumberOverflow}")
    @NotBlank(message = "{notationEntityMessages.mobileNumberBlank}")
    private String telefono;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="id_establecimiento",nullable = false)
    @JsonBackReference("establecimiento-trabajadores")
    private Establecimiento establecimiento;

    @JsonProperty("id_establecimiento")
    public Integer getIdEstablecimiento() {
        return establecimiento != null ? establecimiento.getId() : null;
    }


    public Trabajador(int id) {
        this.id = id;
    }
}
