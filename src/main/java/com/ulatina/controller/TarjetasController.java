/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.controller;
import com.ulatina.data.Tarjeta; import com.ulatina.service.Servicio; import com.ulatina.service.ServicioTarjeta;
import jakarta.enterprise.context.SessionScoped; import jakarta.inject.Named; import java.io.Serializable; import java.util.*;

@Named @SessionScoped
public class TarjetasController implements Serializable {
    Servicio servicio=new Servicio(){};
    ServicioTarjeta st=new ServicioTarjeta();
    private List<Tarjeta> tarjetas=new ArrayList<>();
    public void cargar(int idCliente){ tarjetas=st.listarPorCliente(idCliente); servicio.redireccionar("/tarjetas.xhtml"); }
    public List<Tarjeta> getTarjetas(){return tarjetas;}
}
