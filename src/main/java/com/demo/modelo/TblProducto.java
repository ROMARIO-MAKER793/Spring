package com.demo.modelo;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Data
@Entity
@Table(name="tbl_producto")

public class TblProducto {
	
	//declaramos los atributos
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	
	private int idProducto;
	private String nomProducto;
	private double precio;
	private int cantidad;
	private double total;
	private String codBarras;
	private String nroLote;
	
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(iso=ISO.DATE)
	private Date fechaVenci;
	
	
	

	public TblProducto() {
		//super();
	}
	
	
	
	
	public TblProducto(int idProducto, String nomProducto, double precio, int cantidad, double total, String codBarras,
			String nroLote, Date fechaVenci) {
		//super();
		this.idProducto = idProducto;
		this.nomProducto = nomProducto;
		this.precio = precio;
		this.cantidad = cantidad;
		this.total = total;
		this.codBarras = codBarras;
		this.nroLote = nroLote;
		this.fechaVenci = fechaVenci;
	}




	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public String getNomProducto() {
		return nomProducto;
	}

	public void setNomProducto(String nomProducto) {
		this.nomProducto = nomProducto;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public String getCodBarras() {
		return codBarras;
	}

	public void setCodBarras(String codBarras) {
		this.codBarras = codBarras;
	}

	public String getNroLote() {
		return nroLote;
	}

	public void setNroLote(String nroLote) {
		this.nroLote = nroLote;
	}

	public Date getFechaVenci() {
		return fechaVenci;
	}

	public void setFechaVenci(Date fechaVenci) {
		this.fechaVenci = fechaVenci;
	}
	
	

}//Fin de la clase
