package mx.unam.dgtic.repository;

import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository("establecimientoRepository")
public interface EstablecimientoRepository extends JpaRepository<Establecimiento, Integer> {

    Optional<Establecimiento> findFirstByCorreo(String correo);
}
