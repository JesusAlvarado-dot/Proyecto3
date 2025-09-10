/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.service;
import com.ulatina.data.Tarjeta; import java.sql.*; import java.util.*;

public class ServicioTarjeta extends Servicio{
    public List<Tarjeta> listarPorCliente(int idCliente){
        List<Tarjeta> list=new ArrayList<>(); PreparedStatement ps=null; ResultSet rs=null;
        try{ conectarBD();
            ps=getConexion().prepareStatement("SELECT * FROM tarjetas WHERE idCliente=?");
            ps.setInt(1,idCliente); rs=ps.executeQuery();
            while(rs.next()){ Tarjeta t=new Tarjeta();
                t.setId(rs.getInt("id")); t.setIdCliente(rs.getInt("idCliente"));
                t.setNumero(rs.getString("numero")); t.setTipo(rs.getString("tipo"));
                t.setEstado(rs.getString("estado")); list.add(t);
            }
        }catch(Exception e){ e.printStackTrace();
        }finally{ cerrarResultSet(rs); cerrarPreparedStatement(ps); cerrarConexion(); }
        return list;
    }
}