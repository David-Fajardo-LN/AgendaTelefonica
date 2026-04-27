/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

public class Telefono { 
    private int numero; 
    private String tipo;
    private Persona persona;
    private OperadoraTelefonica operadoraTelefonica;
    
    public Telefono(){}
    public Telefono(int numero, String tipo){
        this.numero=numero; 
        this.tipo=tipo;}
    
    public int getNumeroTelefono(){
        return numero;}
    public String getTipoTelefono(){
        return tipo;}
    
    public void setNumeroTelefono(int numero){
        this.numero=numero;}
    public void setTipoTelefono(String tipo){
        this.tipo=tipo;}
    
    public String toString(){
        String valor = "Numero:"+numero+"\n";
        valor += "Tipo:"+tipo+"\n";
        valor += "Datos Persona:"+ persona.toString() + "\n";
        valor += "Datos Operadora Telefonica:" + operadoraTelefonica.toString()+"\n";
        return valor;}
}
