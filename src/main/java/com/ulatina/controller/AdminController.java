/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.controller;

import com.ulatina.data.Cliente;
import com.ulatina.data.Cuenta;
import com.ulatina.service.Servicio;
import com.ulatina.service.ServicioCuenta;
import com.ulatina.service.ServicioCliente;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;

@Named @SessionScoped
public class AdminController implements Serializable {
    Servicio servicio = new Servicio(){};
    ServicioCliente sc = new ServicioCliente();
    ServicioCuenta svcCuenta = new ServicioCuenta();

    private List<Cliente> clientes = new ArrayList<>();
    private Cliente nuevoCliente = new Cliente();
    private Cuenta nuevaCuenta = new Cuenta();

    @PostConstruct public void init(){ clientes = sc.listar(); }

    public void crearCliente(){
        try { sc.crear(nuevoCliente); clientes = sc.listar(); nuevoCliente = new Cliente();
              FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("Cliente creado",""));
        } catch (Exception e){ FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error",e.getMessage())); }
    }

    public void crearCuenta(int idCliente){
        try {
            nuevaCuenta.setIdCliente(idCliente);
            nuevaCuenta.setEstado("ACTIVA");
            if(nuevaCuenta.getSaldo()==null) nuevaCuenta.setSaldo(BigDecimal.ZERO);
            svcCuenta.crearCuenta(nuevaCuenta);
            nuevaCuenta = new Cuenta();
            FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("Cuenta creada",""));
        } catch (Exception e){ FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error",e.getMessage())); }
    }

    // getters/setters
    public List<Cliente> getClientes(){return clientes;}
    public Cliente getNuevoCliente(){return nuevoCliente;} public void setNuevoCliente(Cliente c){this.nuevoCliente=c;}
    public Cuenta getNuevaCuenta(){return nuevaCuenta;} public void setNuevaCuenta(Cuenta c){this.nuevaCuenta=c;}
}
