/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.controller;

import com.ulatina.data.Cuenta;
import com.ulatina.service.Servicio;
import com.ulatina.service.ServicioCuenta;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.*;

@Named @SessionScoped
public class CuentasController implements Serializable {
    Servicio servicio = new Servicio(){};
    ServicioCuenta servicioCuenta = new ServicioCuenta();

    private List<Cuenta> misCuentas = new ArrayList<>();
    private Cuenta seleccion;

    public void cargar(int idCliente){
        misCuentas = servicioCuenta.listarPorCliente(idCliente);
        servicio.redireccionar("/misCuentas.xhtml");
    }
    public List<Cuenta> getMisCuentas(){return misCuentas;}
    public Cuenta getSeleccion(){return seleccion;} public void setSeleccion(Cuenta c){this.seleccion=c;}
}