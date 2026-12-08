package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Aluguel;
import model.bean.Cliente;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Aluno
 */
public class AluguelDAO {
    public void create(Aluguel a){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "INSERT INTO aluguel(valor, id_Cliente) VALUES(?,?)";
            stmt = con.prepareStatement(query);
            stmt.setDouble(1, a.getValor());
            stmt.setInt(2, a.getCliente().getId_cliente());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Aluguel Cadastrado Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Aluguel. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    
   public ArrayList<Aluguel> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Aluguel> listaAluguel = new ArrayList();
        
        try{
          String query = "SELECT * FROM aluguel";
          stmt = con.prepareStatement(query);
          
          rs = stmt.executeQuery();
          
          while(rs.next()){
              Aluguel a = new Aluguel();
              a.setId_alugel(rs.getInt("id_aluguel"));
              a.setValor(rs.getInt("valor"));
              
              
              //definir o atributo da fk
              ClienteDAO daoCliente = new ClienteDAO();
              Cliente c = daoCliente.read(rs.getInt("id_cliente"));
              a.setCliente(c);
              
              listaAluguel.add(a);
              
          }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Aluguel. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaAluguel;
    }
   public Aluguel read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        
        try{
            String query = "SELECT * FROM Aluguel WHERE id_aluguel = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if(rs.next()){
              Aluguel a = new Aluguel();
              a.setId_alugel(rs.getInt("id_aluguel"));
              a.setValor(rs.getInt("valor"));
                
              //definir o atributo da fk
              ClienteDAO daoCliente = new ClienteDAO();
              Cliente c = daoCliente.read(rs.getInt("id_cliente"));
              a.setCliente(c);
                
                return a;

            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao procurar Aluguel. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }
   public void update(Aluguel a){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE aluguel" 
                    + " SET valor = ?,  id_cliente = ?"
                    + " WHERE id_aluguel = ? ";
            stmt = con.prepareStatement(query);
            stmt.setDouble(1, a.getValor());
            stmt.setInt(2, a.getCliente().getId_cliente());
            stmt.setInt(3, a.getId_alugel());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Aluguel Atualizao Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao Atualizar Aluguel. Erro: " 
                                                + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
   public void destroy(Aluguel a){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "DELETE FROM aluguel WHERE id_aluguel = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, a.getId_alugel());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Aluguel Excluido Com Sucesso! ");     
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Aluguel. Erro: " 
                                                + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
        
    }
    
}
