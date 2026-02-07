/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.gustavoalvesdev;

/**
 *
 * @author Gustavo
 */
public class Usuario {
    private String nome;
    private int pontos;
    private boolean moderador;
    
    public Usuario(String nome, int pontos) {
        this.pontos = pontos;
        this.nome = nome;
        this.moderador = false;
    }
    
    public String getNome() {
        return nome;
    }
    
    public int getPontos() {
        return pontos;
    }
    
    public void tornaModerador() {
        moderador = true;
    }
    
    public boolean isModerador() {
        return moderador;
    }
    
    @Override
    public String toString() {
        return getNome();
    }
}
