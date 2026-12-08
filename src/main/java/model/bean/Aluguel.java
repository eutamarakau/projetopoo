/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;

import java.util.Objects;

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

     @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Aluguel aluguel = (Aluguel) obj;
        return this.id_alugel == aluguel.id_alugel; // visto que id é um identificador único para o Genero
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_alugel); // Utiliza o mesmo campo de comparação
    }
    
    @Override
    public String toString() {
        return id_alugel + " - " + cliente.getNome();
    }
}
