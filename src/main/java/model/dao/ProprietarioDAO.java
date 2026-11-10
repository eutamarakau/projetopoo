/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Proprietario;

/**
 *
 * @author Aluno
 */
public class ProprietarioDAO {
    public void create(Proprietario c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "INSERT INTO proprietario(nome, telefone) VALUES(?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getTelefone());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Proprietario Cadastrado Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Proprietario. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
    public ArrayList<Proprietario> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Proprietario> listaProprietario = new ArrayList();
        
        try{
          String query = "SELECT * FROM proprietario";
          stmt = con.prepareStatement(query);
          
          rs = stmt.executeQuery();
          
          while(rs.next()){
              Proprietario p = new Proprietario();
              p.setId_proprietario(rs.getInt("id_proprietario"));
              p.setNome(rs.getString("nome"));
              p.setTelefone(rs.getString("Telefone"));
              
              listaProprietario.add(p);
              
          }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Proprietario. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaProprietario;
    }
    
    public Proprietario read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        
        try{
            String query = "SELECT * FROM proprietario WHERE id_proprietario = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if(rs.next()){
                Proprietario p = new Proprietario();
                p.setId_proprietario(rs.getInt("id_proprietario"));
                p.setNome(rs.getString("nome"));
                p.setTelefone(rs.getString("Telefone"));
                
                return p;

            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao procurar Proprietario. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }
            
    public void update(Proprietario p){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE Proprietario" 
                    + " SET nome = ?, telefone = ?"
                    + " WHERE id_Proprietario = ? ";
            stmt = con.prepareStatement(query);
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getTelefone());
            stmt.setInt(3, p.getId_proprietario());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Proprietario Atualizao Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao Atualizar Proprietario. Erro: " 
                                                + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
    public void destroy(Proprietario p){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "DELETE FROM proprietario WHERE id_proprietario = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, p.getId_proprietario());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Proprietario Excluido Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Proprietario. Erro: " 
                                                + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
    
}
