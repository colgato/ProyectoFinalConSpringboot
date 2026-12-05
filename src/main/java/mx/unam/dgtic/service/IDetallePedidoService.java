package mx.unam.dgtic.service;

import mx.unam.dgtic.model.detallepedido.entity.DetallePedido;

import java.math.BigDecimal;
import java.util.List;

public interface IDetallePedidoService {
    List<DetallePedido> buscarPorIdPedido(int idPedido);
    BigDecimal calcularTotalPedido(int idPedido);
}
