package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

import models.Clientes;

public class ClienteDAO {
    private final Connection connectionClientes;

    public ClienteDAO(Connection connection) {
        this.connectionClientes = connection;
    }

    public void inserirCliente(Clientes clientes) throws SQLException {
        
         String sql = "insert into clientes (nome , endereco, cpf , tel) values (?,?,?,?);";
        
        PreparedStatement statement = connectionClientes.prepareStatement(sql);  
        statement.setString(1, clientes.getNome());
        statement.setString(2, clientes.getEndereco());
        statement.setString(3, clientes.getCpf());
        statement.setString(4, clientes.getTel());
        statement.execute();
     
    }

   public Clientes localizarCliente(Clientes cliente) throws SQLException {
    String sql = "SELECT * FROM clientes WHERE nome = ? and endereco = ? and cpf = ? and tel = ?";
    
    
    PreparedStatement stmt = connectionClientes.prepareStatement(sql);
    stmt.setString(1, cliente.getNome());
    stmt.setString(2, cliente.getEndereco());
    stmt.setString(3, cliente.getCpf());
    stmt.setString(4, cliente.getTel());
    ResultSet rs = stmt.executeQuery();
    
    

    if (rs.next()) {
        String nome = rs.getString("nome");
        String endereco = rs.getString("endereco");
        String cpf = rs.getString("cpf");
        String tel = rs.getString("tel");
        return new Clientes(nome, endereco, cpf ,tel);
    }
    
   
    return null; 
        
}
   
   

    
    
    }

