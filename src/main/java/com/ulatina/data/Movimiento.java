/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Movimiento {
    private int id;
    private int idCuenta;
    private LocalDateTime fecha;
    private BigDecimal monto;     // +depósito, -retiro
    private String descripcion;
    private String referencia;    // única

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public int getIdCuenta(){return idCuenta;} public void setIdCuenta(int i){this.idCuenta=i;}
    public LocalDateTime getFecha(){return fecha;} public void setFecha(LocalDateTime f){this.fecha=f;}
    public BigDecimal getMonto(){return monto;} public void setMonto(BigDecimal m){this.monto=m;}
    public String getDescripcion(){return descripcion;} public void setDescripcion(String d){this.descripcion=d;}
    public String getReferencia(){return referencia;} public void setReferencia(String r){this.referencia=r;}
}