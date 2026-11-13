package mx.unam.dgtic.model.establecimiento.dto;

import jakarta.persistence.Column;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Builder
public class EstablecimientoDTO {
    private String nombre;
    @Column(name = "telefono_de_contacto")
    private String telefono_de_contacto;
    private String correo;
}
