package mx.unam.dgtic.service.Impl;

import mx.unam.dgtic.model.cliente.dto.ClienteDTO;
import mx.unam.dgtic.model.cliente.entity.Cliente;
import mx.unam.dgtic.repository.ClienteRepository;
import mx.unam.dgtic.service.IClienteService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClienteServiceImpl implements IClienteService {


    //hago inyeccion
    private final ClienteRepository clienteRepository;
    public ClienteServiceImpl(
            ClienteRepository clienteRepository) {

        this.clienteRepository = clienteRepository;
    }

    @Override
    public void showClienteNameLastnameById(Integer id) {

        clienteRepository.findById(id).ifPresentOrElse(
                c->{
                    System.out.println("Nombre(s): "+c.getNombre());
                    System.out.println("Apellido(s): "+c.getApellidos());
                },
                ()-> System.out.println("No se encontro cliente con el id: "+id)
        );
    }

    @Override
    public Optional<Cliente> findClienteByCorreo(String correo) {
        return clienteRepository.findFirstByCorreo(correo);
    }

    @Override
    public Long countClientes() {
        return clienteRepository.findAll().stream().count();
    }

    @Override
    public void guardar(ClienteDTO clienteDto){
        clienteRepository.save(convertirDTOtoEntity(clienteDto));
    }

    private Cliente convertirDTOtoEntity(ClienteDTO clienteDto){
        Cliente cliente= Cliente.builder()
                .nombre(clienteDto.getNombre())
                .apellidos(clienteDto.getApellidos())
                .correo(clienteDto.getCorreo())
                .telefono_de_contacto(clienteDto.getTelefono_de_contacto())
                .build();
        return cliente;
    }
}
