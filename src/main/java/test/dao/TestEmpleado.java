package test.dao;

import java.time.LocalDate;

import modelo.dao.DepartamentoDaoImplJpa;
import modelo.dao.PerfilDaoImplJpa;
import modelo.entities.Empleado;

public class TestEmpleado {
	
	private static Empleado emp1;
	private static DepartamentoDaoImplJpa dep;
	private static PerfilDaoImplJpa perf;
	
	static {
		dep = new DepartamentoDaoImplJpa();
		perf = new PerfilDaoImplJpa();
		emp1 = new Empleado(200, "Barrios Martinez", "luis@gmail.com", LocalDate.now(), LocalDate.of(2002, 3, 15), "H", "Luis", "luis", 24000, dep.findById(10), perf.findById(4));
	}

	public static void main(String[] args) {	
		System.out.println(emp1.literalGenero());
		System.out.println(emp1.nombreCompleto());
		System.out.println(emp1.salarioMensual(12));
	}

}
