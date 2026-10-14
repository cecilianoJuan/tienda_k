package com.tienda.controller;

import com.tienda.service.CategoriaService;
import com.tienda.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class IndexController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    // http://localhost/
    @GetMapping("/")
    public String listado(Model model) {
        var productos = productoService.getProductos(true);
        model.addAttribute("productos", productos);
        var categorias = categoriaService.getCategorias(true);
        model.addAttribute("categorias", categorias);
        return "index";
    }
    
    // http://localhost/consultas/{id}
    @GetMapping("/consultas/{idCategoria}")
    public String listado(@PathVariable("idCategoria") Integer idCategoria, Model model) {
        model.addAttribute("idCategoriaActual", idCategoria);
        var categoriaOptional = categoriaService.getCategoria(idCategoria);
        
        if (categoriaOptional.isEmpty()) {
            // no existe la categoria... no hay productos asociados a esa categoría
            model.addAttribute("productos",java.util.Collections.EMPTY_LIST);
        } else {
            var productos = categoriaOptional.get().getProductos();
            model.addAttribute("productos", productos);
        }
             
        var categorias = categoriaService.getCategorias(true);
        model.addAttribute("categorias", categorias);
        return "index";
    }

    

}
