package odb_test;

import java.util.*;

public class Main {

	public static void main(String[] args) {

		// ---------- CREATE ----------
		// add sample data only the first time (when the database is empty)
		if (DB.countCustomers() == 0) {
			Customer s1 = new Customer("Ahmed Ali", "ahmed@gearverse.com");
			Customer s2 = new Customer("Sara Mohamed", "sara@gearverse.com");
			Customer s3 = new Customer("Omar Hassan", "omar@gearverse.com");
			DB.addCustomer(s1);
			DB.addCustomer(s2);
			DB.addCustomer(s3);

			Product c1 = new Product("PlayStation 5", 10);
			Product c2 = new Product("Gaming Headset", 25);
			Product c3 = new Product("RGB Keyboard", 15);
			DB.addProduct(c1);
			DB.addProduct(c2);
			DB.addProduct(c3);

			DB.addCustomerOrder(new CustomerOrder(s1, c1, 25000));
			DB.addCustomerOrder(new CustomerOrder(s1, c2, 3500));
			DB.addCustomerOrder(new CustomerOrder(s2, c1, 25000));
			DB.addCustomerOrder(new CustomerOrder(s3, c3, 2000));
		}

		// ---------- RETRIEVE ----------
		System.out.println("\n===== All Customers (Query) =====");
		for (Customer s : DB.getAllCustomers()) {
			System.out.println(s);
		}

		System.out.println("\n===== All Products (TypedQuery) =====");
		for (Product c : DB.getAllProducts()) {
			System.out.println(c);
		}

		System.out.println("\n===== All Orders =====");
		for (CustomerOrder e : DB.getAllOrders()) {
			System.out.println(e);
		}

		List<Customer> customers = DB.getAllCustomers();
		int firstId = customers.get(0).getId();
		System.out.println("\n===== Customer by id (EntityManager.find) =====");
		System.out.println(DB.getCustomerById(firstId));

		// ---------- UPDATE ----------
		System.out.println("\n===== Update =====");
		DB.updateCustomer(firstId, null, "ahmed.ali@gearverse.com");
		System.out.println(DB.getCustomerById(firstId));

		// ---------- QUERIES ----------
		System.out.println("\n===== Named Query: Product.findAll =====");
		for (Product c : DB.findAllProductsNamed()) {
			System.out.println(c);
		}

		System.out.println("\n===== Named Query: Customer.findByName =====");
		for (Customer s : DB.findCustomersByNameNamed("Sara Mohamed")) {
			System.out.println(s);
		}

		System.out.println("\n===== Named Parameter (:name) =====");
		System.out.println(DB.getCustomerByName("Omar Hassan"));

		System.out.println("\n===== Ordinal Parameter (?1) =====");
		System.out.println(DB.getProductByName("Gaming Headset"));

		System.out.println("\n===== Aggregate Queries =====");
		System.out.println("Number of customers: " + DB.countCustomers());
		System.out.println("Total stock: " + DB.sumStock());
		System.out.println("Average order price: " + DB.averageTotalPrice());
		System.out.println("Minimum order price: " + DB.minTotalPrice());
		System.out.println("Maximum order price: " + DB.maxTotalPrice());

		// ---------- DELETE ----------
		System.out.println("\n===== Delete =====");
		Customer temp = new Customer("Temp Customer", "temp@gearverse.com");
		DB.addCustomer(temp);
		DB.deleteCustomer(temp.getId());
		DB.deleteCustomer(9999); // does not exist -> error message

		System.out.println("\nNumber of customers after delete: " + DB.countCustomers());
	}
}
