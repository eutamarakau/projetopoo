/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;

/**
 *
 * @author Aluno
 */
public class Aluguel {
    private int id_alugel;
    private double valor;
    private Cliente cliente;

    public int getId_alugel() {
        return id_alugel;
    }

    public void setId_alugel(int id_alugel) {
        this.id_alugel = id_alugel;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
    

    //get e sert da associaçao
    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    
}
