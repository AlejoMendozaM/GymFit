/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author usuario
 */
public class Clase {
    private ArrayList <Socio> inscritos;
    private ArrayList <Socio> listaDeEspera;
    private String codigo;
    private String nombre;
    private int cupo;

    public Clase(String codigo, String nombre, int cupo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cupo = cupo;
        inscritos = new ArrayList<>();
        listaDeEspera = new ArrayList<>();
        
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCupo() {
        return cupo;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }

    public ArrayList<Socio> getInscritos() {
        return inscritos;
    }

    public void setInscritos(ArrayList<Socio> inscritos) {
        this.inscritos = inscritos;
    }

    public ArrayList<Socio> getListaDeEspera() {
        return listaDeEspera;
    }

    public void setListaDeEspera(ArrayList<Socio> listaDeEspera) {
        this.listaDeEspera = listaDeEspera;
    }
    
    
    
}
