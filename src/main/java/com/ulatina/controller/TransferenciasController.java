/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.controller;

import com.ulatina.service.Servicio;
import com.ulatina.service.ServicioTransferencia;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.math.BigDecimal;

@Named @SessionScoped
public class TransferenciasController implements Serializable {
    Servicio servicio = new Servicio(){};
    ServicioTransferencia servicioTransferencia = new ServicioTransferencia();

    private String cuentaOrigen;
    private String cuentaDestino;
    private String ibanDestino;
    private BigDecimal monto = BigDecimal.ZERO;
    private String descripcion;

    public void transferirInterna(){
        try{
            String comp = servicioTransferencia.transferirInterna(cuentaOrigen, cuentaDestino, monto, descripcion);
            FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_INFO,"OK","Comprobante: "+comp));
        }catch(Exception e){
            FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error",e.getMessage()));
        }
    }
    public void transferirSinpe(){
        try{
            String comp = servicioTransferencia.transferirSinpe(cuentaOrigen, ibanDestino, monto);
            FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_INFO,"SINPE","Comprobante: "+comp));
        }catch(Exception e){
            FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error",e.getMessage()));
        }
    }

    // getters/setters
    public String getCuentaOrigen(){return cuentaOrigen;} public void setCuentaOrigen(String s){this.cuentaOrigen=s;}
    public String getCuentaDestino(){return cuentaDestino;} public void setCuentaDestino(String s){this.cuentaDestino=s;}
    public String getIbanDestino(){return ibanDestino;} public void setIbanDestino(String s){this.ibanDestino=s;}
    public java.math.BigDecimal getMonto(){return monto;} public void setMonto(java.math.BigDecimal m){this.monto=m;}
    public String getDescripcion(){return descripcion;} public void setDescripcion(String d){this.descripcion=d;}
}
