package test.dao;

import java.time.LocalDate;

import modelo.dao.DepartamentoDao;
import modelo.dao.DepartamentoDaoImplJpa;
import modelo.dao.EmpleadoDao;
import modelo.dao.EmpleadoDaoImplJpa;
import modelo.dao.PerfilDao;
import modelo.dao.PerfilDaoImplJpa;
import modelo.entities.Empleado;

public class TestEmpleadoDao {
	
	public static EmpleadoDao eDao;
	public static DepartamentoDao dDao;
	public static PerfilDao pDao;
	public static Empleado emp1;;
	
	static {
		eDao = new EmpleadoDaoImplJpa();
		dDao = new DepartamentoDaoImplJpa();
		pDao = new PerfilDaoImplJpa();
		emp1 = new Empleado(122, "Layun Martin", "manu@gmail.com", LocalDate.now(), LocalDate.of(2025, 5, 13), "H", "Manuel", "manu", 25000, dDao.findById(10), pDao.findById(4));
	}

	public static void main(String[] args) {
		
		//buscarTodos();
		//buscarPorId();
		//insertar();
		//borrar();
		//actualizar();
	
		porDepartamento();
		//porGenero();
		//porApellidos();
		//porPerfil();
		//salarioDep();
		//salarioTotal();
	}

	private static void salarioTotal() {
		System.out.println(eDao.salarioTotal());
		
	}

	private static void salarioDep() {
		System.out.println(eDao.salarioTotalPorDepartamento(10));
		
	}

	private static void porPerfil() {
		for (Empleado empleado: eDao.empleadosByIdPerfil(4)) {
			System.out.println(empleado);
		}
	}

	private static void porGenero() {
		for (Empleado empleado: eDao.empleadosByGenero('H')) {
			System.out.println(empleado);
		}
		
	}

	private static void porApellidos() {
		for (Empleado empleado: eDao.empleadosByApellido("Diaz")) {
			System.out.println(empleado.nombreCompleto());
		}
		
	}

	private static void porDepartamento() {
		for (Empleado empleado: eDao.empleadosByDepartamento(10)) {
			System.out.println(empleado);
		}
		
	}

	private static void actualizar() {
		System.out.println(eDao.update(emp1));
		
	}

	private static void borrar() {
		System.out.println(eDao.deletebyId(121));
		
	}

	private static void insertar() {
		Empleado emp1 = new Empleado(200, "Vizuete Mendez", "jorge@gmail.com", LocalDate.now(), LocalDate.of(2025, 5, 13), "H", "Jorge", "vizu", 25000, dDao.findById(10), pDao.findById(4));
		System.out.println(eDao.insert(emp1));
		
	}

	private static void buscarPorId() {
		System.out.println(eDao.findById(100));
		
	}

	private static void buscarTodos() {
		for(Empleado empleado: eDao.findAll()) {
			System.out.println(empleado);
		}
		
	}
	


}
