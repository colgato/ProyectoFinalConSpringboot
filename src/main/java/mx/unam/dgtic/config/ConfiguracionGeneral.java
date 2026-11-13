package mx.unam.dgtic.config;


//esta clase actuara como mi bdd

import mx.unam.dgtic.model.cliente.entity.Cliente;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;
import mx.unam.dgtic.model.entity.Pedido;
import mx.unam.dgtic.model.entity.Trabajador;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Configuration
@ComponentScan(basePackages = "mx.unam.dgtic")
public class ConfiguracionGeneral {


    // Bean Cliente
    @Bean(name = "listaClientes")
    @Scope
    public List<Cliente> beanCliente(){
        List<Cliente> clientes = new ArrayList<>();
        Cliente cliente = new Cliente();
        cliente.setId(1);
        cliente.setNombre("Pancho");
        cliente.setApellidos("Pistolas");
        cliente.setCorreo("pp@revo.com");
        cliente.setTelefono_de_contacto("+521236546528");
        clientes.add(cliente);

        Cliente cliente2 = new Cliente();
        cliente2.setId(2);
        cliente2.setNombre("Juan");
        cliente2.setApellidos("Pérez García");
        cliente2.setCorreo("juan.perez@gmail.com");
        cliente2.setTelefono_de_contacto("+525512345678");
        clientes.add(cliente2);

        Cliente cliente3 = new Cliente();
        cliente3.setId(3);
        cliente3.setNombre("María");
        cliente3.setApellidos("López Hernández");
        cliente3.setCorreo("maria.lopez@gmail.com");
        cliente3.setTelefono_de_contacto("+525598765432");
        clientes.add(cliente3);

        return clientes;
    }

    // Bean Establecimiento
    @Bean(name = "listaEstablecimientos")
    @Scope
    public List<Establecimiento> beanEstablecimiento() {
        List<Establecimiento> establecimientos = new ArrayList<>();

        Establecimiento establecimiento1 = new Establecimiento();
        establecimiento1.setId(1);
        establecimiento1.setNombre("Algarabatos");
        establecimiento1.setTelefono_de_contacto("+4589513247963");
        establecimiento1.setCorreo("algara@batos.com");
        establecimientos.add(establecimiento1);

        Establecimiento establecimiento2 = new Establecimiento();
        establecimiento2.setId(2);
        establecimiento2.setNombre("La Casa del Sabor");
        establecimiento2.setTelefono_de_contacto("+525512345678");
        establecimiento2.setCorreo("contacto@casadelsabor.com");
        establecimientos.add(establecimiento2);

        Establecimiento establecimiento3 = new Establecimiento();
        establecimiento3.setId(3);
        establecimiento3.setNombre("El Rincón Gourmet");
        establecimiento3.setTelefono_de_contacto("+525598765432");
        establecimiento3.setCorreo("info@rincongourmet.com");
        establecimientos.add(establecimiento3);

        return establecimientos;
    }

    // Bean Pedido
    @Bean(name = "pedido")
    @Scope("prototype")
    public Pedido beanPedido() {
        Pedido pedido = new Pedido();
        pedido.setId(1);
        pedido.setFecha(Date.from(LocalDateTime.now()
                .atZone(ZoneId.systemDefault())
                .toInstant()));
        pedido.setEstado(Pedido.EstadoPedido.EN_PROCESO);
        return pedido;
    }

    // Bean Trabajador
    @Bean(name = "trabajador")
    @Scope("prototype")
    public Trabajador beanTrabajador() {
        Trabajador trabajador = new Trabajador();
        trabajador.setId(1);
        trabajador.setNombre("Lucia");
        trabajador.setApellidos("Lucerna");
        trabajador.setCorreo("lulu@consti.com");
        trabajador.setTelefono_de_contacto("+529856237418");
        return trabajador;
    }
}

