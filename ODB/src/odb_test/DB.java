package odb_test;

import java.util.*;
import javax.persistence.*;

//CRUD Operations
public class DB {

	// Register the entity types once, so queries work even when the database is still empty
	static {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();
		em.getMetamodel().entity(Customer.class);
		em.getMetamodel().entity(Product.class);
		em.getMetamodel().entity(CustomerOrder.class);
		em.close();
		emf.close();
	}

	// Create

	public static void addCustomer(Customer s) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		try {
			em.getTransaction().begin();
			em.persist(s);
			em.getTransaction().commit();
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
	}

	public static void addProduct(Product c) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		try {
			em.getTransaction().begin();
			em.persist(c);
			em.getTransaction().commit();
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
	}

	public static void addCustomerOrder(CustomerOrder e) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		try {
			em.getTransaction().begin();
			// customer and product are detached objects, so we attach them first
			e.setCustomer(em.merge(e.getCustomer()));
			e.setProduct(em.merge(e.getProduct()));
			em.persist(e);
			em.getTransaction().commit();
		} catch (Exception ex) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			ex.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
	}

	// Retrieve (Lists w/ Queries)

	// Query (untyped) -> needs casting
	public static List<Customer> getAllCustomers() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		// Create an untyped query (JPQL: Java Persistence Query Language)
		Query query = em.createQuery("SELECT s FROM Customer s");

		// Execute the query and get the result list
		List results = query.getResultList();

		// Since it's untyped, you need to cast the results to the appropriate type
		List<Customer> customers = new ArrayList<>();
		for (Object result : results) {
			Customer customer = (Customer) result; // Casting is needed here
			customers.add(customer);
		}

		em.close();
		emf.close();
		return customers;
	}

	// TypedQuery -> no casting needed
	public static List<Product> getAllProducts() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		// Create a typed query (JPQL)
		TypedQuery<Product> query = em.createQuery("SELECT c FROM Product c", Product.class);

		// Execute the typed query and get the result list
		List<Product> products = query.getResultList();

		em.close();
		emf.close();
		return products;
	}

	public static List<CustomerOrder> getAllOrders() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		TypedQuery<CustomerOrder> query = em.createQuery("SELECT e FROM CustomerOrder e", CustomerOrder.class);
		List<CustomerOrder> orders = query.getResultList();

		// load the related customer and product before closing the EntityManager
		for (CustomerOrder e : orders) {
			e.getCustomer().getName();
			e.getProduct().getName();
		}

		em.close();
		emf.close();
		return orders;
	}

	// Retrieve (Single Objects w/ EntityManager)

	public static Customer getCustomerById(int id) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		Customer s = em.find(Customer.class, id);

		em.close();
		emf.close();
		return s;
	}

	public static Product getProductById(int id) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		Product c = em.find(Product.class, id);

		em.close();
		emf.close();
		return c;
	}

	public static CustomerOrder getCustomerOrderById(int id) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		CustomerOrder e = em.find(CustomerOrder.class, id);
		if (e != null) {
			e.getCustomer().getName();
			e.getProduct().getName();
		}

		em.close();
		emf.close();
		return e;
	}

	// Update

	public static void updateCustomer(int id, String newName, String newEmail) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		Customer s = em.find(Customer.class, id);

		try {
			if (s != null) {
				if (newName != null) {
					em.getTransaction().begin();
					s.setName(newName);
					em.getTransaction().commit();
				}
				if (newEmail != null) {
					em.getTransaction().begin();
					s.setEmail(newEmail);
					em.getTransaction().commit();
				}
				System.out.printf("SUCCESS: Customer with id : \"%d\" updated successfully.%n", id);
			} else {
				System.out.printf("ERROR: There's no customer with id : \"%d\" in the database.%n", id);
			}
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}

	}

	public static void updateProduct(int id, String newName, Integer newStock) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		Product c = em.find(Product.class, id);

		try {
			if (c != null) {
				if (newName != null) {
					em.getTransaction().begin();
					c.setName(newName);
					em.getTransaction().commit();
				}
				if (newStock != null) {
					em.getTransaction().begin();
					c.setStock(newStock);
					em.getTransaction().commit();
				}
				System.out.printf("SUCCESS: Product with id : \"%d\" updated successfully.%n", id);
			} else {
				System.out.printf("ERROR: There's no product with id : \"%d\" in the database.%n", id);
			}
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
	}

	public static void updateCustomerOrder(int id, Customer s, Product c, Double newTotalPrice) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		CustomerOrder e = em.find(CustomerOrder.class, id);

		try {
			if (e != null) {
				if (s != null) {
					em.getTransaction().begin();
					e.setCustomer(em.find(Customer.class, s.getId()));
					em.getTransaction().commit();
				}
				if (c != null) {
					em.getTransaction().begin();
					e.setProduct(em.find(Product.class, c.getId()));
					em.getTransaction().commit();
				}
				if (newTotalPrice != null) {
					em.getTransaction().begin();
					e.setTotalPrice(newTotalPrice);
					em.getTransaction().commit();
				}
				System.out.printf("SUCCESS: CustomerOrder with id : \"%d\" updated successfully.%n", id);
			} else {
				System.out.printf("ERROR: There's no order with id : \"%d\" in the database.%n", id);
			}
		} catch (Exception ex) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			ex.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
	}

	//Delete

	public static void deleteCustomer(int id) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		Customer s = em.find(Customer.class, id);

		try {
			if (s != null) {
				em.getTransaction().begin();
				em.remove(s);
				System.out.printf("SUCCESS: Customer with id : \"%d\" deleted successfully.%n", id);
				em.getTransaction().commit();
			} else {
				System.out.printf("ERROR: There's no customer with id : \"%d\" in the database.%n", id);
			}
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
	}

	public static void deleteProduct(int id) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		Product c = em.find(Product.class, id);

		try {
			if (c != null) {
				em.getTransaction().begin();
				em.remove(c);
				System.out.printf("SUCCESS: Product with id : \"%d\" deleted successfully.%n", id);
				em.getTransaction().commit();
			} else {
				System.out.printf("ERROR: There's no product with id : \"%d\" in the database.%n", id);
			}
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
	}

	public static void deleteCustomerOrder(int id) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		CustomerOrder e = em.find(CustomerOrder.class, id);

		try {
			if (e != null) {
				em.getTransaction().begin();
				em.remove(e);
				System.out.printf("SUCCESS: CustomerOrder with id : \"%d\" deleted successfully.%n", id);
				em.getTransaction().commit();
			} else {
				System.out.printf("ERROR: There's no order with id : \"%d\" in the database.%n", id);
			}
		} catch (Exception ex) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			ex.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
	}

	// Queries

	// Named Query (defined in Product.java with @NamedQuery)
	public static List<Product> findAllProductsNamed() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		TypedQuery<Product> query = em.createNamedQuery("Product.findAll", Product.class);
		List<Product> products = query.getResultList();

		em.close();
		emf.close();
		return products;
	}

	// Named Queries (defined in Customer.java with @NamedQueries)
	public static List<Customer> findAllCustomersNamed() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		TypedQuery<Customer> query = em.createNamedQuery("Customer.findAll", Customer.class);
		List<Customer> customers = query.getResultList();

		em.close();
		emf.close();
		return customers;
	}

	public static List<Customer> findCustomersByNameNamed(String name) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		TypedQuery<Customer> query = em.createNamedQuery("Customer.findByName", Customer.class);
		List<Customer> customers = query.setParameter("name", name).getResultList();

		em.close();
		emf.close();
		return customers;
	}

	// Named Parameters (:name)
	public static Customer getCustomerByName(String name) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		Customer s = null;
		try {
			TypedQuery<Customer> query = em.createQuery(
					"SELECT s FROM Customer s WHERE s.name = :name", Customer.class);
			s = query.setParameter("name", name).setMaxResults(1).getSingleResult();
		} catch (NoResultException e) {
			System.out.printf("ERROR: There's no customer with name : \"%s\" in the database.%n", name);
		} finally {
			em.close();
			emf.close();
		}
		return s;
	}

	// Ordinal Parameters (?index)
	public static Product getProductByName(String name) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		Product c = null;
		try {
			TypedQuery<Product> query = em.createQuery(
					"SELECT c FROM Product c WHERE c.name = ?1", Product.class);
			c = query.setParameter(1, name).setMaxResults(1).getSingleResult();
		} catch (NoResultException e) {
			System.out.printf("ERROR: There's no product with name : \"%s\" in the database.%n", name);
		} finally {
			em.close();
			emf.close();
		}
		return c;
	}

	// Aggregate Queries

	// COUNT
	public static Long countCustomers() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		TypedQuery<Long> query = em.createQuery("SELECT COUNT(s) FROM Customer s", Long.class);
		Long count = query.getSingleResult();

		em.close();
		emf.close();
		return count;
	}

	// SUM
	public static Long sumStock() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		TypedQuery<Long> query = em.createQuery("SELECT SUM(c.stock) FROM Product c", Long.class);
		Long sum = query.getSingleResult();

		em.close();
		emf.close();
		return sum;
	}

	// AVG
	public static Double averageTotalPrice() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		TypedQuery<Double> query = em.createQuery("SELECT AVG(e.totalPrice) FROM CustomerOrder e", Double.class);
		Double avg = query.getSingleResult();

		em.close();
		emf.close();
		return avg;
	}

	// MIN
	public static Double minTotalPrice() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		TypedQuery<Double> query = em.createQuery("SELECT MIN(e.totalPrice) FROM CustomerOrder e", Double.class);
		Double min = query.getSingleResult();

		em.close();
		emf.close();
		return min;
	}

	// MAX
	public static Double maxTotalPrice() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("$objectdb/db/odbtest.odb");
		EntityManager em = emf.createEntityManager();

		TypedQuery<Double> query = em.createQuery("SELECT MAX(e.totalPrice) FROM CustomerOrder e", Double.class);
		Double max = query.getSingleResult();

		em.close();
		emf.close();
		return max;
	}
}
