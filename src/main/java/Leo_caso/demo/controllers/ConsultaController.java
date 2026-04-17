package Leo_caso.demo.controllers;

import Leo_caso.demo.service.EventoService;
import Leo_caso.demo.service.UsuarioService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    private final EventoService eventoService;
    private final UsuarioService usuarioService;

    public ConsultaController(EventoService eventoService, UsuarioService usuarioService) {
        this.eventoService = eventoService;
        this.usuarioService = usuarioService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("eventos", eventoService.getEventos());
        model.addAttribute("usuarios", null);
        model.addAttribute("totalActivos", eventoService.contarActivos());
        return "/consultas/listado";
    }

    @PostMapping("/eventoEstado")
    public String eventoEstado(@RequestParam Boolean activo, Model model) {
        var lista = eventoService.consultaPorEstado(activo);
        model.addAttribute("eventos", lista);
        model.addAttribute("usuarios", null);
        model.addAttribute("activo", activo);
        model.addAttribute("totalActivos", eventoService.contarActivos());
        return "/consultas/listado";
    }

    @PostMapping("/eventoFechas")
    public String eventoFechas(@RequestParam String fechaInicio,
                               @RequestParam String fechaFin,
                               Model model) throws ParseException {
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        Date inicio = formato.parse(fechaInicio);
        Date fin = formato.parse(fechaFin);

        var lista = eventoService.consultaPorFechas(inicio, fin);
        model.addAttribute("eventos", lista);
        model.addAttribute("usuarios", null);
        model.addAttribute("fechaInicio", fechaInicio);
        model.addAttribute("fechaFin", fechaFin);
        model.addAttribute("totalActivos", eventoService.contarActivos());
        return "/consultas/listado";
    }

    @PostMapping("/eventoNombre")
    public String eventoNombre(@RequestParam String nombre, Model model) {
        var lista = eventoService.consultaPorNombre(nombre);
        model.addAttribute("eventos", lista);
        model.addAttribute("usuarios", null);
        model.addAttribute("nombre", nombre);
        model.addAttribute("totalActivos", eventoService.contarActivos());
        return "/consultas/listado";
    }

    @PostMapping("/usuarioRol")
    public String usuarioRol(@RequestParam String rol, Model model) {
        var lista = usuarioService.consultaPorRol(rol);
        model.addAttribute("usuarios", lista);
        model.addAttribute("eventos", null);
        model.addAttribute("rol", rol);
        model.addAttribute("totalActivos", eventoService.contarActivos());
        return "/consultas/listado";
    }
}