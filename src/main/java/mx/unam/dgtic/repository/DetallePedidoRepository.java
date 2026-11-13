package mx.unam.dgtic.repository;


import mx.unam.dgtic.model.entity.DetallePedido;
import mx.unam.dgtic.model.entity.Pedido;
import org.springframework.data.repository.CrudRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

//<Entity, ID>
public interface DetallePedidoRepository extends CrudRepository<DetallePedido, Integer> {

    //Sirve para acceder a las entidades conectadas desde pedido, desde ahí podemos
    //acceder a nombres de usuario, trabajadores, establecimiento, etc.
    Optional<DetallePedido> findFirstByPedidoId(Integer idPedido);
    long countByPedidoId (Integer idPedido);
    //Cuenta el total de cada cuenta
    List<DetallePedido> findByPedidoId(Integer idPedido);

    //Cuenta cuantos clientes compraron productos del mismo tipo
    long countByProductoId(Integer idProducto);


    //Busca detalles de pedidos cuyo estado sea el indicado
    List<DetallePedido> findByPedidoEstado(Pedido.EstadoPedido estado);

    //buscar por precios
    List<DetallePedido> findByPrecioGreaterThan(BigDecimal precio);
    List<DetallePedido> findByPrecioLessThan(BigDecimal precio);
    List<DetallePedido> findByProductoIdOrderByPrecioAsc(Integer idProducto);
    List<DetallePedido> findByProductoIdOrderByPrecioDesc(Integer idProducto);
    List<DetallePedido> findByPrecioBetween(BigDecimal minimo, BigDecimal maximo);
    List<DetallePedido> findByPrecioBetweenOrderByPrecioAsc(BigDecimal minimo, BigDecimal maximo);
    List<DetallePedido> findByPrecioBetweenOrderByPrecioDesc(BigDecimal minimo, BigDecimal maximo);

    //consultas de Like
    List<DetallePedido> findByProductoNombreLike(String patron);

    //And y OR
    List<DetallePedido> findByPrecioLessThanAndCantidadGreaterThanOrProductoId(BigDecimal precio, int cantidad, Integer idProducto);
}
