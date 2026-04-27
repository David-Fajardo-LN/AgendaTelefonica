/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import java.util.Date;
import java.util.Scanner;
public class Persona {
    private String cedula;
    private String nombre;
    private Date fechaNc;
    
    public Persona(){}
    public Persona(String cedula, String nombre, Date fechaNc){
        this.cedula= cedula;
        this.nombre=nombre;
        this.fechaNc=fechaNc; 
    } 
    
    public String getCedulaPersona(){
        return cedula;}
    public String getNombrePersona(){
        return nombre;}
    public Date getFechaNcPersona(){
        return fechaNc;}
    
    public void setCedulaPersona(String cedula){
        this.cedula= cedula;}
    public void setNombrepersona(String nombre){
        this.nombre= nombre;}
    public void setFechaNcPersona(Date fechaNc){
        this.fechaNc=fechaNc;}
    
    public int calcularEdadpersona(Date fechaActual){
        int edad = fechaActual.getYear()-fechaNc.getYear();
        return edad;
    }
    public String toString(){
        String valor= "\tCedula:"+cedula+"\n";
        valor += "\tNombre:"+nombre+"\n";
        valor +="\tFecha de Nacmimiento"+fechaNc.getDate()+"/"+(fechaNc.getMonth()+1)+"/"+(fechaNc.getYear()+1900);
        return valor;}   
} 