package mx.unam.dgtic.model.cliente.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Builder
public class ClienteDTO {

    private Integer id;
    @Size(max = 100, message = "{notationEntityMessages.nameOverflow}")
    @NotBlank(message = "{notationEntityMessages.nameBlank}")
    private String nombre;

    @Size(max = 100, message = "{notationEntityMessages.lastNameOverflow}")
    @NotBlank(message = "{notationEntityMessages.lastNameBlank}")
    private String apellidos;

    @Email(message = "{notationEntityMessages.emailInvalid}")
    @NotBlank(message = "{notationEntityMessages.emailBlank}")
    private String correo;

    @Size(max = 14, message = "{notationEntityMessages.mobileNumberOverflow}")
    @Pattern(regexp = "^[0-9+#]*$",
            message = "{notationEntityMessages.mobileNumberInvalid}")
    private String telefono;
}
