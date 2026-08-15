package com.cji.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import com.cji.domain.User;
import com.cji.util.Connect;

public class RegisterService {
    public static int createUser(User user) throws SQLException {
        int returnedValue = 0;
        String insertUserSQL = "INSERT INTO users (username,email,password) VALUES (?, ?, ?)";
        try (Connection connection = Connect.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(insertUserSQL)) {

          
            preparedStatement.setString(1, user.getUsername());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setString(3, user.getPassword());

            returnedValue = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return returnedValue;
    }
}
