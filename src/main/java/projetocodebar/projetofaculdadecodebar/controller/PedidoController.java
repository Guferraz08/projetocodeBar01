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

// Importação das entidades
import projetocodebar.projetofaculdadecodebar.entity.Pedido;
import projetocodebar.projetofaculdadecodebar.entity.Usuario;

// Importação dos serviços
import projetocodebar.projetofaculdadecodebar.service.PedidoService;
import projetocodebar.projetofaculdadecodebar.service.UsuarioService;

// Importação de lista
import java.util.List;

// Define que essa classe é um Controller do Spring MVC
@Controller

// Define a rota base do controller
// Todas as rotas começam com /pedidos
@RequestMapping("/pedidos")
public class PedidoController {

    // Serviço responsável pelas regras de negócio dos pedidos
    private final PedidoService pedidoService;

    // Serviço responsável pelas regras de negócio dos usuários
    private final UsuarioService usuarioService;

    // Construtor com injeção de dependência
    // O Spring cria automaticamente os serviços
    public PedidoController(PedidoService pedidoService, UsuarioService usuarioService) {
        this.pedidoService = pedidoService;
        this.usuarioService = usuarioService;
    }

    // Rota GET para listar pedidos
    // URL: /pedidos
    @GetMapping
    public String listar(Model model) {


        // Busca todos os pedidos
        List<Pedido> pedidos = pedidoService.listar();

        // Envia os pedidos para a página HTML
        model.addAttribute("pedidos", pedidos);

        // Retorna a página que será renderizada
        return "html/pedidos";
    }

    // Rota GET para abrir formulário de novo pedido
    // URL: /pedidos/novo
    @GetMapping("/novo")
    public String novo(Model model) {

        // Cria um objeto vazio de pedido
        model.addAttribute("pedido", new Pedido());

        // Busca todos os usuários
        List<Usuario> usuarios = usuarioService.listar();

        // Envia os usuários para o formulário
        model.addAttribute("usuarios", usuarios);

        // Retorna a página do formulário
        return "html/pedidos-form";
    }

    // Rota POST para cadastrar pedido
    // URL: /pedidos
    @PostMapping
    public String criar(@ModelAttribute Pedido pedido,
                        RedirectAttributes redirectAttributes) {

        try {

            // Salva o pedido
            pedidoService.criar(pedido);

            // Mensagem de sucesso
            redirectAttributes.addFlashAttribute(
                    "success",
                    "Pedido cadastrado com sucesso!"
            );

            // Redireciona para listagem
            return "redirect:/pedidos";

        } catch (RuntimeException e) {

            // Mensagem de erro
            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            // Volta para formulário
            return "redirect:/pedidos/novo";
        }
    }

    // Rota GET para editar pedido
    // URL: /pedidos/{id}/editar
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {

        // Busca pedido pelo ID
        Pedido pedido = pedidoService.buscarOuFalhar(id);

        // Busca usuários
        List<Usuario> usuarios = usuarioService.listar();

        // Envia pedido para tela
        model.addAttribute("pedido", pedido);

        // Envia usuários para tela
        model.addAttribute("usuarios", usuarios);

        // Retorna formulário
        return "html/pedidos-form";
    }


    // Rota POST para atualizar pedido
    // URL: /pedidos/{id}/editar
    @PostMapping("/{id}/editar")
    public String atualizar(@PathVariable Long id,
                            @ModelAttribute Pedido pedido,
                            RedirectAttributes redirectAttributes) {

        try {

            // Atualiza pedido
            pedidoService.atualizar(id, pedido);

            // Mensagem de sucesso
            redirectAttributes.addFlashAttribute(
                    "success",
                    "Pedido atualizado com sucesso!"
            );

            // Redireciona para listagem
            return "redirect:/pedidos";

        } catch (RuntimeException e) {

            // Mensagem de erro
            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            // Volta para edição
            return "redirect:/pedidos/" + id + "/editar";
        }
    }

    // Rota POST para excluir pedido
    // URL: /pedidos/{id}/excluir
    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id,
                          RedirectAttributes redirectAttributes) {

        try {

            // Exclui pedido
            pedidoService.excluir(id);

            // Mensagem de sucesso
            redirectAttributes.addFlashAttribute(
                    "success",
                    "Pedido excluído com sucesso!"
            );

        } catch (RuntimeException e) {

            // Mensagem de erro
            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );
        }

        // Redireciona para listagem
        return "redirect:/pedidos";
    }
}









