package Leo_caso.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import  Leo_caso.demo.domain.Rol;

public interface RolRepository extends JpaRepository<Rol, Long> {
    Rol findByNombre(String nombre);
}