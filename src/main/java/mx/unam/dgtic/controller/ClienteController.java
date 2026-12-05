package mx.unam.dgtic.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import mx.unam.dgtic.exception.ResourceAlreadyExist;
import mx.unam.dgtic.exception.ResourceNotFoundException;
import mx.unam.dgtic.model.cliente.dto.ClienteBusquedaDTO;
import mx.unam.dgtic.model.cliente.dto.ClienteDTO;
import mx.unam.dgtic.model.cliente.entity.Cliente;
import mx.unam.dgtic.service.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/clientes")
public class ClienteController {

    @Autowired
    private IClienteService clienteService;


    //Lectura completa de registros
    @GetMapping("/")
    public ResponseEntity<List<Cliente>> listar(){
        return ResponseEntity.ok(clienteService.findAll());
    }

    //obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@Positive @PathVariable Integer id){
        Optional<Cliente> cliente= clienteService.findById(id);
        if (cliente.isEmpty()){
            throw new ResourceNotFoundException("No se encontró el cliente");
        }else{

            return ResponseEntity.ok(cliente.get());
        }
    }

    //clase que trae cada correo registrado
    @GetMapping("/buscar-correo")
    public ResponseEntity<List<ClienteBusquedaDTO>> buscarPorCorreo(@RequestParam String correo) {
        return ResponseEntity.ok(clienteService.findClienteView(correo));
    }

    @PostMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Cliente> crearCliente(@Valid @RequestBody ClienteDTO clienteDTO){
        if(clienteService.verificarExistePorCorreo(clienteDTO.getCorreo())){
            throw new ResourceAlreadyExist("Este correo ya está vinculado a un cliente, prueba con otro");
        }
        Cliente guardar =clienteService.guardar(clienteDTO);
        return ResponseEntity.ok(guardar);
    }

    //actualiza los clientes por id
    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Cliente> actualizarCliente(@Valid @RequestBody ClienteDTO clienteDTO,
                                                     @Positive @PathVariable Integer id){

       Cliente cliente=clienteService.actualizar(id, clienteService.dtoEntity(clienteDTO));
       return ResponseEntity.ok(cliente);
    }

    //Eliminamos cliente por ID
    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Cliente> eliminarCliente(@Positive @PathVariable Integer id){
        Optional<Cliente> cliente= clienteService.findById(id);
        if (cliente.isEmpty()){
            throw new ResourceNotFoundException("No se encotró al cliente");
        }else{
            Cliente cliente1= Cliente.builder() //para mostrar en el json
                    .nombre(cliente.get().getNombre())
                    .apellidos(cliente.get().getApellidos())
                    .id(cliente.get().getId()).build();
            clienteService.eliminarPorId(id);
            return ResponseEntity.ok(cliente1);
        }
    }

}
