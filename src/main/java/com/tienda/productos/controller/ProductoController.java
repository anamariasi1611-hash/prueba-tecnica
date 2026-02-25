package com.tienda.productos.controller;

import com.tienda.productos.model.Producto;
import com.tienda.productos.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/productos")
@CrossOrigin(origins = "*")
public class ProductoController {
    @Autowired
    private ProductoService productoService;

    //Para crear el producto
    @PostMapping
    public Producto guardar(@RequestBody Producto producto) {
        return productoService.guardar(producto);
    }

    //Para listar todos
    @GetMapping
    public List<Producto> listar() {
        return productoService.listar();
    }

    @GetMapping
    public List<Producto> listar2() {
        return productoService.listar();
    }

    // Para buscar con el id
    @GetMapping("/{id}")
    public Producto buscarPorId(@PathVariable Long id) {
        return productoService.buscarPorID(id);
    }

    //Para actualizar
    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id, @RequestBody Producto producto){
        return productoService.actualizar(id, producto);
    }

    //Para eliminar
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
    }
}

