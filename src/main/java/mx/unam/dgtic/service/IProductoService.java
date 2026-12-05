package mx.unam.dgtic.service;

import mx.unam.dgtic.model.producto.entity.Producto;
import mx.unam.dgtic.model.trabajador.entity.Trabajador;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface IProductoService {
    //crud
    Producto guardar(Integer idEmpresa, Producto producto);
    Producto actualizar(Integer id, Producto producto);
    void eliminarPorId(Integer id);

    List<Producto> findAll();
    Optional<Producto> findById(Integer id);
}
