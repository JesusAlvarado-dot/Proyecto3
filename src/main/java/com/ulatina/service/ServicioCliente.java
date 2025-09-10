/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.service;

import com.ulatina.data.Cliente;
import java.sql.*; import java.util.*;

public class ServicioCliente extends Servicio {

    public void crear(Cliente c) throws ClassNotFoundException {
        PreparedStatement ps=null;
        try{ conectarBD();
            ps=getConexion().prepareStatement("INSERT INTO clientes(identificacion,nombreCompleto,kycVerificado) VALUES(?,?,?)");
            ps.setString(1,c.getIdentificacion()); ps.setString(2,c.getNombreCompleto()); ps.setBoolean(3,false);
            ps.executeUpdate();
        }catch(Exception e){ e.printStackTrace();
        }finally{ cerrarPreparedStatement(ps); cerrarConexion(); }
    }

    public List<Cliente> listar(){
        List<Cliente> list=new ArrayList<>(); PreparedStatement ps=null; ResultSet rs=null;
        try{ conectarBD();
            ps=getConexion().prepareStatement("SELECT * FROM clientes ORDER BY id DESC");
            rs=ps.executeQuery();
            while(rs.next()){
                Cliente c=new Cliente();
                c.setId(rs.getInt("id"));
                c.setIdentificacion(rs.getString("identificacion"));
                c.setNombreCompleto(rs.getString("nombreCompleto"));
                c.setKycVerificado(rs.getBoolean("kycVerificado"));
                list.add(c);
            }
        }catch(Exception e){ e.printStackTrace();
        }finally{ cerrarResultSet(rs); cerrarPreparedStatement(ps); cerrarConexion(); }
        return list;
    }
}
