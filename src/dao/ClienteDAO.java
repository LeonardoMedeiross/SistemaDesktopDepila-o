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
        
         String sql = "insert into clientes (nome , endereco, cpf , tel) values ('"+ clientes.getNome() + "' , '"+ clientes.getEndereco()+"' , '"+ clientes.getCpf() + "', '"+ clientes.getTel()+ "');";
        
        PreparedStatement statement = connectionClientes.prepareStatement(sql);  
        statement.execute();
        
             connectionClientes.close();
     
    }

   public Clientes localizarCliente(Clientes cliente) throws SQLException {
    String sql = "SELECT * FROM clientes WHERE nome = '" + cliente.getNome() + "'";
    String sqlEndereco = "SELECT * FROM clientes WHERE endereco = '" + cliente.getEndereco()+ "'";
    
    PreparedStatement stmt = connectionClientes.prepareStatement(sql);
    ResultSet rs = stmt.executeQuery();
    
    PreparedStatement stmtEndereco = connectionClientes.prepareStatement(sqlEndereco);
    ResultSet rsEndereco = stmtEndereco.executeQuery();

    if (rs.next()) {
        String nome = rs.getString("nome");
        String endereco = rs.getString("endereco");
        String cpf = rs.getString("cpf");
        String tel = rs.getString("tel");
        return new Clientes(nome, endereco, cpf ,tel);
    }
    
    if (rsEndereco.next()) {
        String nome = rs.getString("nome");
        String endereco = rs.getString("endereco");
        String cpf = rs.getString("cpf");
        String tel = rs.getString("tel");
        return new Clientes(nome, endereco, cpf ,tel);
    }
    return null; 
        
}
   
   

    
    
    }

