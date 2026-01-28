package app;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Producto;

public class Demo05parte2 {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
		EntityManager em = emf.createEntityManager();
		

		try {
			Producto p = em.find(Producto.class, "P0004");
			System.out.println("ID: " + p.getId_prod());
			System.out.println("Nombre: " + p.getDes_prod());
			System.out.println("Precio: " + p.getPre_prod());
			//cambiamos el estado
			p.setEst_prod(2);
		
			try {
				em.getTransaction().begin();
				em.merge(p);
				System.out.println("Registro eliminado!!!");
				em.getTransaction().commit();
			} catch (Exception e) {
				System.out.println("Error al eliminar: " + e.getMessage());
				em.getTransaction().rollback();
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Id de Producto no existe!!");
		}
		
		emf.close();
		em.close();
	}
}
