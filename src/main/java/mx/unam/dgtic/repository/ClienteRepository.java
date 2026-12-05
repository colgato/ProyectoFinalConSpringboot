package mx.unam.dgtic.repository;

import mx.unam.dgtic.model.cliente.dto.ClienteBusquedaDTO;
import mx.unam.dgtic.model.cliente.entity.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository("clienteRepository")
public interface ClienteRepository extends JpaRepository <Cliente, Integer>{
    Optional<Cliente> findFirstByCorreo(String correo);

    //todos los clientes
    Page<Cliente> findAll(Pageable pageable);

    //clientes ordenados por nombre asc
    Page<Cliente> findAllByOrderByNombreAsc(Pageable pageable);

    //Buscar clientes ordenados por apellidos
    Page<Cliente> findAllByOrderByApellidosAsc(Pageable pageable);

    //si existe el correo
    Boolean existsByCorreo(String correo);

    @Query("SELECT new mx.unam.dgtic.model.cliente.dto.ClienteBusquedaDTO(c.correo) " +
            "FROM Cliente c WHERE c.correo LIKE CONCAT('%', ?1, '%')")
    List<ClienteBusquedaDTO> findClienteView(String dato);

}
