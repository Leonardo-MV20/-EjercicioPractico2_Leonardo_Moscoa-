package Leo_caso.demo.controllers;

import Leo_caso.demo.domain.Evento;
import Leo_caso.demo.repository.EventoRepository;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/evento")
public class EventoController {

    private final EventoRepository eventoRepository;

    public EventoController(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var eventos = eventoRepository.findAll();
        model.addAttribute("eventos", eventos);
        model.addAttribute("evento", new Evento());
        model.addAttribute("totalEventos", eventos.size());
        return "/evento/listado";
    }

    @PostMapping("/guardar")
    public String guardar(Evento evento) {
        eventoRepository.save(evento);
        return "redirect:/evento/listado";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam("id") Long id) {
        eventoRepository.deleteById(id);
        return "redirect:/evento/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Evento> eventoOpt = eventoRepository.findById(id);
        if (eventoOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Evento no encontrado");
            return "redirect:/evento/listado";
        }
        model.addAttribute("evento", eventoOpt.get());
        return "/evento/modifica";
    }
}
