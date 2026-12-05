package mx.unam.dgtic.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import mx.unam.dgtic.exception.ResourceAlreadyExist;
import mx.unam.dgtic.exception.ResourceNotFoundException;
import mx.unam.dgtic.model.trabajador.entity.Trabajador;
import mx.unam.dgtic.service.ITrabajdorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/trabajadores")
public class TrabajadorController {

    @Autowired
    private ITrabajdorService trabajdorService;

    //Lectura completa de registros
    @GetMapping("/")
    public ResponseEntity<List<Trabajador>> listar(){
        return ResponseEntity.ok(trabajdorService.findAll());
    }


    //obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Trabajador> obtenerPorId(@Positive @PathVariable Integer id){
        Optional<Trabajador> trabajador= trabajdorService.findById(id);
        if (trabajador.isEmpty()){
            throw new ResourceNotFoundException("No se encontró el trabajador");
        }else{

            return ResponseEntity.ok(trabajador.get());
        }
    }

    @PostMapping(value = "/{idEmpresa}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Trabajador> crearTrabajador(@Valid @RequestBody Trabajador trabajador,
                                                   @Positive @PathVariable Integer idEmpresa){
        if(trabajdorService.verificarExistePorTelefono(trabajador.getTelefono())){
            throw new ResourceAlreadyExist("Este teléfono ya está vinculado a un trabajador, prueba con otro");
        }
        Trabajador guardar =trabajdorService.guardar(idEmpresa,trabajador);
        return ResponseEntity.ok(guardar);
    }

    //actualiza los clientes por id
    @PutMapping(value = "/{idTrabajador}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Trabajador> actualizarTrabajador(@Valid @RequestBody Trabajador trabajador,
                                                     @Positive @PathVariable Integer idTrabajador){

        Trabajador trabajador1=trabajdorService.actualizar(idTrabajador, trabajador);
        return ResponseEntity.ok(trabajador1);
    }

    //Eliminamos trabajadaro por ID
    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Trabajador> eliminarTrabajador(@Positive @PathVariable Integer id){
        Optional<Trabajador> trabajador= trabajdorService.findById(id);
        if (trabajador.isEmpty()){
            throw new ResourceNotFoundException("No se encotró al trabajador");
        }else{
            Trabajador trabajador1= Trabajador.builder() //para mostrar en el json
                    .nombre(trabajador.get().getNombre())
                    .apellidos(trabajador.get().getApellidos())
                    .id(trabajador.get().getId()).build();
            trabajdorService.eliminarPorId(id);
            return ResponseEntity.ok(trabajador1);
        }
    }
}
