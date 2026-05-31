// Pacote onde o service está localizado
package projetocodebar.projetofaculdadecodebar.service;

// Importações do Spring
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Importação das entidades
import projetocodebar.projetofaculdadecodebar.entity.Pedido;
import projetocodebar.projetofaculdadecodebar.entity.Usuario;

// Importação dos repositories
import projetocodebar.projetofaculdadecodebar.repository.PedidoRepository;
import projetocodebar.projetofaculdadecodebar.repository.UsuarioRepository;

// Importações do Java
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

// Define que essa classe é um Service do Spring
// Aqui ficam as regras de negócio
@Service
public class PedidoService {

    // Repository responsável pelos pedidos
    private final PedidoRepository pedidoRepository;

    // Repository responsável pelos usuários
    private final UsuarioRepository usuarioRepository;

    // Construtor com injeção de dependência
    public PedidoService(PedidoRepository pedidoRepository,
                         UsuarioRepository usuarioRepository) {

        this.pedidoRepository = pedidoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // Método somente leitura
    // Evita alterações no banco
    @Transactional(readOnly = true)
    public List<Pedido> listar() {

        // Retorna todos os pedidos do banco
        return pedidoRepository.findAll();
    }

    // Método que altera dados no banco
    @Transactional
    public Pedido criar(Pedido pedido) {

        // Valida os dados do pedido
        validar(pedido);

        // Busca o usuário no banco pelo ID
        Usuario usuario = usuarioRepository.findById(
                pedido.getUsuario().getId()
        ).orElseThrow(() ->
                new IllegalArgumentException(
                        "Usuário do pedido não encontrado"
                )
        );

        // Define o usuário encontrado
        pedido.setUsuario(usuario);

        // Se a data estiver vazia
        if (pedido.getCriadoEm() == null) {

            // Define data atual
            pedido.setCriadoEm(LocalDateTime.now());
        }

        // Salva o pedido no banco
        return pedidoRepository.save(pedido);
    }

    // Método para buscar pedido por ID
    @Transactional(readOnly = true)
    public Pedido buscarOuFalhar(Long id) {

        // Procura pedido
        return pedidoRepository.findById(id)

                // Se não encontrar, lança erro
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Pedido não encontrado: " + id
                        )
                );
    }

    // Método para atualizar pedido
    @Transactional
    public Pedido atualizar(Long id, Pedido dados) {

        // Busca pedido existente
        Pedido existente = buscarOuFalhar(id);

        // Valida novos dados
        validar(dados);

        // Atualiza status
        existente.setStatus(dados.getStatus());

        // Atualiza total
        existente.setTotal(dados.getTotal());

        // Busca usuário no banco
        Usuario usuario = usuarioRepository.findById(
                dados.getUsuario().getId()
        ).orElseThrow(() ->
                new IllegalArgumentException(
                        "Usuário do pedido não encontrado"
                )
        );

        // Atualiza usuário do pedido
        existente.setUsuario(usuario);

        // Salva alterações
        return pedidoRepository.save(existente);
    }

    // Método para excluir pedido
    @Transactional
    public void excluir(Long id) {

        // Busca pedido
        Pedido existente = buscarOuFalhar(id);

        // Remove pedido do banco
        pedidoRepository.delete(existente);
    }

    // Método privado usado para validar os dados
    private void validar(Pedido pedido) {

        // Verifica se o pedido é nulo
        Objects.requireNonNull(
                pedido,
                "Pedido não pode ser nulo"
        );

        // Verifica status vazio
        if (pedido.getStatus() == null ||
                pedido.getStatus().isBlank()) {

            throw new IllegalArgumentException(
                    "Status é obrigatório"
            );
        }

        // Verifica valor inválido
        if (pedido.getTotal() == null ||
                pedido.getTotal().compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Total inválido"
            );
        }

        // Verifica usuário vazio
        if (pedido.getUsuario() == null ||
                pedido.getUsuario().getId() == null) {

            throw new IllegalArgumentException(
                    "Usuário é obrigatório"
            );
        }
    }
}
