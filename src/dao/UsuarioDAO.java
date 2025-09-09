/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import models.Usuario;
import view.TelaPrincipal;
    
/**
 *
 * @author leo-s
 */
public class UsuarioDAO {
    private final  Connection conexao ;

    public UsuarioDAO(Connection conexao) {
        this.conexao = conexao;
    }
    
    public void insert (Usuario usuario) throws SQLException{
   
       
         String sql = "INSERT INTO usuario (usuario, senha) VALUES (? , ? );";
        
        PreparedStatement statement = conexao.prepareStatement(sql);  
        statement.setString(1, usuario.getNome());
        statement.setString(2, usuario.getSenha());
        statement.execute();
        
       
     
    }
    
    public boolean existePorUsuarioSenha(Usuario usuarioAutenticar) throws SQLException {
    String sql = "SELECT * FROM usuario WHERE usuario = ? and senha = ? ";
    PreparedStatement statement = conexao.prepareStatement(sql);
    statement.setString(1, usuarioAutenticar.getNome());
    statement.setString(2,usuarioAutenticar.getSenha());
    statement.execute();
    ResultSet resul = statement.getResultSet();
    return resul.next();
}

       
    }
    
        

