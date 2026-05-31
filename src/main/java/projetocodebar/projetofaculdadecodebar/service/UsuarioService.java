// Pacote onde o service está localizado
package projetocodebar.projetofaculdadecodebar.service;

// Importações do Spring
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Importação da entidade Usuario
import projetocodebar.projetofaculdadecodebar.entity.Usuario;

// Importação do repository
import projetocodebar.projetofaculdadecodebar.repository.UsuarioRepository;

// Importações do Java
import java.util.List;
import java.util.Objects;

// Define que essa classe é um Service do Spring
// Aqui ficam as regras de negócio
@Service
public class UsuarioService {

    // Repository responsável pelo acesso ao banco
    private final UsuarioRepository usuarioRepository;


    // Construtor com injeção de dependência
    public UsuarioService(UsuarioRepository usuarioRepository)
    {
        this.usuarioRepository = usuarioRepository;

    }


    // Método apenas de leitura
    // Não altera dados no banco
    @Transactional(readOnly = true)
    public List<Usuario> listar() {

        // Retorna todos os usuários
        return usuarioRepository.findAll();
    }

    // Método para criar usuário
    @Transactional
    public Usuario criar(Usuario usuario) {

        // Valida os dados
        validar(usuario);



        // Salva no banco
        return usuarioRepository.save(usuario);

    }

    // Método para buscar usuário pelo ID
    @Transactional(readOnly = true)
    public Usuario buscarOuFalhar(Long id) {

        // Procura usuário no banco
        return usuarioRepository.findById(id)

                // Caso não encontre, lança erro
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Usuário não encontrado: " + id
                        )
                );
    }

    // Método para atualizar usuário
    @Transactional
    public Usuario atualizar(Long id, Usuario dados) {

        // Busca usuário existente
        Usuario existente = buscarOuFalhar(id);

        // Valida novos dados
        validar(dados);

        // Atualiza CPF
        existente.setCpf(dados.getCpf());

        // Atualiza email
        existente.setEmail(dados.getEmail());



        // Salva alterações no banco
        return usuarioRepository.save(existente);
    }

    // Método para excluir usuário
    @Transactional
    public void excluir(Long id) {

        // Busca usuário
        Usuario existente = buscarOuFalhar(id);

        // Remove do banco
        usuarioRepository.delete(existente);
    }

    // Método privado usado para validar dados
    private void validar(Usuario usuario) {

        // Verifica se usuário é nulo
        Objects.requireNonNull(
                usuario,
                "Usuário não pode ser nulo"
        );

        // Verifica CPF vazio
        if (usuario.getCpf() == null ||
                usuario.getCpf().isBlank()) {

            throw new IllegalArgumentException(
                    "CPF é obrigatório"
            );
        }

        // Verifica email vazio
        if (usuario.getEmail() == null ||
                usuario.getEmail().isBlank()) {

            throw new IllegalArgumentException(
                    "Email é obrigatório"
            );
        }

        // Verifica senha vazia
        if (usuario.getSenha() == null ||
                usuario.getSenha().isBlank()) {

            throw new IllegalArgumentException(
                    "Senha é obrigatória"
            );
        }
    }
}