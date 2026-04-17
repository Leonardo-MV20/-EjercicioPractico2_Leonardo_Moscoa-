package Leo_caso.demo.service;

import Leo_caso.demo.domain.Evento;
import Leo_caso.demo.repository.EventoRepository;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    @Transactional(readOnly = true)
    public List<Evento> getEventos() {
        return eventoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Evento> getEvento(Long id) {
        return eventoRepository.findById(id);
    }

    @Transactional
    public void save(Evento evento) {
        eventoRepository.save(evento);
    }

    @Transactional
    public void delete(Long id) {
        eventoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Evento> consultaPorEstado(Boolean activo) {
        return eventoRepository.findByActivo(activo);
    }

    @Transactional(readOnly = true)
    public List<Evento> consultaPorFechas(Date fechaInicio, Date fechaFin) {
        return eventoRepository.findByFechaBetween(fechaInicio, fechaFin);
    }

    @Transactional(readOnly = true)
    public List<Evento> consultaPorNombre(String nombre) {
        return eventoRepository.findByNombreContaining(nombre);
    }

    @Transactional(readOnly = true)
    public long contarActivos() {
        return eventoRepository.countByActivoTrue();
    }
}