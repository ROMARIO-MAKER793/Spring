package com.demo.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.demo.modelo.TblProducto;
import com.demo.repositorio.IProductoRepositorio;

public class ProductoServicioImp implements IProductoServicio {
	
	
	@Autowired //Para aplicar la inyeccion de dependencia
	private IProductoRepositorio iproductoservicio;
	
	@Override
	public List<TblProducto> listadosProductos() {
		
	
		return (List<TblProducto>) iproductoservicio.findAll();
	}

	@Override
	public void registrarProducto(TblProducto tblproducto) {
		
		iproductoservicio.save(tblproducto);
	}

	@Override
	public void eliminarProducto(TblProducto tblProducto) {
		
		iproductoservicio.delete(tblProducto);
	}

	@Override
	public TblProducto BuscarPorId(Integer id) {
		
	return	iproductoservicio.findById(id).orElse(null);
		
	}

}
