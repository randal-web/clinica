package com.veterinaria.clinica.service;

import com.veterinaria.clinica.model.Dueño;
import com.veterinaria.clinica.repository.IDueñoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DueñoService implements IDueñoService {
    @Autowired
    private IDueñoRepository iDueñoRepository;

    @Override
    public List<Dueño> listarDueños() {
        List<Dueño> listaDueños = iDueñoRepository.findAll();
        return listaDueños;
    }

    @Override
    public void guardarDueño(Dueño dueño) {
        iDueñoRepository.save(dueño);
    }

    @Override
    public void eliminarDueño(Long id) {
        iDueñoRepository.deleteById(id);
    }

    @Override
    public Dueño findDueño(Long id) {
        Dueño dueño = iDueñoRepository.findById(id).orElse(null);
        return dueño;
    }

    @Override
    public void editarDueño(Dueño dueño) {
        iDueñoRepository.save(dueño);
    }
}
