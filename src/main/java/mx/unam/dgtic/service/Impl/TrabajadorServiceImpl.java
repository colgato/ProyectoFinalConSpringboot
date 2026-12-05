package mx.unam.dgtic.service.Impl;

import mx.unam.dgtic.exception.ResourceNotFoundException;
import mx.unam.dgtic.model.establecimiento.entity.Establecimiento;
import mx.unam.dgtic.model.trabajador.entity.Trabajador;
import mx.unam.dgtic.repository.EstablecimientoRepository;
import mx.unam.dgtic.repository.TrabajadorRepository;
import mx.unam.dgtic.service.ITrabajdorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrabajadorServiceImpl implements ITrabajdorService {

    private final TrabajadorRepository trabajadorRepository;
    private final EstablecimientoRepository establecimientoRepository;

    public TrabajadorServiceImpl(TrabajadorRepository trabajadorRepository, EstablecimientoRepository establecimientoRepository) {
        this.trabajadorRepository = trabajadorRepository;
        this.establecimientoRepository = establecimientoRepository;
    }

    @Override
    public Trabajador guardar(Integer idEmpresa,Trabajador trabajador) {
        Establecimiento establecimiento=establecimientoRepository.findById(idEmpresa)
                .orElseThrow(()->new ResourceNotFoundException("No encontramos la empresa, info. de trabajador no guardada"));
        Trabajador t1=Trabajador.builder()
                .apellidos(trabajador.getApellidos())
                .correo(trabajador.getCorreo())
                .nombre(trabajador.getNombre())
                .telefono(trabajador.getTelefono())
                .establecimiento(establecimiento)
                .build();
        return trabajadorRepository.save(t1);
    }

    @Override
    public Trabajador actualizar(Integer id, Trabajador trabajador) {
        Optional<Trabajador> t1 = findById(id);
        if(t1.isEmpty()){
            throw new ResourceNotFoundException("No se encontro trabajador asociado a este id");
        }else{
            if(null != trabajador.getNombre()) t1.get().setNombre(trabajador.getNombre());
            if(null != trabajador.getApellidos()) t1.get().setApellidos(trabajador.getApellidos());
            if(null != trabajador.getCorreo()) t1.get().setCorreo(trabajador.getCorreo());
            if(null != trabajador.getTelefono()) t1.get().setTelefono(trabajador.getTelefono());
            return trabajadorRepository.save(t1.get());
        }
    }

    @Override
    public void eliminarPorId(Integer id) {
        Optional<Trabajador> trabajador=findById(id);
        trabajadorRepository.delete(trabajador.get());

    }

    @Override
    public List<Trabajador> findAll() {
        return trabajadorRepository.findAll();
    }

    @Override
    public Optional<Trabajador> findById(Integer id) {
        Optional<Trabajador> trabajador = trabajadorRepository.findById(id);
        if(trabajador.isEmpty()) throw new ResourceNotFoundException("Trabajador no encontrado");
        else return trabajador;
    }

    @Override
    public Boolean verificarExistePorTelefono(String telefono) {
        return trabajadorRepository.existsByTelefono(telefono);
    }
}
