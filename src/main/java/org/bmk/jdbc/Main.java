package org.bmk.jdbc;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // 1. Load Driver (optional in modern Java)
        try {
             Class.forName("org.postgresql.Driver");

            // 2. Create Connection
            Connection connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/bmk",
                    "postgres",
                    "password"
            );

            // 3. Create Statement
            // Statement statement = connection.createStatement();

            // 4. Execute Query
            // String selectAllQuery = "SELECT rollno, name, age FROM public.student";
            // ResultSet resultSet = statement.executeQuery(selectAllQuery);


            // TODO: insert 2 students
//            String insertQuery = "INSERT INTO public.student (rollno, name, age) VALUES (?, ?, ?)";
//            PreparedStatement ps = connection.prepareStatement(insertQuery);
//
//            ps.setString(2, "Aksar");
//            ps.setInt(1, 128);
//            ps.setInt(3, 29);
//
//            ps.executeUpdate();


            // TODO: Update a student
            String updateQuery = "UPDATE public.student SET age= ?  WHERE name = ?";
            PreparedStatement ps2 = connection.prepareStatement(updateQuery);

            ps2.setInt(1, 27);
            ps2.setString(2, "BMK");
            ps2.executeUpdate();

            // TODO: Delete a Student
            String deleteQuery = "DELETE FROM public.student WHERE name = ?";
            PreparedStatement ps3 = connection.prepareStatement(deleteQuery);

            ps3.setString(1, "Aksar");
            ps3.executeUpdate();

            // Fetch all rows
            Statement statement = connection.createStatement();

            String selectAllQuery = "SELECT rollno, name, age FROM public.student";
            ResultSet resultSet = statement.executeQuery(selectAllQuery);

            // 5. Process Result
            while (resultSet.next()) {
                int id = resultSet.getInt("rollno");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");

                System.out.println(id + " - " + name + " (" + age + ")");
            }



            // 6. Close Connection
            resultSet.close();
            statement.close();
//            ps.close();
            ps2.close();
            connection.close();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}