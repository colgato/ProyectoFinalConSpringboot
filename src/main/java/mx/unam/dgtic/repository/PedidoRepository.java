package mx.unam.dgtic.repository;


import mx.unam.dgtic.model.pedido.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//<Entity, ID>
@Repository("pedidoRepository")
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
    //Encuentra el pedido por id
    Optional<Pedido> findFirstById(Integer id);

    //encuentra al trabajador
    Optional<Pedido> findFirstByTrabajadorId(Integer id);

    //encuentra al cliente
    Optional<Pedido> findFirstByClienteId(Integer id);

    //encuentra el pedido por estado
    @Query("SELECT p FROM Pedido p " +
            "JOIN FETCH p.cliente JOIN FETCH p.trabajador " + //evita n+1
            "WHERE p.estado = :estado " +
            "ORDER BY p.fecha DESC")
    List<Pedido> findByEstado(@Param("estado") Pedido.EstadoPedido estado);
}
