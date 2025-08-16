package modelo.dao;

import java.util.List;

import modelo.entities.Perfil;

public class PerfilDaoImplJpa extends AbsConexionJpa implements PerfilDao{
	
	public PerfilDaoImplJpa() {
		super();
	}

	@Override
	public Perfil findById(Integer atributoPk) {
		// TODO Auto-generated method stub
		return em.find(Perfil.class, atributoPk);
	}

	@Override
	public int insert(Perfil refEntidad) {
		filas = 0;
		try {
			tx.begin();
				em.persist(refEntidad);
			tx.commit();
			filas = 1;
		} catch (Exception e) {
			e.printStackTrace();
			filas = 0;
		}
		return filas;
	}

	@Override
	public int update(Perfil atributoPK) {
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
		Perfil perfil = null;
		try {
			perfil = findById(atributoPk);
			if (perfil != null) {
				tx.begin();
					em.remove(perfil);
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
	public List<Perfil> findAll() {
		jpql = "from Perfil p";
		query = em.createQuery(jpql);
		return query.getResultList();
	}

}
