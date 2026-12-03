
package es.daw.simpsons_spring.controller;

import es.daw.simpsons_spring.dto.FiltroPersonajesDto;
import es.daw.simpsons_spring.model.Personaje;
import es.daw.simpsons_spring.service.PersonajeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/personajes")
public class PersonajeController {

    private final PersonajeService personajeServicio;

    // Cargar lugares disponibles
    @ModelAttribute("lugares")
    public List<String> cargarLugares() {
        return personajeServicio.lugaresDisponibles();
    }

    // Cargar ocupaciones disponibles
    @ModelAttribute("ocupaciones")
    public List<String> cargarOcupaciones() {
        return personajeServicio.ocupacionesDisponibles();
    }

    // Página principal
    @GetMapping("/")
    public String inicio() {
        return "redirect:/personajes";
    }

    // Mostrar formulario y personajes
    @GetMapping({"", "/"})
    public String mostrarPersonajes(
            @Valid @ModelAttribute("filtro") FiltroPersonajesDto filtro,
            BindingResult bindingResult,
            Model model) {

        model.addAttribute("hayErrores", bindingResult.hasErrors());

        if (bindingResult.hasErrors()) {
            return "personajes";
        }

        List<Personaje> personajes = personajeServicio.buscar(
                filtro.getLugar(),
                filtro.getEdadMax(),
                filtro.getOcupacion(),
                filtro.getOrdenarPor(),
                filtro.isDescendente(),
                filtro.getLimite(),
                filtro.isSoloFamilia()
        );

        model.addAttribute("personajes", personajes);
        model.addAttribute("numeroResultados", personajes.size());

        return "personajes";
    }
}

