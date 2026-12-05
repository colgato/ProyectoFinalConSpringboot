package mx.unam.dgtic.controller;


import jakarta.validation.Valid;
import mx.unam.dgtic.model.detallepedido.dto.DetallePedidoBuscarPorIdPedidoDTO;
import mx.unam.dgtic.model.detallepedido.entity.DetallePedido;
import mx.unam.dgtic.service.IDetallePedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/detalles")
public class DetallePedidoController {

    @Autowired
    private final IDetallePedidoService detallePedidoService;

    //no se por que en este controller me pedía inyectar así
    public DetallePedidoController(IDetallePedidoService detallePedidoService) {
        this.detallePedidoService = detallePedidoService;
    }

    @GetMapping("buscar-detalle-lista")
    public String buscarDetalleVista(Model model) {
        model.addAttribute("detalleBusquedaPorIdPedidoDTO", new DetallePedidoBuscarPorIdPedidoDTO());
        model.addAttribute("contenido", "Buscar detalles por ID de pedido");
        return "detalles/buscar-detalle";
    }

    @PostMapping("buscar-detalle-lista")
    public String buscarDetallePost(@Valid @ModelAttribute("detalleBusquedaPorIdPedidoDTO") DetallePedidoBuscarPorIdPedidoDTO dto,
                                    BindingResult result,
                                    Model model) {

        model.addAttribute("contenido", "Buscar detalles por ID de pedido");

        if (result.hasErrors()) {
            return "detalles/buscar-detalle";
        }

        List<DetallePedido> detalles = detallePedidoService.buscarPorIdPedido(dto.getIdPedido());
        BigDecimal total = detallePedidoService.calcularTotalPedido(dto.getIdPedido());

        model.addAttribute("detalles", detalles);
        model.addAttribute("total", total);

        if (detalles.isEmpty()) {
            model.addAttribute("warning", "No se encontraron detalles para el pedido " + dto.getIdPedido());
        }

        return "detalles/buscar-detalle";
    }
}
