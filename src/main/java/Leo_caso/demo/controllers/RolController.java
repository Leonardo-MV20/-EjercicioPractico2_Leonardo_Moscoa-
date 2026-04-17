package Leo_caso.demo.controllers;

import Leo_caso.demo.domain.Rol;
import Leo_caso.demo.repository.RolRepository;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/rol")
public class RolController {

    private final RolRepository rolRepository;

    public RolController(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var roles = rolRepository.findAll();
        model.addAttribute("roles", roles);
        model.addAttribute("rol", new Rol());
        model.addAttribute("totalRoles", roles.size());
        return "/rol/listado";
    }

    @PostMapping("/guardar")
    public String guardar(Rol rol) {
        rolRepository.save(rol);
        return "redirect:/rol/listado";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam("id") Long id) {
        rolRepository.deleteById(id);
        return "redirect:/rol/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Rol> rolOpt = rolRepository.findById(id);
        if (rolOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Rol no encontrado");
            return "redirect:/rol/listado";
        }
        model.addAttribute("rol", rolOpt.get());
        return "/rol/modifica";
    }
}
