package mx.unam.dgtic.service.Impl;

import mx.unam.dgtic.exception.ResourceNotFoundException;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;
import mx.unam.dgtic.model.producto.entity.Producto;
import mx.unam.dgtic.repository.EstablecimientoRepository;
import mx.unam.dgtic.repository.ProductoRespository;
import mx.unam.dgtic.service.IProductoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements IProductoService {

    private final ProductoRespository productoRepository;
    private final EstablecimientoRepository establecimientoRepository;

    public ProductoServiceImpl(ProductoRespository productoRepository,
                               EstablecimientoRepository establecimientoRepository) {
        this.productoRepository = productoRepository;
        this.establecimientoRepository = establecimientoRepository;
    }

    @Override
    public Producto guardar(Integer idEmpresa, Producto producto) {
        Establecimiento establecimiento = establecimientoRepository.findById(idEmpresa)
                .orElseThrow(() -> new ResourceNotFoundException("No encontramos la empresa, info. de producto no guardada"));


        Producto guardar = Producto.builder()
                .nombre(producto.getNombre())
                .descripcion(producto.getDescripcion())
                .precio(producto.getPrecio())
                .disponibilidad(producto.isDisponibilidad()) //is por que es un boolean
                .establecimiento(establecimiento)
                .build();


        return productoRepository.save(guardar);
    }

    @Override
    public Producto actualizar(Integer id, Producto producto) {
        Optional<Producto> productoDB = findById(id);
        if (productoDB.isEmpty()) {
            throw new ResourceNotFoundException("No se encontro producto asociado a este id");
        }

        if (producto.getNombre() != null) {productoDB.get().setNombre(producto.getNombre());}
        if (producto.getDescripcion() != null) {productoDB.get().setDescripcion(producto.getDescripcion());}
        if (producto.getPrecio() != null) {productoDB.get().setPrecio(producto.getPrecio());}
        productoDB.get().setDisponibilidad(producto.isDisponibilidad());


        return productoRepository.save(productoDB.get());
    }

    @Override
    public void eliminarPorId(Integer id) {
        Producto producto = findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        productoRepository.delete(producto);
    }

    @Override
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    @Override
    public Optional<Producto> findById(Integer id) {
        Optional<Producto> producto = productoRepository.findById(id);
        if (producto.isEmpty()) {
            throw new ResourceNotFoundException("Producto no encontrado");
        }
        return producto;
    }
}
