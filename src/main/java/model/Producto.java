package model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "tb_productos")
public class Producto {

	@Id
	@Column(name = "id_prod")
	private String id_prod; 

	@Column(name = "des_prod")
	private String des_prod;

	@Column(name = "stk_prod")
	private int stk_prod;

	@Column(name = "pre_prod")
	private double pre_prod;

	// Corregido: En tu BD es VARCHAR, por lo tanto en Java debe ser String
	@Column(name = "idcategoria") 
	private String idcategoria;

	@Column(name = "est_prod")
	private int est_prod;

	// Corregido: En tu BD es INT, se queda como int
	@Column(name = "idproveedor") 
	private int idproveedor;

	// Constructor vacío (Obligatorio)
	public Producto() {
	}

	// Getters y Setters
	public String getId_prod() { return id_prod; }
	public void setId_prod(String id_prod) { this.id_prod = id_prod; }

	public String getDes_prod() { return des_prod; }
	public void setDes_prod(String des_prod) { this.des_prod = des_prod; }

	public int getStk_prod() { return stk_prod; }
	public void setStk_prod(int stk_prod) { this.stk_prod = stk_prod; }

	public double getPre_prod() { return pre_prod; }
	public void setPre_prod(double pre_prod) { this.pre_prod = pre_prod; }

	public String getIdcategoria() { return idcategoria; }
	public void setIdcategoria(String idcategoria) { this.idcategoria = idcategoria; }

	public int getEst_prod() { return est_prod; }
	public void setEst_prod(int est_prod) { this.est_prod = est_prod; }

	public int getIdproveedor() { return idproveedor; }
	public void setIdproveedor(int idproveedor) { this.idproveedor = idproveedor; }
}