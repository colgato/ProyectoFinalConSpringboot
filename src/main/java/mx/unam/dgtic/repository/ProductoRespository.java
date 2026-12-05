package mx.unam.dgtic.repository;

import mx.unam.dgtic.model.producto.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository("productoRepository")
public interface ProductoRespository extends JpaRepository<Producto, Integer> {


    // Consultas JPQL
    @Query("SELECT p FROM Producto p WHERE p.nombre LIKE %:nombre%")
    List<Producto> buscarPorNombre(@Param("nombre") String nombre);
    @Query("SELECT p FROM Producto p WHERE p.disponibilidad = true")
    List<Producto> buscarDisponibles();
    @Query("SELECT p FROM Producto p WHERE p.precio BETWEEN :min AND :max")
    List<Producto> buscarPorRangoPrecio(
            @Param("min") BigDecimal min,
            @Param("max") BigDecimal max);
    @Query("SELECT p FROM Producto p WHERE p.establecimiento.id = :idEstablecimiento")
    List<Producto> buscarProductosPorIdEstablecimiento(
            @Param("idEstablecimiento") int idEstablecimiento
    );
    @Query("SELECT p FROM Producto p WHERE p.disponibilidad = true ORDER BY p.precio ASC")
    List<Producto> buscarDisponiblesOrdenadosPorPrecioAsc();

    //Para buscar por letra
    @Query("""
        SELECT p FROM Producto p
        WHERE LOWER(p.nombre) LIKE LOWER(CONCAT('%', :texto, '%'))
    """)
    List<Producto> buscarPorLetraEnNombre(@Param("texto") String texto);


    // CONSULTAS NATIVAS SQL
    @Query(value = "SELECT * FROM producto WHERE disponibilidad = true",
            nativeQuery = true)
    List<Producto> buscarDisponiblesNativo();
    @Query(value = "SELECT * FROM producto WHERE precio <= :precio",
            nativeQuery = true)
    List<Producto> buscarPorPrecioMaximoNativo(
            @Param("precio") BigDecimal precio
    );
    @Query(value = "SELECT * FROM producto WHERE id_establecimiento = :id",
            nativeQuery = true)
    List<Producto> buscarPorEstablecimientoIdNativo(@Param("id") int id);

}
