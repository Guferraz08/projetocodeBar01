// Pacote onde a entidade Pedido está localizada
package projetocodebar.projetofaculdadecodebar.entity;

// Importações do Jakarta Persistence (JPA)
import jakarta.persistence.*;

// Importações do Java
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// Define que essa classe é uma entidade do banco de dados
@Entity

// Define o nome da tabela no banco
@Table(name = "pedidos")
public class Pedido implements Serializable {

    // Identificador de versão da serialização
    // Usado quando a classe implementa Serializable
    @Serial
    private static final long serialVersionUID = 1L;

    // Define que esse atributo é a chave primária
    @Id()


    // Gera o ID automaticamente no banco
    // IDENTITY = auto incremento
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    // Coluna obrigatória no banco
    @Column(nullable = false)
    private String status;

    // Coluna decimal com:
    // até 12 números no total
    // 2 casas decimais
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total;

    // Data e hora de criação do pedido
    @Column(nullable = false)
    private LocalDateTime criadoEm;

    // Muitos pedidos podem pertencer a um usuário
    @ManyToOne(fetch = FetchType.LAZY)

    // Nome da chave estrangeira no banco
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    // Construtor vazio obrigatório para o JPA
    public Pedido() {
    }


    // Método executado automaticamente antes de salvar no banco
    @PrePersist
    public void prePersist() {

        // Se criadoEm estiver vazio
        if (criadoEm == null) {

            // Define a data/hora atual
            criadoEm = LocalDateTime.now();
        }
    }

    // Retorna o ID do pedido
    public Long getId() {
        return id;
    }

    // Define o ID do pedido
    public void setId(Long id) {
        this.id = id;
    }

    // Retorna o status do pedido
    public String getStatus() {
        return status;
    }

    // Define o status do pedido
    public void setStatus(String status) {
        this.status = status;
    }

    // Retorna o valor total do pedido
    public BigDecimal getTotal() {
        return total;
    }

    // Define o valor total do pedido
    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    // Retorna a data de criação
    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    // Define a data de criação
    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    // Retorna o usuário relacionado ao pedido
    public Usuario getUsuario() {
        return usuario;
    }

    // Define o usuário do pedido
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}