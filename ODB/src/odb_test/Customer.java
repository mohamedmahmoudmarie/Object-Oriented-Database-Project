package odb_test;

import java.util.*;
import javax.persistence.*;

@Entity
@NamedQueries({
	@NamedQuery(name = "Customer.findAll",
				query = "SELECT s FROM Customer s"),
	@NamedQuery(name = "Customer.findByName",
				query = "SELECT s FROM Customer s WHERE s.name = :name"),
})
public class Customer {
	@Id
	@GeneratedValue
	private int id;
	private String name;
	private String email;

	@OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<CustomerOrder> orders;

	public Customer() {
	}

	public Customer(String name, String email) {
		this.name = name;
		this.email = email;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<CustomerOrder> getOrders() {
		return orders;
	}

	public void setOrders(List<CustomerOrder> orders) {
		this.orders = orders;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", email=" + email + "]";
	}
}
