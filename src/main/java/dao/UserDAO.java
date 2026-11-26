package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import reg.User;

public class UserDAO {

	 private static String jdbcURL = "jdbc:mysql://localhost:3306/demo";
	    private static String jdbcUsername = "root";
	    private static String jdbcPassword = "password";

	    public static Connection getConnection() {
	        Connection con = null;
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            con = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
	        } catch (SQLException | ClassNotFoundException e) {
	            e.printStackTrace();
	        }
	        return con;
	    }

	    // Save a new Users
	    public static int save(User e) {
	        int status = 0;
	        try (Connection con = getConnection()) {
	            PreparedStatement ps = con.prepareStatement(
	                "INSERT INTO users(id, name, email,password) VALUES (?, ?, ?,?)"
	            );
	            ps.setInt(1, e.getId());
	            ps.setString(2, e.getName());
	            ps.setString(3, e.getEmail());
	            ps.setString(4, e.getPassword());
	            
	            status = ps.executeUpdate();
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	        return status;
	    }

	    // Retrieve all User
	    public static java.util.List<User> getAllUsers() {
	        java.util.List<User> list = new ArrayList<>();
	        try (Connection con = getConnection()) {
	            PreparedStatement ps = con.prepareStatement("SELECT * FROM users");
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                User e = new User();
	                e.setId(rs.getInt(1));
	                e.setName(rs.getString(2));
	                e.setEmail(rs.getString(3));
	                e.setPassword(rs.getString(4));
	                list.add(e);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }

	    // Retrieve User by ID
	    public static User getUsersById(int id) {
	        User e = new User();
	        try (Connection con = getConnection()) {
	            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE id=?");
	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                e.setId(rs.getInt(1));
	                e.setName(rs.getString(2));
	                e.setEmail(rs.getString(3));
	                e.setPassword(rs.getString(4));
	            }
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	        return e;
	    }

	    // Update a User
	    public static int update(User e) {
	        int status = 0;
	        try (Connection con = getConnection()) {
	            PreparedStatement ps = con.prepareStatement(
	                "UPDATE users SET name=?, email=?, password=? WHERE id=?"
	            );
	            ps.setString(1, e.getName());
	            ps.setString(2, e.getEmail());
	            ps.setString(3, e.getPassword());
	            ps.setInt(4, e.getId());
	            status = ps.executeUpdate();
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	        return status;
	    }

	    // Delete a User
	    public static int delete(int id) {
	        int status = 0;
	        try (Connection con = getConnection()) {
	            PreparedStatement ps = con.prepareStatement("DELETE FROM users WHERE id=?");
	            ps.setInt(1, id);
	            status = ps.executeUpdate();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return status;
	    }
	    
	    public static User userLogin(String email,String password) {
	    	
	    	User e=new User();
	    		    	
	    	try (Connection con = getConnection()) {
	            PreparedStatement ps = con.prepareStatement("SELECT id,name,email from users where email=? AND password=?");
	            ps.setString(1, email);
	            ps.setString(2, password);
	            
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	               	 	
	                e.setId(rs.getInt(1));
	                e.setName(rs.getString(2));
	                e.setEmail(rs.getString(3));
	            
	            }
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    	
	    	return e;
	    }
	    
}
