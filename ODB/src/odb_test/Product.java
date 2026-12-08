package odb_test;

import java.util.*;
import javax.persistence.*;

@Entity
@NamedQuery(name = "Product.findAll", query = "SELECT c FROM Product c")
public class Product {
	@Id
	@GeneratedValue
	private int id;
	private String name;
	private int stock;

	@OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<CustomerOrder> orders;

	public Product() {
	}

	public Product(String name, int stock) {
		this.name = name;
		this.stock = stock;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public List<CustomerOrder> getOrders() {
		return orders;
	}

	public void setOrders(List<CustomerOrder> orders) {
		this.orders = orders;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", stock=" + stock + "]";
	}
}
