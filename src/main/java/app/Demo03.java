package app;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Producto;

public class Demo03 {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
		EntityManager em = emf.createEntityManager();
		

		try {
			Producto p = em.find(Producto.class, "P0002");
			System.out.println("Nombre: " + p.getDes_prod());
			System.out.println("Precio: " + p.getPre_prod());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Id de Producto no existe!!");
		}
		
		emf.close();
		em.close();
	}
}
