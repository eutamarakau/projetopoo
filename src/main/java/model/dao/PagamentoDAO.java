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
import model.bean.Aluguel;
import model.bean.Pagamento;

/**
 * Pagamento
 * @author kauto
 */
public class PagamentoDAO {

    public void create(Pagamento p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO pagamento(valor, forma_pag, status, id_aluguel) VALUES(?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setDouble(1, p.getValor());
            stmt.setString(2, p.getForma_pag());
            stmt.setString(3, p.getStatus());
            stmt.setInt(4, p.getAluguel().getId_alugel());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Pagamento Cadastrado Com Sucesso! ");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Pagamento. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Pagamento> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Pagamento> listaPagamento = new ArrayList();

        try {
            String query = "SELECT * FROM pagamento";
            stmt = con.prepareStatement(query);

            rs = stmt.executeQuery();

            while (rs.next()) {
                Pagamento p = new Pagamento();
                p.setId_pagamento(rs.getInt("id_pagamento"));
                p.setValor(rs.getDouble("valor"));
                p.setForma_pag(rs.getString("forma_pag"));
                p.setStatus(rs.getString("status"));

                //definir o atributo da fk
                AluguelDAO daoAluguel = new AluguelDAO();
                Aluguel a = daoAluguel.read(rs.getInt("id_aluguel"));
                p.setAluguel(a);

                listaPagamento.add(p);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao listar pagamentos. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaPagamento;
    }

    public Pagamento read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM pagamento WHERE id_pagamento = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if (rs.next()) {
                Pagamento p = new Pagamento();
                p.setId_pagamento(rs.getInt("id_pagamento"));
                p.setValor(rs.getDouble("valor"));
                p.setForma_pag(rs.getString("forma_pag"));
                p.setStatus(rs.getString("status"));

                //definir o atributo da fk
                AluguelDAO daoAluguel = new AluguelDAO();
                Aluguel a = daoAluguel.read(rs.getInt("id_aluguel"));
                p.setAluguel(a);

                return p;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao procurar pagamento. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }

    public void update(Pagamento p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE pagamento"
                    + " SET valor = ?, forma_pag = ?, status = ?, id_aluguel = ?"
                    + " WHERE id_pagamento = ? ";
            stmt = con.prepareStatement(query);
            stmt.setDouble(1, p.getValor());
            stmt.setString(2, p.getForma_pag());
            stmt.setString(3, p.getStatus());
            stmt.setInt(4, p.getAluguel().getId_alugel());
            stmt.setInt(5, p.getId_pagamento());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Pagamento Atualizado Com Sucesso! ");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao Atualizar Pagamento. Erro: "
                    + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(Pagamento p) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM pagamento WHERE id_pagamento = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, p.getId_pagamento());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Pagamento Excluido Com Sucesso! ");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir pagamento. Erro: "
                    + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}