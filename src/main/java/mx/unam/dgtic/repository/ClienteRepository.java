package mx.unam.dgtic.repository;

import mx.unam.dgtic.model.cliente.entity.Cliente;
import mx.unam.dgtic.model.entity.Pedido;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository("clienteRepository")
public interface ClienteRepository extends JpaRepository <Cliente, Integer>{
    Optional<Cliente> findFirstByCorreo(String correo);
    Optional<Cliente> findFirstById(Integer id);

    //todos los clientes
    Page<Cliente> findAll(Pageable pageable);

    //clientes ordenados por nombre asc
    Page<Cliente> findAllByOrderByNombreAsc(Pageable pageable);

    //Buscar clientes ordenados por apellidos
    Page<Cliente> findAllByOrderByApellidosAsc(Pageable pageable);
}
