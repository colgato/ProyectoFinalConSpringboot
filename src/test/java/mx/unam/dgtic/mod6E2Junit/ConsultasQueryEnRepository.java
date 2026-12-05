package mx.unam.dgtic.mod6E2Junit;


import jakarta.transaction.Transactional;
import mx.unam.dgtic.model.producto.entity.Producto;
import mx.unam.dgtic.repository.ProductoRespository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
@Transactional
public class ConsultasQueryEnRepository {

    private final static String NOMBRE="Luis Angel Romo Aldaco";

    @Autowired
    ProductoRespository productoRespository;

    @Test
    void consultasJPQL(){
        System.out.println(NOMBRE);

        List<Producto> producto= productoRespository.buscarPorNombre("Hamburguesa");
        System.out.println("Mostrar Hamburguesas");
        producto.forEach(p->{
            System.out.println(p.getNombre());
        });

        System.out.println("Mostrar productos disponibles");
        producto= productoRespository.buscarDisponibles();
        producto.forEach(p->{
            System.out.println(p.getNombre()+" "+ (p.isDisponibilidad()? "Disponible": "No Disponible"));
        });
        System.out.println(NOMBRE);
        System.out.println("Mostrar rango de precio 100-200");
        producto=productoRespository.buscarPorRangoPrecio(
                BigDecimal.valueOf(100.00),
                BigDecimal.valueOf(200.00));
        producto.forEach(p->{
            System.out.println(p.getNombre()+" precio: "+p.getPrecio());
        });


        System.out.println("Mostrar productos por establecimiento id:2");
        producto= productoRespository.buscarProductosPorIdEstablecimiento(2);
        producto.forEach(p->{
            System.out.println("Establecimiento: " + p.getEstablecimiento().getNombre()
                    + " producto: " + p.getNombre());
        });

        System.out.println("Disponibles ordenados por precio ASC");
        producto = productoRespository.buscarDisponiblesOrdenadosPorPrecioAsc();
        producto.forEach(p->{
            System.out.println("Producto: "+p.getNombre()+
                    " "+(p.isDisponibilidad()? "Disponible": "No Disponible")+" precio: $"+p.getPrecio());
        });

        System.out.println("Productos que tengan la letra \"Z\"");
        producto = productoRespository.buscarPorLetraEnNombre("Z");
        producto.forEach(p->{
            System.out.println("Producto: "+p.getNombre());
        });
    }

    @Test
    void consultasNativas(){
        System.out.println(NOMBRE);
        List<Producto> productos = productoRespository.buscarDisponiblesNativo();
        System.out.println("Buscar productos disponibles nativos");
        productos.forEach(p->{
            System.out.println(p.getNombre()+" "+ (p.isDisponibilidad()? "Disponible": "No Disponible"));
        });
        productos = productoRespository.buscarPorPrecioMaximoNativo(BigDecimal.valueOf(212.00));
        System.out.println("Productos con precio menor o igual a 212.00");
        productos.forEach(p->{
            System.out.println(p.getNombre()+" precio: "+p.getPrecio());
        });

        productos = productoRespository.buscarPorEstablecimientoIdNativo(1);
        System.out.println("Mostrar productos con establecimiento id 1");
        productos.forEach(p->{
            System.out.println("Establecimiento: " + p.getEstablecimiento().getNombre()
                    + " producto: " + p.getNombre());
        });

    }

}
