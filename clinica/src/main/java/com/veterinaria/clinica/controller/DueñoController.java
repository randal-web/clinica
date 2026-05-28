package com.veterinaria.clinica.controller;

import com.veterinaria.clinica.model.Dueño;
import com.veterinaria.clinica.service.IDueñoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DueñoController {

    @Autowired
    private IDueñoService dueñoService;

    @GetMapping("/dueños/traer")
    public List<Dueño> getDueños(){
        return dueñoService.listarDueños();
    }

    @PostMapping("/dueños/crear")
    public String guardarDueño(@RequestBody Dueño dueño){
        dueñoService.guardarDueño(dueño);
        return "El dueño se ha creado correctamente";
    }

    @DeleteMapping("/dueños/eliminar/{id}")
    public String eliminarDUeño(@PathVariable Long id){
        dueñoService.eliminarDueño(id);
        return "El dueño se ha eliminado correctamente";
    }

    @GetMapping("/dueños/traer/{id}")
    public Dueño traerDueño(@PathVariable Long id){
        return dueñoService.findDueño(id);
    }

    @PutMapping("/dueños/editar")
    public Dueño editarDueño(@RequestBody Dueño dueño){
        dueñoService.editarDueño(dueño);
        return dueñoService.findDueño(dueño.getId_dueño());
    }
}
