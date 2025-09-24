package com.tunombre.controladores;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class ControladorPeliculas {
    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");    
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");        
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");    
        listaPeliculas.put("Big Hero 6", "Don Hall");    
    }

    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas() {
        return listaPeliculas.entrySet().stream()
                .map(e -> e.getKey() + " - " + e.getValue())
                .collect(Collectors.joining("<br>"));
    }

    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable String nombre) {
        String director = listaPeliculas.get(nombre);
        if (director != null) {
            return nombre + " - " + director;
        } else {
            return "La película no se encuentra en nuestra lista.";
        }
    }

    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable String nombre) {
        String peliculas = listaPeliculas.entrySet().stream()
                .filter(e -> e.getValue().equalsIgnoreCase(nombre))
                .map(Map.Entry::getKey)
                .collect(Collectors.joining(", "));
        if (!peliculas.isEmpty()) {
            return "Películas dirigidas por " + nombre + ": " + peliculas;
        } else {
            return "No contamos con películas con ese director en nuestra lista.";
        }
    }
}
