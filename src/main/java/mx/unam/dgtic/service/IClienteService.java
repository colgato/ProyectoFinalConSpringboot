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
    void guardar(ClienteDTO clienteDTO);
    Boolean verificarExistePorCorreo(String correo);
    List<ClienteBusquedaDTO> findClienteView(String dato);
    void eliminarPorId(Integer id);

}
