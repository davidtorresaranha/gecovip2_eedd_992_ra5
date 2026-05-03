package org.lapaloma.gecovip.dta.vo;

import java.util.Date;

public class Ingreso {
	
	private int identificador;
	private String cantidad;
	private Date fechaIngreso;
	private Date fechaCreacion;
	private Date fechaModificacion;
	private Patrocinador patrocinador;
	private ProyectoInstitutoCurso proyectoInstitutoCurso;
	
	public int getIdentificador() {
		return identificador;
	}
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public String getCantidad() {
		return cantidad;
	}
	public void setCantidad(String cantidad) {
		this.cantidad = cantidad;
	}
	public Date getFechaIngreso() {
		return fechaIngreso;
	}
	public void setFechaIngreso(Date fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
	public Date getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	public Date getFechaModificacion() {
		return fechaModificacion;
	}
	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}
	public Patrocinador getPatrocinador() {
		return patrocinador;
	}
	public void setPatrocinador(Patrocinador patrocinador) {
		this.patrocinador = patrocinador;
	}
	public ProyectoInstitutoCurso getProyectoInstitutoCurso() {
		return proyectoInstitutoCurso;
	}
	public void setProyectoInstitutoCurso(ProyectoInstitutoCurso proyectoInstitutoCurso) {
		this.proyectoInstitutoCurso = proyectoInstitutoCurso;
	}

}
