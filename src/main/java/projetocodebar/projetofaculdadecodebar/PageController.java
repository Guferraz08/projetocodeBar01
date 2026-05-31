package projetocodebar.projetofaculdadecodebar;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    @GetMapping("/")
    public String home() {
        return "html/index";
    }

    @GetMapping("/admin")
    public String admin(Model model) {


        model.addAttribute("mensagem", "Sistema funcionando corretamente!");

        return "html/admin";
    }

    @GetMapping("/login")
    public String login() {
        return "html/login";
    }

    @GetMapping("/cadastro")
    public String cadastro() {
        return "html/cadastro";
    }

    @GetMapping("/pedido")
    public String pedido() {
        return "html/pedido";
    }


}
