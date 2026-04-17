package Leo_caso.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import Leo_caso.demo.domain.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    List<Usuario> findByRolNombre(String nombre);
}
