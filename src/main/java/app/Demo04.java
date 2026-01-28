package app;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Producto;

public class Demo04 {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
		EntityManager em = emf.createEntityManager();
		

		try {
			Producto p = em.find(Producto.class, "P0002");
			System.out.println("Nombre: " + p.getDes_prod());
			System.out.println("Precio: " + p.getPre_prod());
			//Actualizamos
			p.setIdcategoria(2);
			
			try {
				em.getTransaction().begin();
				em.merge(p);
				System.out.println("Registro actualizado!!!");
				em.getTransaction().commit();
			} catch (Exception e) {
				System.out.println("Error al actualizar: " + e.getMessage());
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
