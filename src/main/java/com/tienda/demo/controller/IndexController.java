/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.tienda.demo.controller;

import com.tienda.demo.service.CategoriaService;
import com.tienda.demo.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class IndexController {

    private final CategoriaService categoriaService;
    private final ProductoService productoService;
    
    @GetMapping("/")
    public String cargarPaginaInicio(Model model) {
        var categorias = categoriaService.getCategorias(true);
        model.addAttribute("categorias", categorias);
        var productos = productoService.getProductos(true);
        model.addAttribute("productos", productos);
        return "index";
    }
    
     @GetMapping("/consultas/{idCategoria}")
     public String listado(@PathVariable("idCategoria")Integer idCategoria, Model model){
         model.addAttribute("idCategoriaActual", idCategoria);
         var categoriaOptional = categoriaService.getCategoria(idCategoria);
         if(categoriaOptional.isEmpty()){
             model.addAttribute("productos", java.util.Collections.emptyList());
         } else{
             var categoria = categoriaOptional.get();
             var productos = categoria.getProductos();
              model.addAttribute("productos", productos);
         }
         var categorias = categoriaService.getCategorias(true);
          model.addAttribute("categorias", categorias);
          return "index";
     }
}
