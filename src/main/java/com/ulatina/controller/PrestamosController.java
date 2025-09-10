/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.controller;
import com.ulatina.data.Prestamo; import com.ulatina.service.Servicio; import com.ulatina.service.ServicioPrestamo;
import jakarta.enterprise.context.SessionScoped; import jakarta.inject.Named; import java.io.Serializable; import java.util.*;

@Named @SessionScoped
public class PrestamosController implements Serializable {
    Servicio servicio=new Servicio(){};
    ServicioPrestamo sp=new ServicioPrestamo();
    private List<Prestamo> prestamos=new ArrayList<>();
    public void cargar(int idCliente){ prestamos=sp.listarPorCliente(idCliente); servicio.redireccionar("/prestamos.xhtml"); }
    public List<Prestamo> getPrestamos(){return prestamos;}
}

