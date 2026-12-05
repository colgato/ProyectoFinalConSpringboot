package mx.unam.dgtic.repository;

import mx.unam.dgtic.model.trabajador.entity.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository("TrabajadorRepository")
public interface TrabajadorRepository extends JpaRepository<Trabajador, Integer> {

    Boolean existsByTelefono(String telefono);
}
