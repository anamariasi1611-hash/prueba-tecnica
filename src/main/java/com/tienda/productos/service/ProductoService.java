package com.tienda.productos.service;

import com.tienda.productos.model.Producto;
import com.tienda.productos.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public Producto guardar(Producto producto){
        return repository.save(producto);
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto buscarPorID(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Producto actualizar (Long id, Producto productoActualizado) {
        Producto producto = repository.findById(id).orElse(null);

        if (producto != null) {
            producto.setNombre(productoActualizado.getNombre());
            producto.setDescripcion(productoActualizado.getDescripcion());
            producto.setPrecio(productoActualizado.getPrecio());
            producto.setCantidad(productoActualizado.getCantidad());

            return repository.save(producto);
        }

        return null;
    }

    public void eliminar(Long id){
        repository.deleteById(id);
    }

  /*  public Producto buscarMenosConsonantes() {
        List<Producto> productos = productoRepository.findAll();

        if(productos.isEmpty()) {
            return null;
        }
        Producto menor = productos.get(0);

        for (Producto p : productos) {
            if (contarConsonantes(p.getNombre())) < (contarConsonantes(menor.getNombre())) {
                menor = p;
            }
        }
        return menor;
    }

    private int contarConsonantes(String texto) {
        texto = texto.toLowerCase();

    }  */
}
