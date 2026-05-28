package com.veterinaria.clinica.service;

import com.veterinaria.clinica.model.Dueño;

import java.util.List;

public interface IDueñoService {
    public List<Dueño> listarDueños();
    public void guardarDueño(Dueño dueño);
    public void eliminarDueño(Long id);
    public Dueño findDueño(Long id);
    public void editarDueño(Dueño dueño);
}
