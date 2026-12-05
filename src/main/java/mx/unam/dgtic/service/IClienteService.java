package mx.unam.dgtic.service;

import mx.unam.dgtic.model.cliente.dto.ClienteBusquedaDTO;
import mx.unam.dgtic.model.cliente.dto.ClienteDTO;
import mx.unam.dgtic.model.cliente.entity.Cliente;

import java.util.List;
import java.util.Optional;


public interface IClienteService {
    void showClienteNameLastnameById (Integer id);
    Optional<Cliente> findClienteByCorreo(String correo);
    Long countClientes();
    Cliente guardar(ClienteDTO clienteDTO);
    Boolean verificarExistePorCorreo(String correo);
    List<ClienteBusquedaDTO> findClienteView(String dato);
    void eliminarPorId(Integer id);
    List<Cliente> findAll();
    Optional<Cliente> findById(Integer id);
    Cliente actualizar(Integer id, Cliente cliente);
    Cliente dtoEntity(ClienteDTO clienteDTO);
}
