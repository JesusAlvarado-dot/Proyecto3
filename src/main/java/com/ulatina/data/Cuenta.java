/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.data;

import java.math.BigDecimal;

public class Cuenta {
    private int id;
    private String numero;
    private String moneda; // CRC | USD
    private BigDecimal saldo;
    private String estado; // ACTIVA | BLOQUEADA | CERRADA
    private int idCliente;

    public Cuenta(){}
    public Cuenta(int id, String numero, String moneda, BigDecimal saldo, String estado, int idCliente){
        this.id=id; this.numero=numero; this.moneda=moneda; this.saldo=saldo; this.estado=estado; this.idCliente=idCliente;
    }
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getNumero(){return numero;} public void setNumero(String n){this.numero=n;}
    public String getMoneda(){return moneda;} public void setMoneda(String m){this.moneda=m;}
    public java.math.BigDecimal getSaldo(){return saldo;} public void setSaldo(java.math.BigDecimal s){this.saldo=s;}
    public String getEstado(){return estado;} public void setEstado(String e){this.estado=e;}
    public int getIdCliente(){return idCliente;} public void setIdCliente(int i){this.idCliente=i;}
}