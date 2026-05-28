package com.veterinaria.clinica.service;

import com.veterinaria.clinica.model.Mascota;
import com.veterinaria.clinica.repository.IMascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MascotaService implements IMascotaService {

    @Autowired
    private IMascotaRepository iMascotaRepository;

    @Override
    public List<Mascota> listarMascotas() {
        return iMascotaRepository.findAll();
    }

    @Override
    public void guardarMascota(Mascota mascota) {
        iMascotaRepository.save(mascota);
    }

    @Override
    public void eliminarMascota(Long id) {
        iMascotaRepository.deleteById(id);
    }

    @Override
    public Mascota findMascota(Long id) {
        return iMascotaRepository.findById(id).orElse(null);
    }

    @Override
    public void editarMascota(Mascota mascota) {
        iMascotaRepository.save(mascota);
    }
}

