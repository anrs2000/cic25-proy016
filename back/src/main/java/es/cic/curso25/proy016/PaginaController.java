package es.cic.curso25.proy016;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import static org.springframework.web.bind.annotation.RequestMethod.GET;

@Controller
@RequestMapping("/pagina.html")
public class PaginaController {
    @RequestMapping(method = GET)
    public String mostrarPagina(){
        return "pagina";
    }
}
