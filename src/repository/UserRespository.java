package repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import config.DBConnection;
import model.LoginBean;
import model.PassportBean;
import model.userBean;

public class UserRespository {
	
	public int insertUser(userBean obj) {
		int i = 0;
		
		
		String sql="insert into users(name,email,password) values(?,?,?)";
		
		try (
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql)
			) {
		
			ps.setString(1, obj.getName());
			ps.setString(2, obj.getEmail());
			ps.setString(3, obj.getPassword());
			
			i = ps.executeUpdate(); // run quary
						
		} catch (SQLException e) {
			System.out.println("Insert error : "+e.getMessage());
		}
		return i;
	}
	public userBean loginUser(LoginBean obj) {
		
		userBean userObj = null;
		
		String sql="select * from users where email=? and password=?";
		
		try (
		
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql)	
			) {
			
			ps.setString(1, obj.getEmail());
			ps.setString(2, obj.getPassword());
			
			try(ResultSet rs = ps.executeQuery()){
				
				while(rs.next()) {
					userObj = new userBean();
					userObj.setId(rs.getInt("id"));
					userObj.setName(rs.getString("name"));
					userObj.setEmail(rs.getString("email"));
					//userObj.setPassword(rs.getString("password"));
				}
			}	
		} catch (SQLException e) {
			System.out.println("select error : "+ e.getMessage());
		}	
		return userObj;
	}
}
