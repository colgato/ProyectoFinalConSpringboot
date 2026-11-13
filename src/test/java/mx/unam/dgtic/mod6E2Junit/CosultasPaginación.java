package mx.unam.dgtic.mod6E2Junit;

import mx.unam.dgtic.model.cliente.entity.Cliente;
import mx.unam.dgtic.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@SpringBootTest
public class CosultasPaginación {
    final String NOMBRE = "Luis Angel Romo Aldaco";
    private final int PAGE_SIZE=5;

    @Autowired
    ClienteRepository clienteRepository;


    private <T> void analizarPagina(Page<T> page){ //para dar informacion de cada pagina
        System.out.printf("Página %d/%d | Elementos: %d | Total: %d%n",
                page.getNumber() + 1,
                page.getTotalPages(),
                page.getNumberOfElements(),
                page.getTotalElements()
        );
    }

    @Test
    void paginadasTest(){
        System.out.println(NOMBRE);
        System.out.println("--Clientes-- ");
        Pageable pageable = PageRequest.of(0,PAGE_SIZE);
        Page<Cliente> page;
        do{
            page =clienteRepository.findAll(pageable);
            analizarPagina(page);
            page.forEach(c->{
                System.out.println(c.getNombre()+ " "+ c.getApellidos());
            });
            pageable= page.nextPageable();
        }while (page.hasNext());

        System.out.println(NOMBRE);
        pageable = PageRequest.of(0,PAGE_SIZE);
        System.out.println("--Clientes ordenados por nombre ASC-- ");
        do{
            page =clienteRepository.findAllByOrderByNombreAsc(pageable);
            analizarPagina(page);
            page.forEach(c->{
                System.out.println(c.getNombre()+ " "+ c.getApellidos());
            });
            pageable= page.nextPageable();
        }while (page.hasNext());

        System.out.println(NOMBRE);
        pageable = PageRequest.of(0,PAGE_SIZE);
        System.out.println("--Clientes ordenados por apelldio ASC-- ");
        do{
            page =clienteRepository.findAllByOrderByApellidosAsc(pageable);
            analizarPagina(page);
            page.forEach(c->{
                System.out.println(c.getApellidos()+ " "+ c.getNombre());
            });
            pageable= page.nextPageable();
        }while (page.hasNext());

    }



}
