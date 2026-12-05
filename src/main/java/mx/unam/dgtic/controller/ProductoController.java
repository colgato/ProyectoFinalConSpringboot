package mx.unam.dgtic.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import mx.unam.dgtic.exception.ResourceNotFoundException;
import mx.unam.dgtic.model.producto.entity.Producto;
import mx.unam.dgtic.service.IProductoService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final IProductoService productoService;

    public ProductoController(IProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/")
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(productoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@Positive @PathVariable Integer id) {
        Optional<Producto> producto = productoService.findById(id);
        if (producto.isEmpty()) {
            throw new ResourceNotFoundException("No se encontró el producto");
        }
        return ResponseEntity.ok(producto.get());
    }

    @PostMapping(value = {"/{idEstablecimiento}", "/establecimientos/{idEstablecimiento}"}, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Producto> crearProducto(@Valid @RequestBody Producto producto,
                                                   @Positive @PathVariable Integer idEstablecimiento) {
        Producto guardado = productoService.guardar(idEstablecimiento, producto);
        return ResponseEntity.ok(guardado);
    }

    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Producto> actualizarProducto(@Valid @RequestBody Producto producto,
                                                       @Positive @PathVariable Integer id) {
        Producto actualizado = productoService.actualizar(id, producto);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Producto> eliminarProducto(@Positive @PathVariable Integer id) {
        Optional<Producto> producto = productoService.findById(id);
        if (producto.isEmpty()) {
            throw new ResourceNotFoundException("No se encontró el producto");
        }

        Producto eliminado = new Producto();
        eliminado.setId(producto.get().getId());
        eliminado.setNombre(producto.get().getNombre());
        eliminado.setDescripcion(producto.get().getDescripcion());
        eliminado.setPrecio(producto.get().getPrecio());
        eliminado.setDisponibilidad(producto.get().isDisponibilidad());

        productoService.eliminarPorId(id);
        return ResponseEntity.ok(eliminado);
    }
}
