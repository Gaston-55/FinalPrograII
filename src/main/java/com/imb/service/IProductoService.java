package com.imb.service;

import java.util.List;

import com.imb.entity.Producto;

public interface IProductoService {
	List<Producto> MostrarTodos();
	void crearNuevo (Producto producto);
	void eliminarProducto (Integer id); 
	Producto actualizarProducto (Integer id, Producto producto);
	Producto actualizarParcial (Integer id, Producto producto);
	Producto buscarPorId(Integer id);
	
}
