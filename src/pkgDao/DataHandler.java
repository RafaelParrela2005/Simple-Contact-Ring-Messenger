package pkgDao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import pkgGui.DialogUtils;
import pkgModel.Contact;

public class DataHandler {

	public void createDataTable() {
	    String sql = """
	        CREATE TABLE IF NOT EXISTS Contacts (
	            id INTEGER PRIMARY KEY AUTOINCREMENT,
	            name TEXT NOT NULL,
	            email TEXT NOT NULL UNIQUE,
	            telephone TEXT NOT NULL
	        );
	    """;

	    try (Connection conn = ConnectionFactory.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.execute();
	        DialogUtils.showSuccess("O banco de dados foi verificado com sucesso!");	        

	    } catch (SQLException e) {
	    	DialogUtils.showError("Erro ao criar tabela: " + e.getMessage());
	    }
	}

	
    public boolean addData(Contact contact) {
        String sql = "INSERT INTO Contacts (name, email, telephone) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, contact.getContactName());
            stmt.setString(2, contact.getContactEmailAddress());
            stmt.setString(3, contact.getContactTelephoneNumber());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editData(Contact contact) {
        String sql = "UPDATE Contacts SET name = ?, email = ?, telephone = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, contact.getContactName());
            stmt.setString(2, contact.getContactEmailAddress());
            stmt.setString(3, contact.getContactTelephoneNumber());
            stmt.setInt(4, contact.getContactId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteData(int id) {
        String sql = "DELETE FROM Contacts WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Contact> getAllContacts() {
        List<Contact> contacts = new ArrayList<>();
        String sql = "SELECT * FROM Contacts";

        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Contact contact = new Contact(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("telephone")
                );
                contacts.add(contact);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return contacts;
    }
    
    public List<Contact> searchContacts(String column, String keyword) {
        List<Contact> contacts = new ArrayList<>();

        List<String> validColumns = List.of("id", "name", "email", "telephone");
        if (!validColumns.contains(column)) {
            return contacts;
        }

        String sql = "SELECT * FROM Contacts WHERE " + column + " LIKE ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + keyword + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Contact contact = new Contact(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("telephone")
                    );
                    contacts.add(contact);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return contacts;
    }

    public boolean emailExists(String email) {
        String query = "SELECT COUNT(*) FROM contacts WHERE email = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
}
