package mx.unam.dgtic.repository;

import mx.unam.dgtic.model.cliente.entity.Cliente;
import mx.unam.dgtic.model.establecimiento.dto.EstablecimientoBusquedaDTO;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("establecimientoRepository")
public interface EstablecimientoRepository extends JpaRepository<Establecimiento, Integer> {

    Optional<Establecimiento> findFirstByCorreo(String correo);
    Optional<Establecimiento> findFirstByTelefono(String correo);
    Boolean existsByTelefono(String telefono);

    @Query("SELECT new mx.unam.dgtic.model.establecimiento.dto.EstablecimientoBusquedaDTO(e.telefono) " +
            "FROM Establecimiento e WHERE e.telefono LIKE CONCAT('%', ?1, '%')")
    List<EstablecimientoBusquedaDTO> findEstablecimientoView(String dato);

    Page<Establecimiento> findAll(Pageable pageable);
    Optional<Establecimiento> findById(Integer id);
}
