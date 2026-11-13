package mx.unam.dgtic.mod5MockitoAndJunit;

import mx.unam.dgtic.model.cliente.entity.Cliente;
import mx.unam.dgtic.repository.ClienteRepository;
import mx.unam.dgtic.service.Impl.ClienteServiceImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


//Esta usara mockito
@ExtendWith(MockitoExtension.class)
public class ClienteServiceImplTest {

    @Mock
    private ClienteRepository clienteRepository;
    @InjectMocks
    private ClienteServiceImpl clienteService;
    private Cliente cliente;

    @BeforeAll
    static void myName(){
        System.out.println("Hecho por: Luis Angel Romo Aldaco");
    }

    @BeforeEach
    void setUp(){
        cliente = new Cliente(1,"Cliente","Prueba", "correo@prueba.net","+525589743254");
    }


    //test para el metodo find cliente by correo
    @Test
    @DisplayName("Debe encontrar cliente por correo")
    void clientePorCorreo(){
        //Given dado este cliente (obtenido falsamente por repository simulo el retorno de la variable cliente)
        when(clienteRepository.findFirstByCorreo("correo@prueba.net")).thenReturn(Optional.of(cliente));

        //When cuando lo generes (generalo desde el servicio)
        Optional<Cliente> resultado = clienteService.findClienteByCorreo("correo@prueba.net");

        //Then entonces demuestra que ambas se conectan y muestran el resultado esperado
        assertThat(resultado).isPresent(); //muestra que existe
        assertThat(resultado.get().getCorreo()).isEqualTo("correo@prueba.net"); //muestra que el correo es el esperado
        assertThat(resultado.get().getId()).isEqualTo(1);//muestra que el id sea 1

        verify(clienteRepository).findFirstByCorreo("correo@prueba.net"); //verifica que realmente se haya llamado el test
        //con correo@prueba.net, de lo contrario falla
        System.out.println("Se encontró cliente por correo");
    }

    @Test
    @DisplayName("Debe contar cuantos clientes hay")
    void cuentaClientes(){
        //Given dado este cliente regresa la lista completa de los clientes
        when(clienteRepository.findAll()).thenReturn(List.of(cliente, cliente, cliente));

        //When llama al metodo count clientes y guardalo en resultado
        Long resultado = clienteService.countClientes();

        //Then una vez obtenida la cantidad de clientes asegurate que sea correcta
        assertThat(resultado).isEqualTo(3L); //su valor sea igual a 3

        System.out.println("Se contó correctamente cuantos clientes hay");

    }

    @Test
    @DisplayName("Debe mostrar nombre de cliente por id")
    void muestraNombreCompletoClientePorId(){
        //Given dado un cliente,
        when(clienteRepository.findById(1)).thenReturn(Optional.of(cliente));

        //When guarda el cliente por id
        Optional<Cliente> cliente1 = clienteRepository.findById(cliente.getId());

        //Then entonces prueba que el cliente que se obtuvo es igual al que se instancio
        assertThat(cliente1).isPresent();//REVISA que exista cliente1
        assertThat(cliente1.get().getId()).isEqualTo(cliente.getId()); //deben ser el mismo cliente
        clienteService.showClienteNameLastnameById(cliente1.get().getId()); //muestralo en pantalla
        System.out.println("Se muestra nombre y apellido de cliente por Id");
    }





}
