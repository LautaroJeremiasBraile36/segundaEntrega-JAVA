package com.miAppJava.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.miAppJava.interfaces.CRUDInterface;
import com.miAppJava.models.ObraSocial;

import com.miAppJava.repositories.ObraSocialRepository;

@Service
public class ObraSocialService implements CRUDInterface<ObraSocial, Long> {

	@Autowired
	private ObraSocialRepository repo;
	
	@Override
    public List<ObraSocial> findAll() {
        return repo.findAll();
    }

    @Override
    public ObraSocial findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Obra social no encontrada!"));
    }

    @Override
    public ObraSocial save(ObraSocial nuevaObra) {
        return repo.save(nuevaObra);
    }

    @Override
    public ObraSocial update(Long id, ObraSocial obraActualizada) {
        ObraSocial obra = findById(id);

        if (obraActualizada.getNombre() != null && !obraActualizada.getNombre().isEmpty()) {
            obra.setNombre(obraActualizada.getNombre());
        }

        return repo.save(obra);
    }

    @Override
    public void deleteById(Long id) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException("Obra social no encontrada!");
        }
        repo.deleteById(id);
    }
}
