package com.imb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.imb.entity.Producto;
import com.imb.service.IProductoService;

//localhost:8080/api/V1/productos

@RestController
@RequestMapping("/api/V1")
public class ProductoController {
	
	@Autowired
	private IProductoService service;
	
	@GetMapping("/productos")
	public List<Producto> verTodos() {
		return service.MostrarTodos();
		
	}
	
	@GetMapping("/productos/{id}")
	public Producto buscarPorId(@PathVariable Integer id) {
	    return service.buscarPorId(id);
	}
	
	@PostMapping("/productos")
	public Producto crear (@RequestBody Producto producto){
		service.crearNuevo(producto);
		return producto;
	} 
	
	@DeleteMapping("/productos/{id}")
	public void eliminar(@PathVariable Integer id) {
	    service.eliminarProducto(id);
	}
	
	@PutMapping("/productos/{id}")
	public ResponseEntity<Producto> actualizarProducto(
	        @PathVariable Integer id,
	        @RequestBody Producto producto) {

	    Producto actualizado = service.actualizarProducto(id, producto);
	    return ResponseEntity.ok(actualizado);
	}
	
	@PatchMapping("productos/{id}")
	public Producto actualizarParcial(
	        @PathVariable Integer id,
	        @RequestBody Producto producto) {

	    return service.actualizarParcial(id, producto);
	}
	@RequestMapping(value = "/productos/{id}", method = RequestMethod.HEAD)
	public ResponseEntity<Void> verificarExistencia(@PathVariable Integer id) {

	    service.buscarPorId(id);

	    return ResponseEntity.ok().build();
	}
	
	@RequestMapping(value = "/productos/{id}", method = RequestMethod.OPTIONS)
	public ResponseEntity<Void> opcionesProducto() {

	    return ResponseEntity.ok()
	            .header("Allow", "GET, PUT, PATCH, DELETE, OPTIONS")
	            .build();
	}
	
	@RequestMapping(value = "/productos", method = RequestMethod.OPTIONS)
	public ResponseEntity<Void> opcionesProductos() {

	    return ResponseEntity.ok()
	            .header("Allow", "GET, POST, OPTIONS")
	            .build();
	}
		

}




