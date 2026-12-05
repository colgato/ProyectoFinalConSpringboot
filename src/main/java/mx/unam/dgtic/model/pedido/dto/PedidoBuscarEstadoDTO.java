package mx.unam.dgtic.model.pedido.dto;

import jakarta.persistence.Convert;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import mx.unam.dgtic.converter.EstadoPedidoConverter;
import mx.unam.dgtic.model.pedido.entity.Pedido;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PedidoBuscarEstadoDTO {
    @Convert(converter = EstadoPedidoConverter.class)
    private Pedido.EstadoPedido estado = Pedido.EstadoPedido.EN_PROCESO; //no me acuerdo que iba a comentar aquí XD
}
