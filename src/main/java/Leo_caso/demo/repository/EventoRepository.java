package Leo_caso.demo.repository;

import Leo_caso.demo.domain.Evento;
import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {

    public List<Evento> findByActivo(Boolean activo);

    public List<Evento> findByFechaBetween(Date fechaInicio, Date fechaFin);

    public List<Evento> findByNombreContaining(String nombre);

    public long countByActivoTrue();
}