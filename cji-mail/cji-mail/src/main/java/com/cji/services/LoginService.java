package com.cji.services;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.cji.util.Connect;
import com.cji.dto.UserDTO;

public class LoginService {

    public static UserDTO authenticateUserAndReturnDTO(String username, String password) throws SQLException {

        Connection connection = null;
        PreparedStatement preparedStatement = null;
        UserDTO userDTO = null;

        // use your actual table and correct column names
        String selectSQL = "SELECT user_id, username, email, password FROM users WHERE username=? AND password=?";

        try {
            connection = Connect.getConnection();
            preparedStatement = connection.prepareStatement(selectSQL);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password); 

            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
            	 userDTO = new UserDTO();
                 userDTO.setUserId(rs.getInt("user_id"));
                 userDTO.setUserName(rs.getString("username")); 
                 userDTO.setEmail(rs.getString("email"));
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
            throw e;
        } finally {
            if (preparedStatement != null) preparedStatement.close();
            if (connection != null) connection.close();
        }

        return userDTO;  // null if invalid credentials
    }
}
