package model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity //Convierte la clase en entidad
@Table(name = "tb_categorias") //Especifica el nombre de la asignación de una tabla, caso contrario
							// se utiliza el nombre de la clase por defecto. En este caso, Producto
public class Categoria {
	@Id // Asigna la PK
	// Siempre y cuando la PK sea numérica y cumpla con el identity:
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idcategoria;
	private String descripcion;
	
	//Getters and Setters
	
	public int getIdcategoria() {
		return idcategoria;
	}
	public void setIdcategoria(int idcategoria) {
		this.idcategoria = idcategoria;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	

}