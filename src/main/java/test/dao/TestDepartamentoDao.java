package test.dao;

import modelo.dao.DepartamentoDao;
import modelo.dao.DepartamentoDaoImplJpa;
import modelo.entities.Departamento;

public class TestDepartamentoDao {

	private static DepartamentoDao dDao;
	private static Departamento depNuevo;
	private static Departamento depNuevo2;
	
	static {
		dDao = new DepartamentoDaoImplJpa();
		depNuevo = new Departamento(50, "Barcelona", "Logistica");
		depNuevo2 = new Departamento(50, "Málaga", "Ciberseguridad");
	}
	
	public static void main(String[] args) {
		//buscarPorId();
		//buscarTodos();
		//insertar();
		//actualizar();
		borrar();
	}

	private static void borrar() {
		System.out.println(dDao.deletebyId(50));
		
	}

	private static void actualizar() {
		System.out.println(dDao.update(depNuevo2));
		
	}

	private static void insertar() {
		System.out.println(dDao.insert(depNuevo));
		
	}

	private static void buscarTodos() {
		for (Departamento departamento: dDao.findAll()) {
			System.out.println(departamento);
		}
		
	}

	private static void buscarPorId() {
		System.out.println(dDao.findById(10));
		
	}

}
