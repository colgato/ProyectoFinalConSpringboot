package mx.unam.dgtic.service.Impl;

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
    public void guardar(EstablecimientoDTO establecimientoDto){
        establecimientoRepository.save(convertirDTOtoEntity(establecimientoDto));
    }

    private Establecimiento convertirDTOtoEntity(EstablecimientoDTO establecimientoDto){
        Establecimiento establecimiento= Establecimiento.builder()
                .nombre(establecimientoDto.getNombre())
                .telefono_de_contacto(establecimientoDto.getTelefono_de_contacto())
                .correo(establecimientoDto.getCorreo())
                .build();
        return establecimiento;
    }
}
