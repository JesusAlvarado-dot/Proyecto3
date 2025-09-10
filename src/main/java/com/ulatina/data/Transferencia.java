/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transferencia {
    private int id;
    private Integer idCuentaOrigen;
    private Integer idCuentaDestino; // null si SINPE
    private String tipo;             // INTERNA | SINPE
    private String estado;           // PENDIENTE | CONFIRMADA
    private BigDecimal monto;
    private LocalDateTime fecha;
    private String comprobante;

    // getters/setters...
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public Integer getIdCuentaOrigen(){return idCuentaOrigen;} public void setIdCuentaOrigen(Integer i){this.idCuentaOrigen=i;}
    public Integer getIdCuentaDestino(){return idCuentaDestino;} public void setIdCuentaDestino(Integer i){this.idCuentaDestino=i;}
    public String getTipo(){return tipo;} public void setTipo(String t){this.tipo=t;}
    public String getEstado(){return estado;} public void setEstado(String e){this.estado=e;}
    public java.math.BigDecimal getMonto(){return monto;} public void setMonto(java.math.BigDecimal m){this.monto=m;}
    public java.time.LocalDateTime getFecha(){return fecha;} public void setFecha(java.time.LocalDateTime f){this.fecha=f;}
    public String getComprobante(){return comprobante;} public void setComprobante(String c){this.comprobante=c;}
}
