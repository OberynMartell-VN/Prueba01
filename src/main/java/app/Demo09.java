package app;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Proveedor;


public class Demo09 {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
		EntityManager em = emf.createEntityManager();
		
		String jpql = "select p from Proveedor p";
		List<Proveedor> lstProveedor = em.createQuery(jpql, Proveedor.class).getResultList();
		
		for (Proveedor p : lstProveedor) {
			System.out.println("ID: " + p.getIdproveedor());
			System.out.println("Nombre: " + p.getNombre_rs());
			System.out.println("Teléfono: " + p.getTelefono());
			System.out.println("Email: " + p.getEmail());
			System.out.println("--------------------------");
			
		}
		
		
		emf.close();
		em.close();
	}
}
