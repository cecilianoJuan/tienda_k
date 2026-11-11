package com.tienda.controller;

import com.tienda.service.CategoriaService;
import com.tienda.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/consultas")
public class ConsultaController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    // http://localhost/consultas/{id}
    @GetMapping("/{idCategoria}")
    public String listado(@PathVariable("idCategoria") Integer idCategoria, Model model) {
        model.addAttribute("idCategoriaActual", idCategoria);
        var categoriaOptional = categoriaService.getCategoria(idCategoria);

        if (categoriaOptional.isEmpty()) {
            // no existe la categoria... no hay productos asociados a esa categoría
            model.addAttribute("productos", java.util.Collections.EMPTY_LIST);
        } else {
            var productos = categoriaOptional.get().getProductos();
            model.addAttribute("productos", productos);
        }

        var categorias = categoriaService.getCategorias(true);
        model.addAttribute("categorias", categorias);
        return "index";
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var productos = productoService.getProductos(false);
        model.addAttribute("productos", productos);
        return "consultas/listado";
    }
    
    // http://localhost/consultas/consultaDerivada    
    @PostMapping("/consultaDerivada")
    public String consultaDerivada(
            @RequestParam() double precioInf, 
            @RequestParam() double precioSup, 
            Model model) {
        var productos = productoService.consultaDerivada(precioInf, precioSup);
        model.addAttribute("productos", productos);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);
        return "consultas/listado";
    }
    
    // http://localhost/consultas/consultaJPQL   
    @PostMapping("/consultaJPQL")
    public String consultaJPQL(
            @RequestParam() double precioInf, 
            @RequestParam() double precioSup, 
            Model model) {
        var productos = productoService.consultaJPQL(precioInf, precioSup);
        model.addAttribute("productos", productos);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);
        return "consultas/listado";
    }
    
    // http://localhost/consultas/consultaSQL
    @PostMapping("/consultaSQL")
    public String consultaSQL(
            @RequestParam() double precioInf, 
            @RequestParam() double precioSup, 
            Model model) {
        var productos = productoService.consultaSQL(precioInf, precioSup);
        model.addAttribute("productos", productos);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);
        return "consultas/listado";
    }
    
    // Práctica #2: http://localhost/consultas/consultaPractica
    @PostMapping("/consultaPractica")
    public String consultaPractica(
            @RequestParam int existenciasInf, 
            @RequestParam int existenciasSup, 
            Model model) {
        var productos = productoService.consultaExistencias(existenciasInf, existenciasSup);
        model.addAttribute("productos", productos);
        model.addAttribute("existenciasInf", existenciasInf);
        model.addAttribute("existenciasSup", existenciasSup);
        return "consultas/listado";
    }

}
