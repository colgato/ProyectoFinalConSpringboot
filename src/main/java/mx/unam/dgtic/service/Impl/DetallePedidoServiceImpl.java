package mx.unam.dgtic.service.Impl;

import mx.unam.dgtic.model.detallepedido.entity.DetallePedido;
import mx.unam.dgtic.repository.DetallePedidoRepository;
import mx.unam.dgtic.service.IDetallePedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DetallePedidoServiceImpl implements IDetallePedidoService {
    private final DetallePedidoRepository detallePedidoRepository;

    public DetallePedidoServiceImpl(DetallePedidoRepository detallePedidoRepository) {
        this.detallePedidoRepository = detallePedidoRepository;
    }

    @Override
    public List<DetallePedido> buscarPorIdPedido(int idPedido) {
        return detallePedidoRepository.findByPedidoIdConProducto(idPedido);
    }

    @Override
    public BigDecimal calcularTotalPedido(int idPedido) {
        BigDecimal total = detallePedidoRepository.sumarTotalPorPedido(idPedido);
        return total != null ? total : BigDecimal.ZERO;
    }
}
