/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;


import java.sql.ResultSet;
import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Cliente;

/**
 *
 * @author Aluno
 */
public class ClienteDAO {
    public void create(Cliente c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "INSERT INTO cliente(nome, cpf, telefone, email) VALUES(?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getCpf());
            stmt.setString(3, c.getTelefone());
            stmt.setString(4, c.getEmail());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente Cadastrado Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Cliente. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
    public ArrayList<Cliente> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Cliente> listaClientes = new ArrayList();
        
        try{
          String query = "SELECT * FROM cliente";
          stmt = con.prepareStatement(query);
          
          rs = stmt.executeQuery();
          
          while(rs.next()){
              Cliente c = new Cliente();
              c.setId_cliente(rs.getInt("id_cliente"));
              c.setNome(rs.getString("nome"));
              c.setCpf(rs.getString("cpf"));
              c.setTelefone(rs.getString("Telefone"));
              c.setEmail(rs.getString("email"));
              
              listaClientes.add(c);
              
          }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Cliente. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaClientes;
    }
    
    public Cliente read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        
        try{
            String query = "SELECT * FROM cliente WHERE id_cliente = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if(rs.next()){
                Cliente c = new Cliente();
                c.setId_cliente(rs.getInt("id_cliente"));
                c.setNome(rs.getString("nome"));
                c.setCpf(rs.getString("cpf"));
                c.setTelefone(rs.getString("Telefone"));
                c.setEmail(rs.getString("email"));

                
                
                return c;

            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao procurar Cliente. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }
    
    public void update(Cliente c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE cliente" 
                    + " SET nome = ?, telefone = ?, cpf = ?, email = ?"
                    + " WHERE id_cliente = ? ";
            stmt = con.prepareStatement(query);
            stmt.setString(1, c.getNome());
            stmt.setString(3, c.getCpf());
            stmt.setString(2, c.getTelefone());
            stmt.setString(4, c.getEmail());
            stmt.setInt(5, c.getId_cliente());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente Atualizao Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao Atualizar Cliente. Erro: " 
                                                + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
    
    public void destroy(Cliente c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "DELETE FROM cliente WHERE id_cliente = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, c.getId_cliente());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente Excluido Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Cliente. Erro: " 
                                                + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
}
