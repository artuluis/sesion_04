package app;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import model.Producto;

public class PruebaListado {

	public static void main(String[] args) {
		// Conectar usando el name exacto de tu persistence.xml
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("ciberfarmaweb");
		EntityManager em = factory.createEntityManager();
		
		System.out.println("=== INICIANDO LISTADO DE PRODUCTOS ===");
		
		try {
			// Consulta JPQL apuntando a la clase Entidad "Producto"
			List<Producto> lista = em.createQuery("SELECT p FROM Producto p", Producto.class).getResultList();
			
			if (lista.isEmpty()) {
				System.out.println("No hay productos en la tabla.");
			} else {
				System.out.println("Se encontraron " + lista.size() + " productos:");
				System.out.println("----------------------------------------------------------------------");
				for (Producto p : lista) {
					System.out.println("ID: " + p.getId_prod() + 
									   " | Producto: " + p.getDes_prod() + 
									   " | Stock: " + p.getStk_prod() + 
									   " | Precio: S/. " + p.getPre_prod());
				}
				System.out.println("----------------------------------------------------------------------");
			}
		} catch (Exception e) {
			System.err.println("❌ Error al procesar el listado:");
			e.printStackTrace();
		} finally {
			em.close();
			factory.close();
		}
		
		System.out.println("=== PROCESO TERMINADO ===");
	}
}