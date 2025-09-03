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
   
       
         String sql = "INSERT INTO usuario (usuario, senha) VALUES ('"+ usuario.getNome() +"', '"+ usuario.getSenha() +"');";
        
        PreparedStatement statement = conexao.prepareStatement(sql);  
        statement.execute();
        
       
     
    }
    
    public boolean existePorUsuarioSenha(Usuario usuarioAutenticar) throws SQLException {
    String sql = "SELECT * FROM usuario WHERE usuario = '" + usuarioAutenticar.getNome() + 
                 "' AND senha = '" + usuarioAutenticar.getSenha() + "'";
    PreparedStatement statement = conexao.prepareStatement(sql);
    statement.execute();
    ResultSet resul = statement.getResultSet();
    return resul.next();
}

       
    }
    
        

