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
import model.bean.Imovel;
import model.bean.Proprietario;


/**
 *Imovel
 * @author Aluno
 */
public class ImovelDAO {
   public void create(Imovel i){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "INSERT INTO imovel(tipo_imovel, endereco, id_proprietario) VALUES(?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, i.getTipo_imovel());
            stmt.setString(2, i.getEndereco());
            stmt.setInt(3, i.getProprietario().getId_proprietario());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Imovel Cadastrado Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Imovel. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
   public ArrayList<Imovel> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Imovel> listaImovel = new ArrayList();
        
        try{
          String query = "SELECT * FROM imovel";
          stmt = con.prepareStatement(query);
          
          rs = stmt.executeQuery();
          
          while(rs.next()){
              Imovel i = new Imovel();
              i.setId_imovel(rs.getInt("id_imovel"));
              i.setTipo_imovel(rs.getString("tipo_imovel"));
              i.setEndereco(rs.getString("Endereco"));
              
              //definir o atributo da fk
              ProprietarioDAO daoProprietario = new ProprietarioDAO();
              Proprietario p = daoProprietario.read(rs.getInt("id_proprietario"));
              i.setProprietario(p);
              
              listaImovel.add(i);
              
          }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar imovel. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaImovel;
    }
   public Imovel read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        
        try{
            String query = "SELECT * FROM imovel WHERE id_imovel = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if(rs.next()){
                Imovel i = new Imovel();
                i.setId_imovel(rs.getInt("id_imovel"));
                i.setTipo_imovel(rs.getString("tipo_imovel"));
                i.setEndereco(rs.getString("Endereco"));
                
                //definir o atributo da fk
              ProprietarioDAO daoProprietario = new ProprietarioDAO();
              Proprietario p = daoProprietario.read(rs.getInt("id_proprietario"));
              i.setProprietario(p);
                
                return i;

            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao procurar imovel. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }
   public void update(Imovel i){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE imovel" 
                    + " SET tipo_imovel = ?, endereco = ?, id_proprietario = ?"
                    + " WHERE id_imovel = ? ";
            stmt = con.prepareStatement(query);
            stmt.setString(1, i.getTipo_imovel());
            stmt.setString(2, i.getEndereco());
            stmt.setInt(3, i.getProprietario().getId_proprietario());
            stmt.setInt(4, i.getId_imovel());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Imovel Atualizao Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao Atualizar Imovel. Erro: " 
                                                + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
   public void destroy(Imovel i){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "DELETE FROM imovel WHERE id_imovel = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, i.getId_imovel());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "imovel Excluido Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir imovel. Erro: " 
                                                + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
}
