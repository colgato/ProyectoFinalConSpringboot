package mx.unam.dgtic.repository;


import mx.unam.dgtic.model.entity.Pedido;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

//<Entity, ID>
public interface PedidoRepository extends CrudRepository<Pedido, Integer> {
    //Encuentra el pedido por id
    Optional<Pedido> findFirstById(Integer id);

    //encuentra al trabajador
    Optional<Pedido> findFirstByTrabajadorId(Integer id);

    //encuentra al cliente
    Optional<Pedido> findFirstByClienteId(Integer id);
}
