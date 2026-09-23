package com.tienda.service;

import com.tienda.model.Categoria;
import com.tienda.repository.CategoriaRepository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    
    // Se usa para traer información
    private final CategoriaRepository categoriaRepository;
    
    @Transactional(readOnly=true)
    public List<Categoria> getCategorias(boolean activo) {
        if (activo) {
            return categoriaRepository.findByActivoTrue();
        } else {
            return categoriaRepository.findAll();
        }
    }
    
}
