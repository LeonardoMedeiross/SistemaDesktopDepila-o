/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author leo-s
 */
public class ConexaoCliente {
    public Connection getConnection() throws SQLException{
    Connection conexaoClientes = DriverManager.getConnection("jdbc:postgresql://localhost:5432/clientes/dbcrys", "postgres","postgres");
    return conexaoClientes ;
    }
    
}
