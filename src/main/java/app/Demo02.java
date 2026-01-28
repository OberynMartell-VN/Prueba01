package app;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Categoria;

public class Demo02 {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
		EntityManager em = emf.createEntityManager();
		Categoria p = new Categoria();
		p.setDescripcion("Ampollas");

		try {
			em.getTransaction().begin();
			em.persist(p);
			System.out.println("Registro agregado!!!");
			em.getTransaction().commit();
		} catch (Exception e) {
			System.out.println("Error al registrar: " + e.getMessage());
			em.getTransaction().rollback();
		}
		emf.close();
		em.close();
	}
}
