package mx.unam.dgtic.controller;


import jakarta.validation.Valid;
import mx.unam.dgtic.model.pedido.dto.PedidoBuscarEstadoDTO;
import mx.unam.dgtic.model.pedido.entity.Pedido;
import mx.unam.dgtic.service.IPedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

//MIGRAR A REST
@Controller
@RequestMapping("/pedidos")
public class PedidoController {
    @Autowired
    private IPedidoService pedidoService;


    @GetMapping("buscar-pedido-lista") //para estado
    public String buscarPedidoVista(Model model) {
        model.addAttribute("pedidoBuscarEstadoDTO", new PedidoBuscarEstadoDTO());
        model.addAttribute("contenido", "Buscar pedidos por estado");
        return "pedidos/buscar-pedido";
    }

    @PostMapping("buscar-pedido-lista")
    public String buscarPedidoPost(@Valid @ModelAttribute("pedidoBuscarEstadoDTO") PedidoBuscarEstadoDTO dto,
                                   BindingResult result,
                                   Model model) {

        model.addAttribute("contenido", "Buscar pedidos por estado");
        if (result.hasErrors()) { //si hay errores
            return "pedidos/buscar-pedido";
        }

        List<Pedido> pedidos = pedidoService.buscarPorEstado(dto.getEstado());
        model.addAttribute("pedidos", pedidos); //mete en pedidos los elementos de la lista

        if (pedidos.isEmpty()) {
            model.addAttribute("warning", "No se encontraron pedidos con ese estado");
        }

        return "pedidos/buscar-pedido";
    }

}
