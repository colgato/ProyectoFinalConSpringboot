package mx.unam.dgtic.service;

import mx.unam.dgtic.model.pedido.entity.Pedido;

import java.util.List;

public interface IPedidoService {
    List<Pedido> buscarPorEstado(Pedido.EstadoPedido estado);
}
