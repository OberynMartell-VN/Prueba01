package app;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Producto;

public class Demo01 {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
		EntityManager em = emf.createEntityManager();
		Producto p = new Producto();
		p.setId_prod("P0004");
		p.setDes_prod("Nuevo nombre Dos");
		p.setStk_prod(75);
		p.setPre_prod(8.90);
		p.setIdcategoria(1);
		p.setIdproveedor(1);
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
