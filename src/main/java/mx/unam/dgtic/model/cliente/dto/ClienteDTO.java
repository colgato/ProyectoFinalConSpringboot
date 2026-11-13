package mx.unam.dgtic.model.cliente.dto;

import jakarta.persistence.Column;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Builder
public class ClienteDTO {
    private String nombre;
    private String apellidos;
    private String correo;
    @Column(name = "telefono_de_contacto")
    private String telefono_de_contacto;
}
