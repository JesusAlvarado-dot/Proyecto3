package com.ulatina.data;


import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;



/**
 *
 * @author SC
 */
public class Usuario {
    private int id;
    private String username;
    private String password;   // para demo (⚠️ en prod: hash!)
    private String rol;        // "ADMIN" | "CLIENTE"
    private Integer idCliente; // nullable

    public Usuario() {}
    public Usuario(int id, String username, String password, String rol, Integer idCliente) {
        this.id = id; this.username = username; this.password = password; this.rol = rol; this.idCliente = idCliente;
    }
    public int getId(){return id;}           public void setId(int id){this.id=id;}
    public String getUsername(){return username;} public void setUsername(String u){this.username=u;}
    public String getPassword(){return password;} public void setPassword(String p){this.password=p;}
    public String getRol(){return rol;}       public void setRol(String r){this.rol=r;}
    public Integer getIdCliente(){return idCliente;} public void setIdCliente(Integer i){this.idCliente=i;}
}