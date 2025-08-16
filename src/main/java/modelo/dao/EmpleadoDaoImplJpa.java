package modelo.dao;

import java.util.List;

import modelo.entities.Empleado;

public class EmpleadoDaoImplJpa extends AbsConexionJpa implements EmpleadoDao {
	
	public EmpleadoDaoImplJpa(){
		super();
	}

	@Override
	public Empleado findById(Integer atributoPk) {
		// TODO Auto-generated method stub
		return em.find(Empleado.class, atributoPk);
	}

	@Override
	public int insert(Empleado refEntidad) {
		filas = 0;
		try {
			tx.begin();
				em.persist(refEntidad);
			tx.commit();
			filas = 1;
		}  catch (Exception e) {
			e.printStackTrace();
			filas = 0;
		}
		return filas;
	}

	@Override
	public int update(Empleado atributoPK) {
		filas = 0;
		try {
			tx.begin();
				em.merge(atributoPK);
			tx.commit();
			filas = 1;
		} catch (Exception e) {
			e.printStackTrace();
			filas = 0;
		}
		return filas;
	}

	@Override
	public int deletebyId(Integer atributoPk) {
		filas = 0;
		Empleado emp = null;
		try {
			emp = findById(atributoPk);
			if (emp != null) {
				tx.begin();
					em.remove(emp);
				tx.commit();
				filas = 1;
			} else {
				filas = 0;
			}
		} catch (Exception e) {
			e.printStackTrace();
			filas = -1;
		}
		return filas;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Empleado> findAll() {
		jpql = "from Empleado e";
		query = em.createQuery(jpql);
		return query.getResultList();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Empleado> empleadosByDepartamento(int idDepar) {
		jpql = "from Empleado e where e.departamento.idDepar= :dep";
		query = em.createQuery(jpql);
		query.setParameter("dep", idDepar);
		return query.getResultList();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Empleado> empleadosByGenero(char genero) {
		jpql = "from Empleado e where e.genero = :sexo";
		query = em.createQuery(jpql);
		query.setParameter("sexo", genero);
		return query.getResultList();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Empleado> empleadosByApellido(String subcadena) {
		jpql = "from Empleado e where e.apellidos like :apellidos";
		query = em.createQuery(jpql);
		query.setParameter("apellidos", "%" + subcadena + "%");
		return query.getResultList();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Empleado> empleadosByIdPerfil(int idPerfil) {
		jpql = "from Empleado e where e.perfil.idPerfil = :perfil";
		query = em.createQuery(jpql);
		query.setParameter("perfil", idPerfil);
		return query.getResultList();
	}

	@Override
	public double salarioTotal() {
		jpql = "select sum(e.salario) from Empleado e";
		query = em.createQuery(jpql);
		return (Double) query.getSingleResult();
		//return findAll().stream().mapToDouble(ele -> ele.getSalario()).sum();
	}

	@Override
	public double salarioTotalPorDepartamento(int idDepar) {
		jpql = "select sum(e.salario) from Empleado e where e.departamento.idDepar = :depar";
		query = em.createQuery(jpql);
		query.setParameter("depar", idDepar);
		return (Double) query.getSingleResult();
		//return empleadosByDepartamento(idDepar).stream().mapToDouble(ele -> ele.getSalario()).sum();
	}

}
