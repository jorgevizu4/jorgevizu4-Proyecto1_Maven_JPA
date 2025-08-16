package test.dao;

import modelo.dao.PerfilDao;
import modelo.dao.PerfilDaoImplJpa;
import modelo.entities.Perfil;

public class TestPerfilDao {

	private static PerfilDao pDao;
	private static Perfil perfilNuevo;
	private static Perfil perfilNuevo2;
	
	static {
		pDao = new PerfilDaoImplJpa();
		perfilNuevo = new Perfil(5,"Perfil Nuevo", 125.00);
		perfilNuevo2 = new Perfil(5,"Perfil Nuevo 2", 157.00);
	}
	
	public static void main(String[] args) {
		
		//buscarPorId();
		//buscarTodos();
		//insertar();
		//actualizar();
		borrar();

	}

	private static void borrar() {
		System.out.println(pDao.deletebyId(5));
	}

	private static void actualizar() {
		System.out.println(pDao.update(perfilNuevo2));
		
	}

	private static void insertar() {
		System.out.println(pDao.insert(perfilNuevo));	
	}

	private static void buscarTodos() {
		for (Perfil perfil: pDao.findAll()) {
			System.out.println(perfil);
		}
		
	}

	private static void buscarPorId() {
		
		System.out.println(pDao.findById(4));
		
	}

}
