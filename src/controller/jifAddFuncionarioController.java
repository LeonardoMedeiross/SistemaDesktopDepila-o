/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.Conexao;
import dao.UsuarioDAO;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import models.Usuario;
import view.jifAddFuncionario;

/**
 *
 * @author leo-s
 */
public class jifAddFuncionarioController {
    
    private jifAddFuncionario view; 

    public jifAddFuncionarioController(jifAddFuncionario aThis) {
        this.view = aThis;
    }
    
    public void salvaFuncionario(){
        
        
       
               
    
        String usuario =  view.getTxtFuncionarioAdd().getText();  
        String senha = view.getjSenha().getText();
        
        Usuario funcionario = new Usuario(usuario, senha);
        try {
            Connection conexao = new Conexao().getConnection();
            UsuarioDAO dao = new UsuarioDAO(conexao);
            dao.insert(funcionario);
            
            JOptionPane.showMessageDialog(null, "Usuario salvo com sucesso !! ");
        } catch (SQLException ex) {
            Logger.getLogger(jifAddFuncionario.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
