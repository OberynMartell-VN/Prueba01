package app;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Categoria;


public class Demo07 {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
		EntityManager em = emf.createEntityManager();
		
		String jpql = "select c from Categoria c";
		List<Categoria> lastCategorias = em.createQuery(jpql, Categoria.class).getResultList();
		
		for (Categoria c : lastCategorias) {
			System.out.println("ID: " + c.getIdcategoria());
			System.out.println("Descripción: " + c.getDescripcion());
			
			System.out.println("--------------------------");
		}
		
		
		emf.close();
		em.close();
	}
}
