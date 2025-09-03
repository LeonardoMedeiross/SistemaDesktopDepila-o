/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.ClienteDAO;
import dao.Conexao;
import dao.ConexaoCliente;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import models.Clientes;
import view.jifClientes;

/**
 *
 * @author leo-s
 */
public class ClienteController {
    private jifClientes view;

    public ClienteController(jifClientes view) {
        this.view = view;
    }

   public void procurarCliente() throws SQLException {
    String nome = view.getTxtClienteNome().getText();
    String endereco = view.getTxtClienteEndereco().getText();
   

    Clientes clienteBusca = new Clientes(nome, endereco , "",""); 
    
    Connection conexao = new Conexao().getConnection();
    ClienteDAO dao = new ClienteDAO(conexao);
    Clientes clienteRetorno = dao.localizarCliente(clienteBusca);
    
    if (clienteRetorno != null) {
        
        view.getTxtClienteNome().setText(clienteRetorno.getNome());
        view.getTxtClienteEndereco().setText(clienteRetorno.getEndereco());
        view.getTxtClienteCpf().setText(clienteRetorno.getCpf());
        view.getTxtClienteTel().setText(clienteRetorno.getTel());
    } else {
        JOptionPane.showMessageDialog(null, "Cliente não encontrado!");
    }
}

    
    
    
}
