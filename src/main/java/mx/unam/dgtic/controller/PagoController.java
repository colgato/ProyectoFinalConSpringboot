package mx.unam.dgtic.controller;

import jakarta.validation.Valid;
import mx.unam.dgtic.model.pago.dto.PagoBusquedaFechaDTO;
import mx.unam.dgtic.model.pago.entity.Pago;
import mx.unam.dgtic.service.IPagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private IPagoService pagoService;

    @GetMapping("buscar-pago-lista")
    public String buscarPagoVista(Model model) {
        model.addAttribute("pagoBusquedaFechaDTO", new PagoBusquedaFechaDTO());
        model.addAttribute("contenido", "Buscar pagos por rango de fechas");
        return "pagos/buscar-pago";
    }

    @PostMapping("buscar-pago-lista")
    public String buscarPagoPost(@Valid @ModelAttribute("pagoBusquedaFechaDTO") PagoBusquedaFechaDTO dto,
                                 BindingResult result,
                                 Model model) {

        model.addAttribute("contenido", "Buscar pagos por rango de fechas");

        if (result.hasErrors()) { //si hay errores regresate a la pagina normal
            model.addAttribute("contenido", "Error en fechas introducidas");
            return "pagos/buscar-pago";
        }

        if (dto.getFechaInicio().isAfter(dto.getFechaFin())) { //si ponen la fecha de inicio después de la fecha fin
            model.addAttribute("warning", "La fecha de inicio no puede ser posterior a la fecha fin");
            return "pagos/buscar-pago";
        }

        List<Pago> pagos = pagoService.buscarPorRangoFechas(dto.getFechaInicio(), dto.getFechaFin());
        model.addAttribute("pagos", pagos);

        if (pagos.isEmpty()) { //si vacío el rango de fechas
            model.addAttribute("warning", "No se encontraron pagos en ese rango de fechas");
        }

        return "pagos/buscar-pago";
    }

}
