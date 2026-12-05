package mx.unam.dgtic.service;

import mx.unam.dgtic.model.trabajador.entity.Trabajador;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface ITrabajdorService {
    //crud
    Trabajador guardar(Integer idEmpresa,Trabajador trabajador);
    Trabajador actualizar(Integer id, Trabajador trabajador);
    void eliminarPorId(Integer id);

    //reglas negocio
    List<Trabajador> findAll();
    Optional<Trabajador> findById(Integer id);
    Boolean verificarExistePorTelefono(String telefono);
}
