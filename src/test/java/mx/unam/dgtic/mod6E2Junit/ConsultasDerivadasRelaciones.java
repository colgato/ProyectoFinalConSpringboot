package mx.unam.dgtic.mod6E2Junit;

import jakarta.transaction.Transactional;
import mx.unam.dgtic.model.pedido.entity.Pedido;
import mx.unam.dgtic.repository.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

@SpringBootTest
@Transactional
public class ConsultasDerivadasRelaciones {

    private final static String NOMBRE="Luis Angel Romo Aldaco";
    private final static Integer ID=2;


    @Autowired
    PedidoRepository pedidoRepository;

    @Test
    void mostrarDatosDelPedido(){
        System.out.println(NOMBRE);
        Optional<Pedido> pedido1 = pedidoRepository.findFirstById(ID);

        Optional<Pedido> trabajador= pedidoRepository.findFirstByTrabajadorId(pedido1.get().getTrabajador().getId());
        Optional<Pedido> cliente= pedidoRepository.findFirstByClienteId(pedido1.get().getCliente().getId());

        if (pedido1.isPresent()){
            System.out.println("Hola "+cliente.get().getCliente().getNombre()+
                    "\nTu pedido del establecimiento \""+trabajador.get().getTrabajador().getEstablecimiento().getNombre()+
                    "\" se asignó a "+trabajador.get().getTrabajador().getNombre()+
                    "\nEstado: "+pedido1.get().getEstado());

        }else {
            System.out.println("El pedido no ha sido generado");
        }


    }
}
