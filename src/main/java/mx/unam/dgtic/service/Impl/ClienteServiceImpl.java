package mx.unam.dgtic.service.Impl;

import mx.unam.dgtic.exception.ResourceNotFoundException;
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
    public Cliente guardar(ClienteDTO clienteDto){
        /*if(clienteDto.getId()!=null){ //si ya existe el cliente actualiza
            Cliente cliente=Cliente.builder()
                    .id(clienteDto.getId())
                    .nombre(clienteDto.getNombre())
                    .apellidos(clienteDto.getApellidos())
                    .telefono(clienteDto.getTelefono())
                    .correo(clienteDto.getCorreo())
                    .build();
            clienteRepository.save(cliente);*/

            return clienteRepository.save(convertirDTOtoEntity(clienteDto));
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

    @Override
    public Cliente actualizar(Integer id, Cliente cliente) {
        Optional<Cliente> clientebdd= clienteRepository.findById(id);
        if (clientebdd.isEmpty()){
            throw new ResourceNotFoundException("No se encontró el cliente");
        }else{
            if(cliente.getNombre()!=null) clientebdd.get().setNombre(cliente.getNombre());
            if(cliente.getApellidos() != null) clientebdd.get().setApellidos(cliente.getApellidos());
            if(cliente.getCorreo() != null) clientebdd.get().setCorreo(cliente.getCorreo());
            if(cliente.getTelefono() != null) clientebdd.get().setTelefono(cliente.getTelefono());
            return clienteRepository.save(clientebdd.get());
        }
    }

    @Override
    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    @Override
    public Optional<Cliente> findById(Integer id) {
        return clienteRepository.findById(id);
    }

    @Override
    public Cliente dtoEntity(ClienteDTO clienteDTO) {
        return convertirDTOtoEntity(clienteDTO);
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
