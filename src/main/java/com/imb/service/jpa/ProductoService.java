package com.imb.service.jpa;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.imb.entity.Producto;
import com.imb.repository.ProductoRepository;
import com.imb.service.IProductoService;

@Service
public class ProductoService implements IProductoService {
	
	@Autowired
	private ProductoRepository repo;
	

	@Override
	public List<Producto> MostrarTodos() {
		return repo.findAll();
	}
		
	@Override 
	public void crearNuevo (Producto producto) {
		repo.save(producto);
	}
	
	@Override
	public void eliminarProducto (Integer id) {
		
		if (!repo.existsById(id)) {
			throw new RuntimeException ("Producto no encontrado");
		}
		repo.deleteById(id);
		
	}
	
	@Override
	public Producto actualizarProducto(Integer id, Producto nuevo) {

	    Producto existente = repo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

	    existente.setNombre(nuevo.getNombre());
	    existente.setPrecio(nuevo.getPrecio());
	    existente.setDisponible(nuevo.isDisponible());

	    return repo.save(existente);
	}
	
	@Override
	public Producto actualizarParcial(Integer id, Producto producto) {

	    Producto existente = repo.findById(id)
	        .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

	    if (producto.getNombre() != null) {
	        existente.setNombre(producto.getNombre());
	    }

	    if (producto.getPrecio() != 0) {
	        existente.setPrecio(producto.getPrecio());
	    }

	    existente.setDisponible(producto.isDisponible());

	    return repo.save(existente);
	}
	@Override
	public Producto buscarPorId(Integer id) {
	    return repo.findById(id)
	        .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
	}
	
	
		
	
}
