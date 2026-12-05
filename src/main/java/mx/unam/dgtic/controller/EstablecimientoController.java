package mx.unam.dgtic.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import mx.unam.dgtic.exception.ResourceAlreadyExist;
import mx.unam.dgtic.exception.ResourceNotFoundException;
import mx.unam.dgtic.model.establecimiento.dto.EstablecimientoDTO;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;
import mx.unam.dgtic.service.IEstablecimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "establecimientos")
public class EstablecimientoController {

    @Autowired
    private IEstablecimientoService establecimientoService;


    //Lectura completa de registros
    @GetMapping("/")
    public ResponseEntity<List<Establecimiento>> listar(){
        return ResponseEntity.ok(establecimientoService.findAll());
    }

    //obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Establecimiento> obtenerPorId(@Positive @PathVariable Integer id){
        Optional<Establecimiento> establecimiento= establecimientoService.findById(id);
        if (establecimiento.isEmpty()){
            throw new ResourceNotFoundException("No se encontró el establecimiento");
        }else{

            return ResponseEntity.ok(establecimiento.get());
        }
    }

    @PostMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Establecimiento> crearEstablecimiento(@Valid @RequestBody EstablecimientoDTO establecimientoDTO){
        if(establecimientoService.verificarExistenciaDeTelefono(establecimientoDTO.getTelefono())){
            throw new ResourceAlreadyExist("Este teléfono ya está registrado, intenta con otro");
        }
        Establecimiento guardar =establecimientoService.guardar(establecimientoDTO);
        return ResponseEntity.ok(guardar);
    }

    //actualiza los establecimientos por id
    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Establecimiento> actualizarEstablecimiento(@Valid @RequestBody EstablecimientoDTO establecimientoDTO,
                                                     @Positive @PathVariable Integer id){

        Optional<Establecimiento> establecimiento =establecimientoService.actualizar(id, establecimientoDTO);
        return ResponseEntity.ok(establecimiento.get());
    }

    //Eliminamos establecimiento por ID
    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Establecimiento> eliminarEstablecimiento(@Positive @PathVariable Integer id){
        Optional<Establecimiento> establecimiento= establecimientoService.findById(id);
        if (establecimiento.isEmpty()){
            throw new ResourceNotFoundException("No se encontró el establecimiento");
        }else{
            Establecimiento establecimiento1= Establecimiento.builder() //para mostrar en el json
                    .id(establecimiento.get().getId())
                    .correo(establecimiento.get().getCorreo())
                    .nombre(establecimiento.get().getNombre())
                    .telefono(establecimiento.get().getTelefono()).build();
            establecimientoService.eliminarPorId(id);
            return ResponseEntity.ok(establecimiento1);
        }
    }

}
