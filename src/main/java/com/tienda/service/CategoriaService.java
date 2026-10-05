package com.tienda.service;

import com.tienda.model.Categoria;
import com.tienda.repository.CategoriaRepository;
import jakarta.validation.Valid;
import java.io.IOException;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Locale;
import lombok.extern.slf4j.Slf4j;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Slf4j
@Service
@RequiredArgsConstructor
public class CategoriaService {
    
    // Se usa para traer información
    private final CategoriaRepository categoriaRepository;
    private final FirebaseStorageService firebaseStorageService;
    
    @Transactional(readOnly=true)
    public List<Categoria> getCategorias(boolean activo) {
        if (activo) {
            return categoriaRepository.findByActivoTrue();
        } else {
            return categoriaRepository.findAll();
        }
    }
    
    @Transactional(readOnly=true)
    public Optional<Categoria> getCategoria(Integer idCategoria) {
        return categoriaRepository.findById(idCategoria);
    }
    
    @Transactional
    public void save(Categoria categoria, MultipartFile imagenFile) {
        categoria = categoriaRepository.save(categoria);
        if (imagenFile !=  null && !imagenFile.isEmpty()) {
            try {
                String rutaImagen = firebaseStorageService.uploadImage(imagenFile, "categoria", categoria.getIdCategoria());
                categoria.setRutaImagen(rutaImagen);
                categoriaRepository.save(categoria);
            } catch (IOException e) {
                log.warn("No fue posible almacenar la imagen de la categoría {}",
                        categoria.getIdCategoria(), e);
                }
        }
    }
    
    @Transactional
    public void delete(Integer idCategoria) {
        // validamos si el id existe
        if (!categoriaRepository.existsById(idCategoria)) {
            throw new IllegalArgumentException("La categoría con ID " + idCategoria + " no existe");
        }
        
        try {
            categoriaRepository.deleteById(idCategoria);
            categoriaRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("No se puede eliminar la categoría con ID " + idCategoria, e);
        }
        
    }
    
    
    
    
    
}
