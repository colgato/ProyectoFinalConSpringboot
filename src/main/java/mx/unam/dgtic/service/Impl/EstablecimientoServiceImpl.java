package mx.unam.dgtic.service.Impl;

import mx.unam.dgtic.exception.ResourceNotFoundException;
import mx.unam.dgtic.model.establecimiento.dto.EstablecimientoBusquedaDTO;
import mx.unam.dgtic.model.establecimiento.dto.EstablecimientoDTO;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;
import mx.unam.dgtic.repository.EstablecimientoRepository;
import mx.unam.dgtic.service.IEstablecimientoService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EstablecimientoServiceImpl implements IEstablecimientoService {

    private final EstablecimientoRepository establecimientoRepository;
    public EstablecimientoServiceImpl (EstablecimientoRepository establecimientoRepository){
        this.establecimientoRepository = establecimientoRepository;
    }

    @Override
    public Long countEstablecimientos() {
        return establecimientoRepository.findAll().stream().count();
    }

    @Override
    public List<Establecimiento> showEstablecimientosNames() {
        int i=1;
        List<Establecimiento> establecimientos=new ArrayList<>();
        for (Establecimiento e : establecimientoRepository.findAll()){
            System.out.println(i++ +") "+e.getNombre());
            establecimientos.add(e);
        }
        return establecimientos;
    }

    @Override
    public Optional<Establecimiento> findEstablecimientoByCorreo(String correo) {
        return establecimientoRepository.findFirstByCorreo(correo);
    }

    @Override
    public Optional<Establecimiento> findEstablecimientoByTelefono(String telefono) {
        return establecimientoRepository.findFirstByTelefono(telefono);
    }

    @Override
    public Establecimiento guardar(EstablecimientoDTO establecimientoDto){

//        if(establecimientoDto.getId()!=null){ //si ya existe el establecimiento actualiza
//            Establecimiento establecimiento=Establecimiento.builder()
//                    .id(establecimientoDto.getId())
//                    .nombre(establecimientoDto.getNombre())
//                    .telefono(establecimientoDto.getTelefono())
//                    .correo(establecimientoDto.getCorreo())
//                    .build();
//            establecimientoRepository.save(establecimiento);
//        }else establecimientoRepository.save(convertirDTOtoEntity(establecimientoDto));
        return establecimientoRepository.save(convertirDTOtoEntity(establecimientoDto));
    }



    @Override
    public Boolean verificarExistenciaDeTelefono(String telefono) {
        return establecimientoRepository.existsByTelefono(telefono);
    }

    @Override
    public List<EstablecimientoBusquedaDTO> findEstablecimientoView(String dato) {
        return establecimientoRepository.findEstablecimientoView(dato);
    }

    @Override
    public void eliminarPorId(Integer id) {
        if (id==null || !establecimientoRepository.existsById(id)){
            throw new RuntimeException("Establecimiento no encontrado por id:"+id);
        }
        establecimientoRepository.deleteById(id);
    }

    @Override
    public List<Establecimiento> findAll() {
        return establecimientoRepository.findAll();
    }

    @Override
    public Optional<Establecimiento> findById(Integer id) {
        return establecimientoRepository.findById(id);
    }

    @Override
    public Optional <Establecimiento> actualizar(Integer id, EstablecimientoDTO establecimientoDTO) {
        Optional<Establecimiento> establecimientodb= establecimientoRepository.findById(id);
        if(establecimientodb.isEmpty()) throw new ResourceNotFoundException("No se encontro el establecimiento");
        if(establecimientoDTO.getTelefono() != null) establecimientodb.get().setTelefono(establecimientoDTO.getTelefono());
        if(null != establecimientoDTO.getNombre()) establecimientodb.get().setNombre(establecimientoDTO.getNombre());
        if(null != establecimientoDTO.getCorreo()) establecimientodb.get().setCorreo(establecimientoDTO.getCorreo());

        return establecimientodb;
    }

    @Override
    public Establecimiento dtoEntity(EstablecimientoDTO establecimientoDTO) {
        return convertirDTOtoEntity(establecimientoDTO);
    }

    private Establecimiento convertirDTOtoEntity(EstablecimientoDTO establecimientoDto){
        Establecimiento establecimiento= Establecimiento.builder()
                .nombre(establecimientoDto.getNombre())
                .telefono(establecimientoDto.getTelefono())
                .correo(establecimientoDto.getCorreo())
                .build();
        return establecimiento;
    }
}
