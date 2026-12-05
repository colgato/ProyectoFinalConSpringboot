package mx.unam.dgtic.controller;

import jakarta.validation.Valid;
import mx.unam.dgtic.model.cliente.dto.ClienteBusquedaDTO;
import mx.unam.dgtic.model.cliente.dto.ClienteDTO;
import mx.unam.dgtic.model.cliente.entity.Cliente;
import mx.unam.dgtic.service.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping(value = "clientes")
public class ClienteController {

    @Autowired
    private IClienteService clienteService;


    //para registro
    //Desplegar el formulario /registro/registro-cliente
    @GetMapping("registro-cliente")
    public String verFormularioCliente(Model model){
        model.addAttribute("contenido","Ingresa información cliente");
        model.addAttribute("clienteDTO", new ClienteDTO()); //objeto dto para post
        return("clientes/registro-cliente");
    }

    //para registro
    @PostMapping("recibir-informacion-cliente")
    public String recibirInformacionCliente(@Valid @ModelAttribute("clienteDTO") ClienteDTO clienteDTO, //revisa las validaciones del dto
                                            BindingResult bindingResult, //para cachar mis validaciones a la bdd
                                            Model model, RedirectAttributes flash){

        if (bindingResult.hasErrors()) { //si se dispara alguna de mis validaciones
            model.addAttribute("contenido", "Registro de cliente inválido"); //muestra el mensaje
            return "/clientes/registro-cliente";
        }
        //revisar que no exista correo duplicado
        if (clienteService.verificarExistePorCorreo(clienteDTO.getCorreo())) {
            bindingResult.rejectValue("correo", "duplicate.email");
            model.addAttribute("contenido", "Registro de cliente");
            return "/clientes/registro-cliente";
        }
        //ya se hizo una validacion, pero haremos una segunda con los constraints de la bdd
        //útil por si se ejecuta varias veces este comando
        try {
            clienteService.guardar(clienteDTO); //guarda en la base de datos, es la magia :3
        }catch (DataIntegrityViolationException e){
            if(e.getMessage() != null && e.getMessage().contains("uq_cliente_correo")) //revisa si es por el unique
            {
                bindingResult.rejectValue("correo", "duplicate.email");
                model.addAttribute("contenido", "Registro de cliente inválido");
                return "/clientes/registro-cliente";
            }
            throw e; //si es cualquier otro error
        }
        model.addAttribute("success", "Cliente: \""+ clienteDTO.getNombre()+"\" ha sido registrado existosamente");
        model.addAttribute("contenido", "Registro de clientes");
        return "/clientes/registro-cliente";
    }

    //clase que trae cada correo y lo vincula al formulario
    @GetMapping("/buscar-cliente-correo/{dato}")
    @ResponseBody
    public List<ClienteBusquedaDTO> buscarClienteCorreo(@PathVariable String dato) {
        return clienteService.findClienteView(dato);
    }

    //clase que manda al formulario lleno
    @GetMapping("/buscar-cliente-lista")
    public String buscarClienteVista(Model model){
        model.addAttribute("clienteDTO", new ClienteDTO());
        model.addAttribute("contenido", "Buscar cliente por correo");
        return "clientes/modificar-cliente";
    }

    //clase que manda los datos al formulario para actualizar
    @PostMapping("/buscar-cliente-lista")
    public String buscarClientePost(@Valid @ModelAttribute("clienteDTO") ClienteDTO clienteDTO,
                                    BindingResult result,
                                    Model model) {
        Optional<Cliente> cliente = clienteService.findClienteByCorreo(clienteDTO.getCorreo());

        ClienteDTO datos = cliente
                .map(c -> ClienteDTO.builder()
                        .id(c.getId())
                        .nombre(c.getNombre())
                        .apellidos(c.getApellidos())
                        .correo(c.getCorreo())
                        .telefono(c.getTelefono())
                        .build())
                .orElse(null);

        if (datos == null) {
            model.addAttribute("warning", "missing.clientByEmail");
        }

        model.addAttribute("contenido", "Cliente a modificar");
        model.addAttribute("datos", datos);       //entidad Cliente
        model.addAttribute("clienteDTO", new ClienteDTO());      //para el form buscador y que no truene
        return "clientes/modificar-cliente";
    }


    //clase que actualiza los datos del cliente el rewrite
    @PostMapping("actualizar-cliente")
    public String actualizarCliente(@Valid @ModelAttribute("datos") ClienteDTO datos,
                                    BindingResult result,
                                    Model model,
                                    RedirectAttributes flash) {

        if (result.hasErrors()) {
            model.addAttribute("contenido", "Cliente a modificar con errores, revisa mensajes");
            model.addAttribute("clienteDTO", new ClienteDTO());
            return "clientes/modificar-cliente";
        }

        clienteService.guardar(datos);   //update
        flash.addFlashAttribute("success", "Cliente actualizado correctamente");
        return "redirect:/clientes/buscar-cliente-lista";
    }

    @PostMapping("eliminar-cliente/{id}")
    public String eliminarCliente(@PathVariable Integer id,
                                  RedirectAttributes flash) {

        try {
            clienteService.eliminarPorId(id);
            flash.addFlashAttribute("success", "Cliente eliminado correctamente");
        } catch (RuntimeException e) {
            flash.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/clientes/buscar-cliente-lista";
    }

}
