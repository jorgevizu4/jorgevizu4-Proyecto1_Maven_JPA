package modelo.dao;

import java.util.List;

import modelo.entities.Departamento;

public class DepartamentoDaoImplJpa extends AbsConexionJpa implements DepartamentoDao{
	
	public DepartamentoDaoImplJpa() {
		super();
	}

	@Override
	public Departamento findById(Integer atributoPk) {
		// TODO Auto-generated method stub
		return em.find(Departamento.class, atributoPk);
	}

	@Override
	public int insert(Departamento refEntidad) {
		filas = 0;
		try {
			tx.begin();
				em.persist(refEntidad);
			tx.commit();
			filas = 1;
		} catch (Exception e){
			e.printStackTrace();
			filas = 0;
		}
		return filas;
	}

	@Override
	public int update(Departamento atributoPK) {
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
		Departamento dep = null;
		try {
			dep = findById(atributoPk);
			if (dep != null) {
				tx.begin();
					em.remove(dep);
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
	public List<Departamento> findAll() {
		jpql = "from Departamento d";
		query = em.createQuery(jpql);
		return query.getResultList();
	}

}
