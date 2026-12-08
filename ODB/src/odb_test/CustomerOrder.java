package odb_test;

import javax.persistence.*;

@Entity
public class CustomerOrder {

	@Id @GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	@ManyToOne
	@JoinColumn (name = "customer", nullable = false)
	private Customer customer;
	@ManyToOne
	@JoinColumn (name = "product", nullable = false)
	private Product product;
	private double totalPrice;

	public CustomerOrder() {}

	public CustomerOrder(Customer customer, Product product, double totalPrice) {
		this.customer = customer;
		this.product = product;
		this.totalPrice = totalPrice;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public double getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}

	@Override
	public String toString() {
		return "CustomerOrder [id=" + id + ", customer=" + (customer != null ? customer.getName() : null)
				+ ", product=" + (product != null ? product.getName() : null) + ", totalPrice=" + totalPrice + "]";
	}
}
