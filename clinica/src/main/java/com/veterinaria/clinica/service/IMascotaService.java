package com.veterinaria.clinica.service;

import com.veterinaria.clinica.model.Mascota;

import java.util.List;

public interface IMascotaService {
    public List<Mascota> listarMascotas();
    public void guardarMascota(Mascota mascota);
    public void eliminarMascota(Long id);
    public Mascota findMascota(Long id);
    public void editarMascota(Mascota mascota);
}

