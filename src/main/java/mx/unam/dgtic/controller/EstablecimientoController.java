package mx.unam.dgtic.controller;

import jakarta.validation.Valid;
import mx.unam.dgtic.model.establecimiento.dto.EstablecimientoBusquedaDTO;
import mx.unam.dgtic.model.establecimiento.dto.EstablecimientoDTO;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;
import mx.unam.dgtic.service.IEstablecimientoService;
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
@RequestMapping(value = "establecimientos")
public class EstablecimientoController {

    @Autowired
    private IEstablecimientoService establecimientoService;

    @GetMapping("registro-empresa")
    public String verFormularioEmpresa(Model model){
        model.addAttribute("contenido","Ingresa información empresa");
        model.addAttribute("establecimientoDTO",new EstablecimientoDTO());
        return("establecimientos/registro-empresa");
    }

    @PostMapping("recibir-informacion-empresa")
    public String recibirInformacionEmpresa(@Valid @ModelAttribute ("establecimientoDTO") EstablecimientoDTO establecimientoDTO,
                                            BindingResult bindingResult,
                                            Model model){

        if (bindingResult.hasErrors()) { //si se dispara alguna de mis validaciones
            model.addAttribute("contenido", "Registro de empresa inválido"); //muestra el mensaje
            return "/establecimientos/registro-empresa";
        }
        //revisar que no exista correo duplicado
        if (establecimientoService.verificarExistenciaDeTelefono(establecimientoDTO.getTelefono())) {
            bindingResult.rejectValue("correo", "duplicate.mobileNumber");
            model.addAttribute("contenido", "Registro de empresa");
            return "/establecimientos/registro-empresa";
        }
        //ya se hizo una validacion, pero haremos una segunda con los constraints de la bdd
        //útil por si se ejecuta varias veces este comando
        try {
            establecimientoService.guardar(establecimientoDTO); //guarda en la base de datos, es la magia :3
        }catch (DataIntegrityViolationException e){
            if(e.getMessage() != null && e.getMessage().contains("uq_establecimiento_telefono")) //revisa si es por el unique
            {
                bindingResult.rejectValue("correo", "duplicate.mobileNumber");
                model.addAttribute("contenido", "Registro de empresa inválido");
                return "/establecimientos/registro-empresa";
            }
            throw e; //si es cualquier otro error
        }
        model.addAttribute("success", "Empresa: \""+ establecimientoDTO.getNombre()+"\" ha sido registrado existosamente");
        model.addAttribute("contenido", "Registro de empresa");
        return "/establecimientos/registro-empresa";
    }

    //clase que trae cada telefono y lo vincula al formulario
    @GetMapping("/buscar-establecimiento-telefono/{dato}")
    @ResponseBody
    public List<EstablecimientoBusquedaDTO> buscarClienteCorreo(@PathVariable String dato) {
        return establecimientoService.findEstablecimientoView(dato);
    }

    //clase que manda al formulario lleno
    @GetMapping("/buscar-establecimiento-lista")
    public String buscarClienteVista(Model model){
        model.addAttribute("establecimientoDTO", new EstablecimientoDTO());
        model.addAttribute("contenido", "Buscar establecimiento por número de teléfono");
        return "establecimientos/modificar-establecimiento";
    }

    //clase que manda los datos al formulario para actualizar
    @PostMapping("/buscar-establecimiento-lista")
    public String buscarEstablecimientoPost(@Valid @ModelAttribute("establecimientoDTO") EstablecimientoDTO establecimientoDTO,
                                    BindingResult result,
                                    Model model) {
        Optional<Establecimiento> establecimiento = establecimientoService.findEstablecimientoByTelefono(establecimientoDTO.getTelefono());

        EstablecimientoDTO datos = establecimiento
                .map(e -> EstablecimientoDTO.builder()
                        .id(e.getId())
                        .nombre(e.getNombre())
                        .correo(e.getCorreo())
                        .telefono(e.getTelefono())
                        .build())
                .orElse(null);

        if (datos == null) {
            model.addAttribute("warning", "missing.stablishmentByMobileNumber");
        }

        model.addAttribute("contenido", "Buscar establecimiento por número de teléfono");
        model.addAttribute("datos", datos);       //entidad Establecimiento
        model.addAttribute("establecimientoDTO", new EstablecimientoDTO());      //para el form buscador y que no truene
        return "establecimientos/modificar-establecimiento";
    }

    //clase que actualiza los datos del establecimiento el rewrite
    @PostMapping("actualizar-establecimiento")
    public String actualizarEstablecimiento(@Valid @ModelAttribute("datos") EstablecimientoDTO datos,
                                    BindingResult result,
                                    Model model,
                                    RedirectAttributes flash) {

        if (result.hasErrors()) {
            model.addAttribute("contenido", "Establecimiento a modificar con errores, revisa mensajes");
            model.addAttribute("establecimientoDTO", new EstablecimientoDTO());
            return "establecimientos/modificar-establecimiento";
        }

        establecimientoService.guardar(datos);   //update
        flash.addFlashAttribute("success", "Establecimiento actualizado correctamente");
        return "redirect:/establecimientos/buscar-establecimiento-lista";
    }

    @PostMapping("eliminar-establecimiento/{id}")
    public String eliminarEstablecimiento(@PathVariable Integer id,
                                          RedirectAttributes flash){
        try {
            establecimientoService.eliminarPorId(id);
            flash.addFlashAttribute("success", "Establecimiento eliminado correctamente");
        }catch (RuntimeException e){
            flash.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/establecimientos/buscar-establecimiento-lista";
    }
}
