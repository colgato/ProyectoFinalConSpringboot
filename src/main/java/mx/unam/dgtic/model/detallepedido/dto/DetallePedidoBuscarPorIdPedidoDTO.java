package mx.unam.dgtic.model.detallepedido.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Builder
public class DetallePedidoBuscarPorIdPedidoDTO {

    @NotNull(message = "{notationDtoMessages.idPedidoNotNull}")
    @Min(value = 1, message = "{notationDtoMessages.idPedidoInvalid}")
    private Integer idPedido;
}
