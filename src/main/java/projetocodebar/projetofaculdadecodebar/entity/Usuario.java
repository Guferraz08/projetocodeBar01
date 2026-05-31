// Pacote onde a entidade Usuario está localizada
package projetocodebar.projetofaculdadecodebar.entity;

// Importações do JPA (Jakarta Persistence)
import jakarta.persistence.*;

// Importações do Java
import java.io.Serial;
import java.io.Serializable;

// Define que essa classe representa uma tabela do banco
@Entity

// Define o nome da tabela no banco de dados
@Table(name = "usuarios")
public class Usuario implements Serializable {

    // Identificador de versão da serialização
    @Serial
    private static final long serialVersionUID = 1L;

    // Define que esse campo é a chave primária
    @Id

    // Faz o ID ser gerado automaticamente pelo banco
    // IDENTITY = auto incremento
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Coluna obrigatória
    // length = tamanho máximo
    // unique = não pode repetir
    @Column(nullable = false, length = 14, unique = true)
    private String cpf;

    // Coluna obrigatória
    // tamanho máximo 120 caracteres
    // email não pode repetir
    @Column(nullable = false, length = 120, unique = true)
    private String email;

    // Coluna obrigatória
    // senha pode ter até 255 caracteres
    @Column(nullable = false, length = 255)
    private String senha;

    // Construtor vazio obrigatório para o JPA
    public Usuario() {
    }

    // Retorna o ID do usuário
    public Long getId() {
        return id;
    }

    // Define o ID do usuário
    public void setId(Long id) {
        this.id = id;
    }

    // Retorna o CPF
    public String getCpf() {
        return cpf;
    }

    // Define o CPF
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // Retorna o email
    public String getEmail() {
        return email;
    }

    // Define o email
    public void setEmail(String email) {
        this.email = email;
    }

    // Retorna a senha
    public String getSenha() {
        return senha;
    }

    // Define a senha
    public void setSenha(String senha) {
        this.senha = senha;
    }
}