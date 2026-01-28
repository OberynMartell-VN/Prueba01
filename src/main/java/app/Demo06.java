package app;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Producto;

public class Demo06 {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
		EntityManager em = emf.createEntityManager();
		
		String jpql = "select p from Producto p";
		List<Producto> lstProductos = em.createQuery(jpql, Producto.class).getResultList();
		
		for (Producto p : lstProductos) {
			System.out.println("ID: " + p.getId_prod());
			System.out.println("Precio: " + p.getId_prod());
			System.out.println("Nombre: " + p.getDes_prod());
			System.out.println("Stock: " + p.getStk_prod());
			System.out.println("Categoria: " + p.getIdcategoria());
			System.out.println("Nombre de Categoria: " + p.getObjCategoria().getDescripcion());
			System.out.println("--------------------------");
		}
		
		
		emf.close();
		em.close();
	}
}
