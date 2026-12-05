package mx.unam.dgtic.repository;


import mx.unam.dgtic.model.detallepedido.entity.DetallePedido;
import mx.unam.dgtic.model.pedido.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

//<Entity, ID>
@Repository("detallePedidoRepository")
public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Integer> {

    //Sirve para acceder a las entidades conectadas desde pedido, desde ahí podemos
    //acceder a nombres de usuario, trabajadores, establecimiento, etc.
    Optional<DetallePedido> findFirstByPedidoId(Integer idPedido);
    long countByPedidoId (Integer idPedido);
    //Encuentra la cuenta completa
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

    //para solo mostrar el nombre del producto
    @Query("""
        SELECT d FROM DetallePedido d
        JOIN FETCH d.producto
        WHERE d.pedido.id = :idPedido
        ORDER BY d.id
        """)
    List<DetallePedido> findByPedidoIdConProducto(@Param("idPedido") int idPedido);

    //para hacer la suma total de la cuenta
    @Query("""
        SELECT SUM(d.cantidad * d.precio)
        FROM DetallePedido d
        WHERE d.pedido.id = :idPedido
        """)
    BigDecimal sumarTotalPorPedido(@Param("idPedido") int idPedido);
}
