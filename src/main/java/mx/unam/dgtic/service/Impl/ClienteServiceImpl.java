package mx.unam.dgtic.service.Impl;

import mx.unam.dgtic.model.cliente.dto.ClienteBusquedaDTO;
import mx.unam.dgtic.model.cliente.dto.ClienteDTO;
import mx.unam.dgtic.model.cliente.entity.Cliente;
import mx.unam.dgtic.repository.ClienteRepository;
import mx.unam.dgtic.service.IClienteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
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
        if(clienteDto.getId()!=null){ //si ya existe el cliente actualiza
            Cliente cliente=Cliente.builder()
                    .id(clienteDto.getId())
                    .nombre(clienteDto.getNombre())
                    .apellidos(clienteDto.getApellidos())
                    .telefono(clienteDto.getTelefono())
                    .correo(clienteDto.getCorreo())
                    .build();
            clienteRepository.save(cliente);

        }else { //si no existe el cliente crea y asigna id
            clienteRepository.save(convertirDTOtoEntity(clienteDto));
        }
    }


    @Override
    public Boolean verificarExistePorCorreo(String correo) {
        return clienteRepository.existsByCorreo(correo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteBusquedaDTO> findClienteView(String dato) {
        return clienteRepository.findClienteView(dato);
    }

    @Override
    public void eliminarPorId(Integer id) {
        if (id==null || !clienteRepository.existsById(id)){
            throw new RuntimeException("Cliente no encontrado por id:"+id);
        }
        clienteRepository.deleteById(id);
    }


    private Cliente convertirDTOtoEntity(ClienteDTO clienteDto){
        Cliente cliente= Cliente.builder()
                .nombre(clienteDto.getNombre())
                .apellidos(clienteDto.getApellidos())
                .correo(clienteDto.getCorreo())
                .telefono(clienteDto.getTelefono())
                .build();
        return cliente;
    }

    private ClienteDTO convertirEntitytoDTO(Cliente cliente){
        ClienteDTO clienteDTO= ClienteDTO.builder()
                .nombre(cliente.getNombre())
                .apellidos(cliente.getApellidos())
                .correo(cliente.getCorreo())
                .telefono(cliente.getTelefono())
                .build();
        return clienteDTO;
    }
}
