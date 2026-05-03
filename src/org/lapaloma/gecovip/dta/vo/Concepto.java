package org.lapaloma.gecovip.dta.vo;

import java.util.List;

public class Concepto {
	
	private int identificador;
	private String nombre;
	private String descripcion;
	private List<Gasto> listaGastos;
	
	public List<Gasto> getListaGastos() {
		return listaGastos;
	}
	public void setListaGastos(List<Gasto> listaGastos) {
		this.listaGastos = listaGastos;
	}
	public int getIdentificador() {
		return identificador;
	}
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}
