package mx.unam.dgtic.mod6E1Junit;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import mx.unam.dgtic.model.detallepedido.entity.DetallePedido;
import mx.unam.dgtic.model.pedido.entity.Pedido;
import mx.unam.dgtic.repository.DetallePedidoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@SpringBootTest
@Transactional
public class DetallePedidoTest {
    private static final String ALUMNO = "Luis Angel Romo Aldaco";

    @Autowired
    private DetallePedidoRepository dpr;

    @PersistenceContext
    private EntityManager entityManager;

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 0})
    void encontrarNombreYCuenta(Integer id) {
        System.out.println(ALUMNO);

        Optional<DetallePedido> d = dpr.findFirstByPedidoId(id);
        if (d.isPresent()) {
            List<DetallePedido> dp = dpr.findByPedidoId(id);
            String nombre = d.get().getPedido().getCliente().getNombre();
            System.out.println("Cliente: " + nombre);
            System.out.println("Elementos pedidos: " + dpr.countByPedidoId(id));
            BigDecimal total = BigDecimal.ZERO;
            for (DetallePedido d1 : dp) {
                total = total.add(d1.getPrecio());
            }
            System.out.println("Total de la cuenta: " + total);
        } else {
            System.out.println("No existe pedido con ese ID: " + id);
        }

    }


    @ParameterizedTest
    @ValueSource(ints = {1, 2, 0,3,4,5})
    void cuantasVecesSeVendioUnProducto(Integer id) {
        System.out.println(ALUMNO);

        long total = dpr.countByProductoId(id);
        if (total == 0) {
            System.out.println("No se ha vendido producto con: " + id);
        } else {
            System.out.println("El producto con id: " + id + " lo compraron " + total + " cliente(s)");
        }
    }

    @ParameterizedTest
    @EnumSource(
            value = Pedido.EstadoPedido.class,
            names = {"LISTO", "ENTREGADO"}
    )
    void encontrarDetalleDeClientesPorIdPedido(Pedido.EstadoPedido estado) {
        System.out.println(ALUMNO);

        List<DetallePedido> detalles = dpr.findByPedidoEstado(estado);

        if (detalles.isEmpty()) {
            System.out.println("No hay pedidos con el estado : " + estado);
        } else {
            for (DetallePedido detalle : detalles) {
                System.out.println(
                        "Pedido: " + detalle.getPedido().getId()
                                + "\nCliente: " + detalle.getPedido().getCliente().getNombre()
                                + "\nEstado: " + detalle.getPedido().getEstado()
                );
            }
        }
    }


    @Test
    void porPrecios() {
        System.out.println(ALUMNO);
        BigDecimal precio = new BigDecimal("50.00");
        BigDecimal precioMayor = new BigDecimal("220.00");
        Integer id = 1;
        //mayores a 50
        List<DetallePedido> mayores = dpr.findByPrecioGreaterThan(precio);

        System.out.println("Precios mayores que " + precio);
        mayores.forEach(d -> System.out.println(d.getPrecio()));
        //menors a 50
        List<DetallePedido> menores = dpr.findByPrecioLessThan(precio);

        System.out.println("Precios mayores que " + precio);
        menores.forEach(d -> System.out.println(d.getPrecio()));

        //Precio ascendente
        List<DetallePedido> ascendente = dpr.findByProductoIdOrderByPrecioAsc(id);

        System.out.println("Precios ascendentes del producto " + id);
        ascendente.forEach(d -> System.out.println(d.getPrecio()));

        //Precio descendente
        List<DetallePedido> descendente = dpr.findByProductoIdOrderByPrecioDesc(id);

        System.out.println("Precios descendentes del producto " + id);
        descendente.forEach(d -> System.out.println(d.getPrecio()));

        //dentro de rango
        List<DetallePedido> rango = dpr.findByPrecioBetween(precio, precioMayor);
        System.out.println("Productos dentro del rango " + precio + " " + precioMayor);
        rango.forEach(d ->
                System.out.println("Producto: " + d.getProducto().getId()
                        + "\nPrecio: " + d.getPrecio()
                ));

        //dentro de rango y ordenar asc
        List<DetallePedido> rangoasc = dpr.findByPrecioBetweenOrderByPrecioAsc(precio, precioMayor);
        System.out.println("Productos dentro del rango " + precio + " " + precioMayor + " Ascendente");
        rangoasc.forEach(d ->
                System.out.println("Producto: " + d.getProducto().getId()
                        + "\nPrecio: " + d.getPrecio()
                ));

        //dentro de rango y ordenar desc
        List<DetallePedido> rangodesc = dpr.findByPrecioBetweenOrderByPrecioDesc(precio, precioMayor);
        System.out.println("Productos dentro del rango " + precio + " " + precioMayor + " Descendente");
        rangodesc.forEach(d ->
                System.out.println("Producto: " + d.getProducto().getId()
                        + "\nPrecio: " + d.getPrecio()
                ));

    }

    @Test
    void usandoLike() {
        System.out.println(ALUMNO);

        // Buscar productos cuyo nombre contenga "Ham"
        String ham = "%Ham%";
        List<DetallePedido> productos = dpr.findByProductoNombreLike(ham);
        System.out.println("Productos que contienen Ham:");
        productos.forEach(d ->
                System.out.println("Producto: " + d.getProducto().getNombre()
                        + "\nPrecio: " + d.getPrecio()
                )
        );

    }


    @Test
    void detallesConAndYOr() {
        System.out.println(ALUMNO);
        BigDecimal precio = new BigDecimal("50.00");
        int cantidad = 2;
        Integer idProducto = 1;

        List<DetallePedido> detalles =
                dpr.findByPrecioLessThanAndCantidadGreaterThanOrProductoId(
                        precio,
                        cantidad,
                        idProducto
                );

        System.out.println("Detalles encontrados:");

        detalles.forEach(d ->
                System.out.println("Producto: " + d.getProducto().getId()
                                + "\nPrecio: " + d.getPrecio()
                                + "\nCantidad: " + d.getCantidad()
                )
        );

    }

}