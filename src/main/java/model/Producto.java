package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity //Convierte la clase en entidad
@Table(name = "tb_productos") //Especifica el nombre de la asignación de una tabla, caso contrario
							// se utiliza el nombre de la clase por defecto. En este caso, Producto
public class Producto {
	@Id // Asigna la PK
	// Siempre y cuando la PK sea numérica y cumpla con el identity:
	  // @GeneratedValue(strategy = GenerationType.IDENTITY)
	private String id_prod;
	private String des_prod;
	private int stk_prod;
	private double pre_prod;
	private int idcategoria;
	private int est_prod = 1;
	private int idproveedor;
	
	@ManyToOne //De muchos a Uno porque muchos productos tienen 
	//solo una categoria cada uno. Por eso muchos productos una categoría
	@JoinColumn(name = "idcategoria", insertable = false, updatable = false)//FK
	private Categoria objCategoria;
	// Setters and Getters a objCategoria:
	public Categoria getObjCategoria() {
		return objCategoria;
	}

	public void setObjCategoria(Categoria objCategoria) {
		this.objCategoria = objCategoria;
	}
	
	
	
	// Getters an Setters
	public String getId_prod() {
		return id_prod;
	}	

	public void setId_prod(String id_prod) {
		this.id_prod = id_prod;
	}
	public String getDes_prod() {
		return des_prod;
	}
	public void setDes_prod(String des_prod) {
		this.des_prod = des_prod;
	}
	public int getStk_prod() {
		return stk_prod;
	}
	public void setStk_prod(int stk_prod) {
		this.stk_prod = stk_prod;
	}
	public double getPre_prod() {
		return pre_prod;
	}
	public void setPre_prod(double pre_prod) {
		this.pre_prod = pre_prod;
	}
	public int getIdcategoria() {
		return idcategoria;
	}
	public void setIdcategoria(int idcategoria) {
		this.idcategoria = idcategoria;
	}
	public int getEst_prod() {
		return est_prod;
	}
	public void setEst_prod(int est_prod) {
		this.est_prod = est_prod;
	}
	public int getIdproveedor() {
		return idproveedor;
	}
	public void setIdproveedor(int idproveedor) {
		this.idproveedor = idproveedor;
	}
	
	

}