package com.veterinaria.clinica.controller;

import com.veterinaria.clinica.model.Mascota;
import com.veterinaria.clinica.service.IMascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MascotaController {

    @Autowired
    private IMascotaService mascotaService;

    @GetMapping("/mascotas/traer")
    public List<Mascota> getMascotas() {
        return mascotaService.listarMascotas();
    }

    @GetMapping("/mascotas/traer/{id}")
    public Mascota traerMascota(@PathVariable Long id) {
        return mascotaService.findMascota(id);
    }

    @PostMapping("/mascotas/crear")
    public String guardarMascota(@RequestBody Mascota mascota) {
        mascotaService.guardarMascota(mascota);
        return "La mascota se ha creado correctamente";
    }

    @PutMapping("/mascotas/editar")
    public Mascota editarMascota(@RequestBody Mascota mascota) {
        mascotaService.editarMascota(mascota);
        return mascotaService.findMascota(mascota.getId_mascota());
    }

    @DeleteMapping("/mascotas/eliminar/{id}")
    public String eliminarMascota(@PathVariable Long id) {
        mascotaService.eliminarMascota(id);
        return "La mascota se ha eliminado correctamente";
    }
}

