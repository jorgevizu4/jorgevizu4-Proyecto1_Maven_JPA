package modelo.dao;

import java.util.List;

import modelo.entities.Empleado;

public interface EmpleadoDao extends ICrudGenerico<Empleado, Integer>{

	List<Empleado> empleadosByDepartamento(int idDepar);
	List<Empleado> empleadosByGenero(char genero);
	List<Empleado> empleadosByApellido(String subcadena);
	List<Empleado> empleadosByIdPerfil(int idPerfil);
	double salarioTotal();
	double salarioTotalPorDepartamento(int idDepar);
}
