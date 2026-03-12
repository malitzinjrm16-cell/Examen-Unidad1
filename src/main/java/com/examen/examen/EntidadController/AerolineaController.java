package com.examen.examen.EntidadController;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@Controller
@RequestMapping("/aerolineas")
public class AerolineaController {

    // Lista en memoria para cumplir con la restricción de "sin repositorios"
    private static List<Map<String, Object>> lista = new ArrayList<>();

    // Bloque estático para precargar los 10 registros mínimos requeridos
    static {
        String[] nombres = {"Aeroméxico", "Iberia", "Lufthansa", "Avianca", "LATAM", "Copa", "American", "Air France", "British", "Qantas"};
        String[] paises = {"México", "España", "Alemania", "Colombia", "Chile", "Panamá", "EE.UU.", "Francia", "Reino Unido", "Australia"};
        for (int i = 0; i < 10; i++) {
            Map<String, Object> a = new HashMap<>();
            a.put("id", i + 1);
            a.put("nombre", nombres[i]);
            a.put("pais", paises[i]);
            a.put("fundacion", 1920 + (i * 5));
            lista.add(a);
        }
    }

    @GetMapping // Ruta: /aerolineas
    public String listar(Model model) {
        model.addAttribute("aerolineas", lista);
        return "lista";
    }

    @GetMapping("/nuevo") // Ruta: /aerolineas/nuevo
    public String crear() { return "crear"; }

    @PostMapping("/guardar")
    public String guardar(@RequestParam int id, @RequestParam String nombre, @RequestParam String pais, @RequestParam int fundacion) {
        Map<String, Object> nueva = new HashMap<>();
        nueva.put("id", id);
        nueva.put("nombre", nombre);
        nueva.put("pais", pais);
        nueva.put("fundacion", fundacion);
        lista.add(nueva);
        return "redirect:/aerolineas";
    }

    @GetMapping("/editar/{id}") // Ruta: /aerolineas/editar/{id}
    public String editar(@PathVariable int id, Model model) {
        Map<String, Object> registro = lista.stream().filter(a -> a.get("id").equals(id)).findFirst().orElse(null);
        model.addAttribute("aerolinea", registro);
        return "editar";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam int id, @RequestParam String nombre, @RequestParam String pais, @RequestParam int fundacion) {
        lista.removeIf(a -> a.get("id").equals(id));
        guardar(id, nombre, pais, fundacion);
        return "redirect:/aerolineas";
    }

    @GetMapping("/eliminar/{id}") // Ruta: /aerolineas/eliminar/{id}
    public String eliminar(@PathVariable int id, Model model) {
        Map<String, Object> registro = lista.stream().filter(a -> a.get("id").equals(id)).findFirst().orElse(null);
        model.addAttribute("aerolinea", registro);
        return "eliminar";
    }

    @PostMapping("/borrar")
    public String borrar(@RequestParam int id) {
        lista.removeIf(a -> a.get("id").equals(id));
        return "redirect:/aerolineas";
    }
}
