/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.data;

import java.time.LocalDate;

public class Cliente {
    private int id;
    private String identificacion;
    private String nombreCompleto;
    private LocalDate fechaNacimiento;
    private boolean kycVerificado;

    public Cliente() {}
    public Cliente(int id){ this.id=id; }

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getIdentificacion(){return identificacion;} public void setIdentificacion(String i){this.identificacion=i;}
    public String getNombreCompleto(){return nombreCompleto;} public void setNombreCompleto(String n){this.nombreCompleto=n;}
    public LocalDate getFechaNacimiento(){return fechaNacimiento;} public void setFechaNacimiento(LocalDate f){this.fechaNacimiento=f;}
    public boolean isKycVerificado(){return kycVerificado;} public void setKycVerificado(boolean k){this.kycVerificado=k;}
}