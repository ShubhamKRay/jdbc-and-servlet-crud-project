package com.hcl.jdbc_and_servlet_crud_project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.hcl.jdbc_and_servlet_crud_project.connection.JdbcConnection;
import com.hcl.jdbc_and_servlet_crud_project.dto.User;

public class UserDao {

	public User saveUserDao(User user) {
		String sql = "INSERT INTO user(id, email, password) VALUES (?, ?, ?)";
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			conn = JdbcConnection.getJdbcConnection();
			ps = conn.prepareStatement(sql);

			ps.setInt(1, user.getId());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());

			ps.executeUpdate();

			return user;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {

			if (ps != null) {
				try {
					ps.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}

	// get user by email
	public User getUserByEmailDao(String email) {
		String sql = "SELECT * FROM user WHERE email = ?";
		User user = null;

		Connection conn = null;
		PreparedStatement ps = null;
		try {
			conn = JdbcConnection.getJdbcConnection();
			ps = conn.prepareStatement(sql);
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				user = new User();
				user.setId(rs.getInt("id"));
				user.setEmail(rs.getString("email"));
				user.setPassword(rs.getString("password"));
				return user;
			}
			return null;

		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {

			if (ps != null) {
				try {
					ps.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}
}
