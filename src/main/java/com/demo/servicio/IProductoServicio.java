package com.demo.servicio;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.demo.modelo.TblProducto;

public interface IProductoServicio extends CrudRepository<TblProducto, Integer>{
	
	List<TblProducto> listadosProductos();
	void registrarProducto(TblProducto tblproducto);
	void eliminarProducto(TblProducto tblProducto);
	TblProducto BuscarPorId(Integer id);
}// Fin de la interfaz
