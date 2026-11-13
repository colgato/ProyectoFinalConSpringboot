package mx.unam.dgtic.mod5MockitoAndJunit;


import mx.unam.dgtic.config.ConfiguracionGeneral;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;
import mx.unam.dgtic.service.Impl.EstablecimientoServiceImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

//Esta se hará con Junit
//nota este no tiene given por que accede a la bdd real
@SpringBootTest(classes = {ConfiguracionGeneral.class}) //accede a mi bdd
public class EstablecimientoServiceImplTest {

    @Autowired
    private EstablecimientoServiceImpl establecimientoService;

    @BeforeAll
    static void myName(){
        System.out.println("Hecho por: Luis Angel Romo Aldaco");
    }

    @Test
    @DisplayName("Debe encontrar establecimiento por correo")
    void encuentraPorCorreo(){
        //When obtiene de la bdd un resultado real
        Optional<Establecimiento> resultado =
                establecimientoService.findEstablecimientoByCorreo("algara@batos.com");

        //Then
        assertTrue(resultado.isPresent()); //si encontro el resultado
        assertEquals("Algarabatos", resultado.get().getNombre()); //revisa que el nombre sea igual
        assertEquals("+4589513247963", resultado.get().getTelefono_de_contacto());


        System.out.println("Sí encuentra por correo al establecimiento");

    }

    @Test
    @DisplayName("Debe mostar y listar todos los nombres de establecimientos")
    void muestraNombreEstablecimientos(){
        //When cuando recibas la lista
        List<Establecimiento> establecimientos = establecimientoService.showEstablecimientosNames();

        //Then verifica que la lista sea correcta
        assertEquals(3, establecimientos.size());//que sean 3 elementos
        assertAll("Nombre de los establecimientos" ,
                () -> assertEquals("Algarabatos", establecimientos.get(0).getNombre()),
                () -> assertEquals("La Casa del Sabor", establecimientos.get(1).getNombre()),
                () -> assertEquals("El Rincón Gourmet", establecimientos.get(2).getNombre())
        );

        System.out.println("Lista correcta y completa");
    }

    @Test
    @DisplayName("Debe contar la cantidad de establecimientos")
    void cuentaEstablecimientos(){
        //When cuando cuentes los establecimientos
        Long resultado = establecimientoService.countEstablecimientos();


        //Then
        assertEquals(3, resultado); //revisa que el resultado sea 3 realmente

        System.out.println("Sí cuenta el resultado correctamente");
    }
}
