/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.ClienteDAO;
import dao.Conexao;
import dao.UsuarioDAO;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import models.Usuario;
import view.LoginView;
import view.TelaPrincipal;


/**
 *
 * @author leo-s
 */
public class LoginController {
    private LoginView view ;

    public LoginController(LoginView view) {
        this.view = view;
    }

    public void autenticar() throws SQLException {
        String login = view.getjTextFieldUsuario().getText();
        String senha = view.getjPasswordFieldSenha().getText();
        
        Usuario usuarioAutenticar = new Usuario(login, senha);
        
        Connection conexao = new Conexao().getConnection();
        UsuarioDAO dao = new UsuarioDAO(conexao);
        boolean exist = dao.existePorUsuarioSenha(usuarioAutenticar);
        
        
        if(exist){
        TelaPrincipal principal = new TelaPrincipal() ;
        principal.setVisible(true);
        }else {
            JOptionPane.showMessageDialog(view,"Funcionario ou senha incorretos");
        }
    }
   
    
}
