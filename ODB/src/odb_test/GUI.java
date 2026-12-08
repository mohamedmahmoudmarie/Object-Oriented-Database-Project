package odb_test;

import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// GUI to interact with the DB (Bonus)
public class GUI extends JFrame {

	private DefaultTableModel customerModel = new DefaultTableModel(new String[] { "ID", "Name", "Email" }, 0);
	private DefaultTableModel productModel = new DefaultTableModel(new String[] { "ID", "Name", "Stock" }, 0);
	private DefaultTableModel orderModel = new DefaultTableModel(
			new String[] { "ID", "Customer ID", "Customer", "Product ID", "Product", "Total Price" }, 0);

	public GUI() {
		setTitle("GearVerse - Object Oriented Database");
		setSize(850, 520);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		JTabbedPane tabs = new JTabbedPane();
		tabs.add("Customers", customersPanel());
		tabs.add("Products", productsPanel());
		tabs.add("Orders", ordersPanel());
		tabs.add("Queries", queriesPanel());
		add(tabs);

		refreshAll();
	}

	// ---------------- Customers ----------------
	private JPanel customersPanel() {
		JPanel panel = new JPanel(new BorderLayout());
		JTable table = new JTable(customerModel);
		table.setDefaultEditor(Object.class, null);
		panel.add(new JScrollPane(table), BorderLayout.CENTER);

		JTextField idField = new JTextField(5);
		JTextField nameField = new JTextField(12);
		JTextField emailField = new JTextField(15);

		table.getSelectionModel().addListSelectionListener(ev -> {
			int r = table.getSelectedRow();
			if (r >= 0) {
				idField.setText(customerModel.getValueAt(r, 0).toString());
				nameField.setText(customerModel.getValueAt(r, 1).toString());
				emailField.setText(customerModel.getValueAt(r, 2).toString());
			}
		});

		JButton add = new JButton("Add");
		JButton update = new JButton("Update");
		JButton delete = new JButton("Delete");
		JButton find = new JButton("Find by ID");

		add.addActionListener(ev -> {
			if (nameField.getText().isEmpty()) { msg("Enter a name."); return; }
			DB.addCustomer(new Customer(nameField.getText(), emailField.getText()));
			refreshAll();
		});
		update.addActionListener(ev -> {
			Integer id = parseId(idField);
			if (id == null) return;
			DB.updateCustomer(id, emptyToNull(nameField.getText()), emptyToNull(emailField.getText()));
			refreshAll();
		});
		delete.addActionListener(ev -> {
			Integer id = parseId(idField);
			if (id == null) return;
			DB.deleteCustomer(id);
			refreshAll();
		});
		find.addActionListener(ev -> {
			Integer id = parseId(idField);
			if (id == null) return;
			Customer s = DB.getCustomerById(id);
			msg(s != null ? s.toString() : "There's no customer with id " + id);
		});

		JPanel form = new JPanel(new FlowLayout());
		form.add(new JLabel("ID:")); form.add(idField);
		form.add(new JLabel("Name:")); form.add(nameField);
		form.add(new JLabel("Email:")); form.add(emailField);
		form.add(add); form.add(update); form.add(delete); form.add(find);
		panel.add(form, BorderLayout.SOUTH);
		return panel;
	}

