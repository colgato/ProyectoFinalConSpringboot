package mx.unam.dgtic.controller;

import mx.unam.dgtic.model.cliente.dto.ClienteDTO;
import mx.unam.dgtic.model.establecimiento.dto.EstablecimientoDTO;
import mx.unam.dgtic.service.IClienteService;
import mx.unam.dgtic.service.IEstablecimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping(value = "formulario")
public class Formulario {

    @Autowired
    private IClienteService clienteService;

    @Autowired
    private IEstablecimientoService establecimientoService;

    //Desplegar el formulario /formulario/ver-formulario-cliente
    @GetMapping("ver-formulario-cliente")
    public String verFormularioCliente(Model model){
        model.addAttribute("contenido","Ingresa información cliente");
        return("formulario/formulario-cliente");
    }

    @PostMapping("recibir-informacion-cliente")
    public String recibirInformacionCliente(@RequestParam(value = "nombre") String nombre,
                                            @RequestParam(value = "apellidos") String apellidos,
                                            @RequestParam(value = "correo") String correo,
                                            @RequestParam(value = "telefono_de_contacto") String telefono_de_contacto,
                                            Model model){
        String cadena="Sin info";
        if(!nombre.isEmpty() && !apellidos.isEmpty() && !correo.isEmpty() && !telefono_de_contacto.isEmpty()){
            //si los datos a recibir no están vacíos
            ClienteDTO clienteDTO = ClienteDTO.builder()
                    .nombre(nombre)
                    .apellidos(apellidos)
                    .correo(correo)
                    .telefono_de_contacto(telefono_de_contacto)
                    .build();
            cadena=clienteDTO.toString();
            clienteService.guardar(clienteDTO); //guarda en la base de datos, es la magia :3
        }
        model.addAttribute("contenido", cadena);
        return "/formulario/formulario-cliente";
    }

    @GetMapping("ver-formulario-empresa")
    public String verFormularioEmpresa(Model model){
        model.addAttribute("contenido","Ingresa información empresa");
        return("formulario/formulario-empresa");
    }

    @PostMapping("recibir-informacion-empresa")
    public String recibirInformacionEmpresa(@RequestParam(value = "nombre") String nombre,
                                            @RequestParam(value = "correo") String correo,
                                            @RequestParam(value = "telefono_de_contacto") String telefono_de_contacto,
                                            Model model){
        String cadena="Sin info";
        if(!nombre.isEmpty() && !correo.isEmpty() && !telefono_de_contacto.isEmpty()){
            //si los datos a recibir no están vacíos
            EstablecimientoDTO establecimientoDto = EstablecimientoDTO.builder()
                    .nombre(nombre)
                    .correo(correo)
                    .telefono_de_contacto(telefono_de_contacto)
                    .build();
            cadena=establecimientoDto.toString();
            establecimientoService.guardar(establecimientoDto); //guarda en la base de datos, es la magia :3
        }
        model.addAttribute("contenido", cadena);
        return "/formulario/formulario-empresa";
    }
}
