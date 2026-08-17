/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio15;

/**
 *
 * @author Zarter
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConexionDB {
    
     public static void main(String[] args) {
         // Conexión usando Windows Authentication (sin usuario ni contraseña)
        String url = "jdbc:sqlserver://localhost\\MSSQLLocalDB;databaseName=TiendaPedidos;integratedSecurity=true;encrypt=true;trustServerCertificate=true";

        try (Connection conn = DriverManager.getConnection(url)) {
            System.out.println("✔ Conexión establecida con la base de datos TiendaPedidos (LocalDB)");
        } catch (SQLException e) {
            System.out.println("✘ Error al conectar: " + e.getMessage());
        }
    }
    
}
