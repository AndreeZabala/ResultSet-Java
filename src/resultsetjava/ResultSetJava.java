package resultsetjava;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ResultSetJava {

    public static void main(String[] args) {

        try {

            Connection conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/escuela",
                    "root",
                    "2023347"
            );

            Statement stmt = conexion.createStatement();

            ResultSet rs = stmt.executeQuery(
                    "SELECT * FROM estudiantes"
            );

            System.out.println("LISTA DE ESTUDIANTES");

            while (rs.next()) {

                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");

                System.out.println(
                        id + " - " + nombre + " - " + edad
                );
            }

            rs.close();
            stmt.close();
            conexion.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}