	// ---------------- Products ----------------
	private JPanel productsPanel() {
		JPanel panel = new JPanel(new BorderLayout());
		JTable table = new JTable(productModel);
		table.setDefaultEditor(Object.class, null);
		panel.add(new JScrollPane(table), BorderLayout.CENTER);

		JTextField idField = new JTextField(5);
		JTextField nameField = new JTextField(14);
		JTextField stockField = new JTextField(4);

		table.getSelectionModel().addListSelectionListener(ev -> {
			int r = table.getSelectedRow();
			if (r >= 0) {
				idField.setText(productModel.getValueAt(r, 0).toString());
				nameField.setText(productModel.getValueAt(r, 1).toString());
				stockField.setText(productModel.getValueAt(r, 2).toString());
			}
		});

		JButton add = new JButton("Add");
		JButton update = new JButton("Update");
		JButton delete = new JButton("Delete");
		JButton find = new JButton("Find by ID");

		add.addActionListener(ev -> {
			try {
				DB.addProduct(new Product(nameField.getText(), Integer.parseInt(stockField.getText().trim())));
				refreshAll();
			} catch (NumberFormatException ex) {
				msg("Credit hours must be a number.");
			}
		});
		update.addActionListener(ev -> {
			Integer id = parseId(idField);
			if (id == null) return;
			Integer hours = null;
			if (!stockField.getText().trim().isEmpty()) {
				try { hours = Integer.parseInt(stockField.getText().trim()); }
				catch (NumberFormatException ex) { msg("Credit hours must be a number."); return; }
			}
			DB.updateProduct(id, emptyToNull(nameField.getText()), hours);
			refreshAll();
		});
		delete.addActionListener(ev -> {
			Integer id = parseId(idField);
			if (id == null) return;
			DB.deleteProduct(id);
			refreshAll();
		});
		find.addActionListener(ev -> {
			Integer id = parseId(idField);
			if (id == null) return;
			Product c = DB.getProductById(id);
			msg(c != null ? c.toString() : "There's no product with id " + id);
		});

		JPanel form = new JPanel(new FlowLayout());
		form.add(new JLabel("ID:")); form.add(idField);
		form.add(new JLabel("Name:")); form.add(nameField);
		form.add(new JLabel("Stock:")); form.add(stockField);
		form.add(add); form.add(update); form.add(delete); form.add(find);
		panel.add(form, BorderLayout.SOUTH);
		return panel;
	}

	// ---------------- Orders ----------------
	private JPanel ordersPanel() {
		JPanel panel = new JPanel(new BorderLayout());
		JTable table = new JTable(orderModel);
		table.setDefaultEditor(Object.class, null);
		panel.add(new JScrollPane(table), BorderLayout.CENTER);

		JTextField idField = new JTextField(4);
		JTextField customerIdField = new JTextField(4);
		JTextField productIdField = new JTextField(4);
		JTextField totalPriceField = new JTextField(5);

		table.getSelectionModel().addListSelectionListener(ev -> {
			int r = table.getSelectedRow();
			if (r >= 0) {
				idField.setText(orderModel.getValueAt(r, 0).toString());
				customerIdField.setText(orderModel.getValueAt(r, 1).toString());
				productIdField.setText(orderModel.getValueAt(r, 3).toString());
				totalPriceField.setText(orderModel.getValueAt(r, 5).toString());
			}
		});

		JButton add = new JButton("Add");
		JButton update = new JButton("Update");
		JButton delete = new JButton("Delete");

		add.addActionListener(ev -> {
			try {
				Customer s = DB.getCustomerById(Integer.parseInt(customerIdField.getText().trim()));
				Product c = DB.getProductById(Integer.parseInt(productIdField.getText().trim()));
				if (s == null || c == null) { msg("Customer or product not found."); return; }
				DB.addCustomerOrder(new CustomerOrder(s, c, Double.parseDouble(totalPriceField.getText().trim())));
				refreshAll();
			} catch (NumberFormatException ex) {
				msg("Customer ID, Product ID and Total Price must be numbers.");
			}
		});
		update.addActionListener(ev -> {
			Integer id = parseId(idField);
			if (id == null) return;
			try {
				Customer s = customerIdField.getText().trim().isEmpty() ? null
						: DB.getCustomerById(Integer.parseInt(customerIdField.getText().trim()));
				Product c = productIdField.getText().trim().isEmpty() ? null
						: DB.getProductById(Integer.parseInt(productIdField.getText().trim()));
				Double g = totalPriceField.getText().trim().isEmpty() ? null
						: Double.parseDouble(totalPriceField.getText().trim());
				DB.updateCustomerOrder(id, s, c, g);
				refreshAll();
			} catch (NumberFormatException ex) {
				msg("Customer ID, Product ID and Total Price must be numbers.");
			}
		});
		delete.addActionListener(ev -> {
			Integer id = parseId(idField);
			if (id == null) return;
			DB.deleteCustomerOrder(id);
			refreshAll();
		});

		JPanel form = new JPanel(new FlowLayout());
		form.add(new JLabel("ID:")); form.add(idField);
		form.add(new JLabel("Customer ID:")); form.add(customerIdField);
		form.add(new JLabel("Product ID:")); form.add(productIdField);
		form.add(new JLabel("Total Price:")); form.add(totalPriceField);
		form.add(add); form.add(update); form.add(delete);
		panel.add(form, BorderLayout.SOUTH);
		return panel;
	}

