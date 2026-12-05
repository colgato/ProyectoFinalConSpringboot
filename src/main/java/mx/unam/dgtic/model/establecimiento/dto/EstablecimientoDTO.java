package mx.unam.dgtic.model.establecimiento.dto;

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
public class EstablecimientoDTO {

    private Integer id;
    @Size(max = 100, message = "{notationEntityMessages.businessNameOverflow}")
    @NotBlank(message = "{notationEntityMessages.businessNameBlank}")
    private String nombre;


    @Size(min = 8, max = 14, message = "{notationEntityMessages.mobileNumberOverflowAndMin}")
    @NotBlank(message = "{notationEntityMessages.mobileNumberBlank}")
    @Pattern(regexp = "^[0-9+#]*$",
            message = "{notationEntityMessages.mobileNumberInvalid}")
    private String telefono;

    @Email(message = "{notationEntityMessages.emailInvalid}")
    private String correo;
}
