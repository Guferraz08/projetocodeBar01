// Pacote onde o controller está localizado
package projetocodebar.projetofaculdadecodebar.controller;

// Importações do Spring MVC
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// Usado para enviar mensagens temporárias após redirect
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Importação da entidade Usuario
import projetocodebar.projetofaculdadecodebar.entity.Usuario;

// Importação do service de usuário
import projetocodebar.projetofaculdadecodebar.service.UsuarioService;

// Importação de lista
import java.util.List;

// Define que essa classe é um Controller do Spring
@Controller

// Define a rota principal do controller
// Todas as rotas começam com /usuarios
@RequestMapping("/usuarios")
public class UsuarioController {

    // Service responsável pelas regras de negócio
    private final UsuarioService usuarioService;

    // Construtor com injeção de dependência
    // O Spring cria automaticamente o UsuarioService
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Rota GET para listar usuários
    // URL: /usuarios
    @GetMapping
    public String listar(Model model) {

        // Busca todos os usuários
        List<Usuario> usuarios = usuarioService.listar();

        // Envia os usuários para a página HTML
        model.addAttribute("usuarios", usuarios);

        // Retorna a página de listagem
        return "html/usuarios";
    }

    // Rota GET para abrir formulário de cadastro
    // URL: /usuarios/novo
    @GetMapping("/novo")
    public String novo(Model model) {

        // Cria um usuário vazio
        model.addAttribute("usuario", new Usuario());

        // Retorna a página do formulário
        return "html/usuarios-form";
    }

    // Rota POST para cadastrar usuário
    // URL: /usuarios
    @PostMapping
    public String criar(@ModelAttribute Usuario usuario,
                        RedirectAttributes redirectAttributes) {

        try {

            // Salva o usuário
            usuarioService.criar(usuario);

            // Mensagem de sucesso
            redirectAttributes.addFlashAttribute(
                    "success",
                    "Usuário cadastrado com sucesso!"
            );

            // Redireciona para listagem
            return "redirect:/usuarios";

        } catch (RuntimeException e) {

            // Mensagem de erro
            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            // Volta para formulário
            return "redirect:/usuarios/novo";
        }
    }

    // Rota GET para abrir edição do usuário
    // URL: /usuarios/{id}/editar
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {

        // Busca usuário pelo ID
        Usuario usuario = usuarioService.buscarOuFalhar(id);

        // Envia usuário para a página
        model.addAttribute("usuario", usuario);

        // Retorna formulário de edição
        return "html/usuarios-form";
    }

    // Rota POST para atualizar usuário
    // URL: /usuarios/{id}/editar
    @PostMapping("/{id}/editar")
    public String atualizar(@PathVariable Long id,
                            @ModelAttribute Usuario usuario,
                            RedirectAttributes redirectAttributes) {

        try {

            // Atualiza usuário
            usuarioService.atualizar(id, usuario);

            // Mensagem de sucesso
            redirectAttributes.addFlashAttribute(
                    "success",
                    "Usuário atualizado com sucesso!"
            );

            // Redireciona para listagem
            return "redirect:/usuarios";

        } catch (RuntimeException e) {

            // Mensagem de erro
            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            // Volta para edição
            return "redirect:/usuarios/" + id + "/editar";
        }
    }

    // Rota POST para excluir usuário
    // URL: /usuarios/{id}/excluir
    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id,
                          RedirectAttributes redirectAttributes) {


        // Tratamento  de Erro
        try {

            // Exclui usuário
            usuarioService.excluir(id);

            // Mensagem de sucesso
            redirectAttributes.addFlashAttribute(
                    "success",
                    "Usuário excluído com sucesso!"
            );

        } catch (RuntimeException e) {

            // Mensagem de erro
            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );
        }

        // Redireciona para listagem
        return "redirect:/usuarios";
    }
}