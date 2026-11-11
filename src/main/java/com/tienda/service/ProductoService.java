package com.tienda.service;

import com.tienda.model.Producto;
import com.tienda.repository.ProductoRepository;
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
public class ProductoService {
    
    // Se usa para traer información
    private final ProductoRepository productoRepository;
    private final FirebaseStorageService firebaseStorageService;
    
    @Transactional(readOnly=true)
    public List<Producto> getProductos(boolean activo) {
        if (activo) {
            return productoRepository.findByActivoTrue();
        } else {
            return productoRepository.findAll();
        }
    }
    
    @Transactional(readOnly=true)
    public Optional<Producto> getProducto(Integer idProducto) {
        return productoRepository.findById(idProducto);
    }
    
    @Transactional
    public void save(Producto producto, MultipartFile imagenFile) {
        producto = productoRepository.save(producto);
        if (imagenFile !=  null && !imagenFile.isEmpty()) {
            try {
                String rutaImagen = firebaseStorageService.uploadImage(imagenFile, "producto", producto.getIdProducto());
                producto.setRutaImagen(rutaImagen);
                productoRepository.save(producto);
            } catch (IOException e) {
                log.warn("No fue posible almacenar la imagen de la categoría {}",
                        producto.getIdProducto(), e);
                }
        }
    }
    
    @Transactional
    public void delete(Integer idProducto) {
        // validamos si el id existe
        if (!productoRepository.existsById(idProducto)) {
            throw new IllegalArgumentException("La categoría con ID " + idProducto + " no existe");
        }
        
        try {
            productoRepository.deleteById(idProducto);
            productoRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("No se puede eliminar la categoría con ID " + idProducto, e);
        }
        
    }
    
    // Se llama al método del repositorio para consultas derivadas
    @Transactional(readOnly=true)
    public List<Producto> consultaDerivada(double precioInf, double precioSup) {
        return productoRepository.findByPrecioBetweenOrderByPrecioAsc(precioInf, precioSup);
    }
    
    // Se llama al método del repositorio para consultas derivadas
    @Transactional(readOnly=true)
    public List<Producto> consultaJPQL(double precioInf, double precioSup) {
        return productoRepository.consultaJPQL(precioInf, precioSup);
    }
    
    // Se llama al método del repositorio para consultas SQL
    @Transactional(readOnly=true)
    public List<Producto> consultaSQL(double precioInf, double precioSup) {
        return productoRepository.consultaSQL(precioInf, precioSup);
    }
    
    
    // Práctica #2:
    @Transactional(readOnly = true)
    public List<Producto> consultaExistencias(int existenciasInf, int existenciasSup) {
        return productoRepository.consultaExistenciasJPQL(existenciasInf, existenciasSup);
    }
    
}
