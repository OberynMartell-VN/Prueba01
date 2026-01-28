package app;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Usuario;

public class Demo08 {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql");
		EntityManager em = emf.createEntityManager();
		
		String jpql = "select u from Usuario u";
		List<Usuario> lstUsuario = em.createQuery(jpql, Usuario.class).getResultList();
		
		for (Usuario u : lstUsuario) {
			System.out.println("Código: " + u.getCod_usua());
			System.out.println("Nombre: " + u.getNom_usua());
			System.out.println("Apellido: " + u.getApe_usua());
			System.out.println("Usuario: " + u.getUsr_usua());
			System.out.print("Tipo: " + u.getIdtipo());
			System.out.println(" - " + u.getObjTipos().getDescripcion());
			System.out.println("--------------------------");
		}
		
		
		emf.close();
		em.close();
	}
}