	// ---------------- Queries ----------------
	private JPanel queriesPanel() {
		JPanel panel = new JPanel(new BorderLayout());
		JTextArea output = new JTextArea();
		output.setEditable(false);
		output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
		panel.add(new JScrollPane(output), BorderLayout.CENTER);

		JTextField nameField = new JTextField(14);

		JButton customerByName = new JButton("Customer by name (:name)");
		JButton productByName = new JButton("Product by name (?1)");
		JButton namedAll = new JButton("Named Queries");
		JButton aggregates = new JButton("Aggregates");

		customerByName.addActionListener(ev -> {
			Customer s = DB.getCustomerByName(nameField.getText());
			output.setText(s != null ? s.toString() : "No customer with that name.");
		});
		productByName.addActionListener(ev -> {
			Product c = DB.getProductByName(nameField.getText());
			output.setText(c != null ? c.toString() : "No product with that name.");
		});
		namedAll.addActionListener(ev -> {
			StringBuilder sb = new StringBuilder("Customer.findAll:\n");
			for (Customer s : DB.findAllCustomersNamed()) sb.append("  ").append(s).append("\n");
			sb.append("\nProduct.findAll:\n");
			for (Product c : DB.findAllProductsNamed()) sb.append("  ").append(c).append("\n");
			output.setText(sb.toString());
		});
		aggregates.addActionListener(ev -> {
			output.setText("COUNT customers      : " + DB.countCustomers()
					+ "\nSUM stock          : " + DB.sumStock()
					+ "\nAVG order price    : " + DB.averageTotalPrice()
					+ "\nMIN order price    : " + DB.minTotalPrice()
					+ "\nMAX order price    : " + DB.maxTotalPrice());
		});

		JPanel form = new JPanel(new FlowLayout());
		form.add(new JLabel("Name:")); form.add(nameField);
		form.add(customerByName); form.add(productByName); form.add(namedAll); form.add(aggregates);
		panel.add(form, BorderLayout.NORTH);
		return panel;
	}

	// ---------------- Helpers ----------------
	private void refreshAll() {
		customerModel.setRowCount(0);
		for (Customer s : DB.getAllCustomers()) {
			customerModel.addRow(new Object[] { s.getId(), s.getName(), s.getEmail() });
		}
		productModel.setRowCount(0);
		for (Product c : DB.getAllProducts()) {
			productModel.addRow(new Object[] { c.getId(), c.getName(), c.getStock() });
		}
		orderModel.setRowCount(0);
		for (CustomerOrder e : DB.getAllOrders()) {
			orderModel.addRow(new Object[] { e.getId(), e.getCustomer().getId(), e.getCustomer().getName(),
					e.getProduct().getId(), e.getProduct().getName(), e.getTotalPrice() });
		}
	}

	private Integer parseId(JTextField f) {
		try {
			return Integer.parseInt(f.getText().trim());
		} catch (NumberFormatException ex) {
			msg("Enter a valid ID.");
			return null;
		}
	}

	private static String emptyToNull(String s) {
		return (s == null || s.trim().isEmpty()) ? null : s.trim();
	}

	private void msg(String text) {
		JOptionPane.showMessageDialog(this, text);
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new GUI().setVisible(true));
	}
}
