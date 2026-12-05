package mx.unam.dgtic.service.Impl;

import mx.unam.dgtic.model.pedido.entity.Pedido;
import mx.unam.dgtic.repository.PedidoRepository;
import mx.unam.dgtic.service.IPedidoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoServiceImpl implements IPedidoService {
    private final PedidoRepository pedidoRepository;

    public PedidoServiceImpl(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public List<Pedido> buscarPorEstado(Pedido.EstadoPedido estado) {
        return pedidoRepository.findByEstado(estado);
    }
}
