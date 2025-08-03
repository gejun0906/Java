package com.jit.java8;

import com.sun.xml.internal.bind.v2.model.core.ID;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CRUDExample {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/your_database_name";
        String username = "your_username";
        String password = "your_password";

        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            Statement statement = connection.createStatement();

            String createTableSQL = "CREATE TABLE IF NOT EXISTS student (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(100), " +
                    "gender VARCHAR(10))";
            statement.execute(createTableSQL);

            String insertSQL = "INSERT INTO student (name, gender) VALUES (?, ?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {
                preparedStatement.setString(1, "张三");
                preparedStatement.setString(2, "男");
                preparedStatement.addBatch();
                preparedStatement.setString(1, "李四");
                preparedStatement.setString(2, "女");
                preparedStatement.addBatch();
                preparedStatement.setString(1, "王五");
                preparedStatement.setString(2, "男");
                preparedStatement.addBatch();
                preparedStatement.executeBatch();
                System.out.println("3 records inserted successfully.");
            }

            String updateSQL = "UPDATE student SET name = ? WHERE id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(updateSQL)) {
                preparedStatement.setString(1, "新用户");
                preparedStatement.setInt(2, 2);
                preparedStatement.executeUpdate();
                System.out.println("Record updated successfully.");
            }

            String deleteSQL = "DELETE FROM student WHERE id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {
                preparedStatement.setInt(1, 1);
                preparedStatement.executeUpdate();
                System.out.println("Record deleted successfully.");
            }

            String selectSQL = "SELECT * FROM student";
            try (Statement statement1 = connection.createStatement();
                 ResultSet resultSet = statement1.executeQuery(selectSQL)) {
                while (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    String name = resultSet.getString("name");
                    String gender = resultSet.getString("gender");
                    System.out.println("ID: " + id + ", Name: " + name + ", Gender: " + gender);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}




