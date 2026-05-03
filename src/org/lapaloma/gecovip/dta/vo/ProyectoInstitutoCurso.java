package org.lapaloma.gecovip.dta.vo;

import java.util.List;

public class ProyectoInstitutoCurso {
	
	private Proyecto proyecto;
	private CursoAcademico cursoAcademico;
	private List<Gasto> listaGastos;
	private List<Ingreso> listaIngresos;
	
	public List<Gasto> getListaGastos() {
		return listaGastos;
	}
	public void setListaGastos(List<Gasto> listaGastos) {
		this.listaGastos = listaGastos;
	}
	public List<Ingreso> getListaIngresos() {
		return listaIngresos;
	}
	public void setListaIngresos(List<Ingreso> listaIngresos) {
		this.listaIngresos = listaIngresos;
	}
	public Proyecto getProyecto() {
		return proyecto;
	}
	public void setProyecto(Proyecto proyecto) {
		this.proyecto = proyecto;
	}
	public CursoAcademico getCursoAcademico() {
		return cursoAcademico;
	}
	public void setCursoAcademico(CursoAcademico cursoAcademico) {
		this.cursoAcademico = cursoAcademico;
	}

}
