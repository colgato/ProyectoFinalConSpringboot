package mx.unam.dgtic.model.pago.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PagoBusquedaFechaDTO {
    @NotNull(message = "{notationEntityMessages.paymentNotNull}")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaInicio;

    @NotNull(message = "{notationEntityMessages.paymentNotNull}")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaFin;
}
