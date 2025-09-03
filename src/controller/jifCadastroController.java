/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.sql.Date;
import view.jifCadastro ;
import models.Clientes ;
import dao.ClienteDAO ;
import dao.Conexao ;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import java.sql.Connection;

/**
 *
 * @author leo-s
 */
public class jifCadastroController {
    private jifCadastro view ;

    public jifCadastroController(jifCadastro view) {
        this.view = view;
    }

public void salvarCliente() {
    
    String endereco = view.getTxtClienteEndereco().getText();
    String nome = view.getTxtClienteNome().getText();
    String cpf = view.getTxtClienteCpf().getText();
    String tel = view.getTxtClienteTel().getText();

    
    Clientes clientes = new Clientes( nome, endereco, cpf ,tel);
    
    try {
        Connection conexao = new Conexao().getConnection();
        ClienteDAO dao = new ClienteDAO(conexao);
        dao.inserirCliente(clientes);
        
        JOptionPane.showMessageDialog(null, "Cliente salvo com sucesso !!");
    } catch (SQLException e) {
        Logger.getLogger(jifCadastro.class.getName()).log(Level.SEVERE, null, e);
        if(nome == null){
            JOptionPane.showMessageDialog(null, "Falta nome !!");
        }if(endereco == null){
        JOptionPane.showMessageDialog(null, "Falta o endereço !!");
        }
        if(cpf == null){
        JOptionPane.showMessageDialog(null, "Falta o cpf !!");
        }
        if(tel == null){
        JOptionPane.showMessageDialog(null, "Falta o telefone !!");
        }
        JOptionPane.showMessageDialog(null, "Cliente não Cadastrado !!");
    }
}


    
    
}
