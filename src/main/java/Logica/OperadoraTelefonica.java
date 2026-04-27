/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import java.util.Date; 
import java.util.Scanner;

public class OperadoraTelefonica {
    private int codigo;
    private String nombre;
    
    public OperadoraTelefonica(){}
    public OperadoraTelefonica(int codigo, String nombre){
        this.codigo=codigo;
        this.nombre=nombre;}
    
    public int getCodigoOperadora(){
        return codigo;}
    public String getNombreOperadora(){
        return nombre;}
    
    public void setCodigoOperadora(int codigo){
        this.codigo=codigo;}
    public void setNombreOperadora(String nombre){
        this.nombre=nombre;}
    
    public String toString(){
        String valor ="\tCodigo:"+codigo+"\n"+"\tNombre:"+nombre;
        return valor;} 
}
