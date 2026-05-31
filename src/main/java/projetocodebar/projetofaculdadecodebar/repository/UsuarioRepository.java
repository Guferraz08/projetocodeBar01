package projetocodebar.projetofaculdadecodebar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import projetocodebar.projetofaculdadecodebar.entity.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByCpf(String cpf);


}

