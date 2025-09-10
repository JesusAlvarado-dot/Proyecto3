package com.ulatina.controller;

import com.ulatina.data.Usuario;
import com.ulatina.service.Servicio;
import com.ulatina.service.ServicioUsuario;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;

@Named @SessionScoped
public class LoginController implements Serializable {
    Servicio servicio = new Servicio(){};
    ServicioUsuario servicioUsuario = new ServicioUsuario();

    private String user;
    private String pass;
    private Usuario usuario;

    public void ingresar(){
        Usuario u = servicioUsuario.obtenerPorUsername(user);
        if(u==null || !pass.equals(u.getPassword())){ // ⚠️ usa hash en prod
            FacesContext.getCurrentInstance().addMessage(null,
              new FacesMessage(FacesMessage.SEVERITY_ERROR,"Credenciales inválidas",null));
            return;
        }
        this.usuario = u;
        if("ADMIN".equalsIgnoreCase(u.getRol())) servicio.redireccionar("/admin/adminDashboard.xhtml");
        else servicio.redireccionar("/indexCliente.xhtml");
    }
    public String salirConexion(){
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/login.xhtml?faces-redirect=true";
    }

    // getters/setters
    public String getUser(){return user;} public void setUser(String u){this.user=u;}
    public String getPass(){return pass;} public void setPass(String p){this.pass=p;}
    public Usuario getUsuario(){return usuario;}
}
    




