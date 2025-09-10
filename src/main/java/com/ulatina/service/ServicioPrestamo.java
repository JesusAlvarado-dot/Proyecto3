/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.service;
import com.ulatina.data.Prestamo;
import java.sql.*; import java.util.*;

public class ServicioPrestamo extends Servicio{
    public List<Prestamo> listarPorCliente(int idCliente){
        List<Prestamo> list=new ArrayList<>(); PreparedStatement ps=null; ResultSet rs=null;
        try{ conectarBD();
            ps=getConexion().prepareStatement("SELECT * FROM prestamos WHERE idCliente=?");
            ps.setInt(1,idCliente); rs=ps.executeQuery();
            while(rs.next()){ Prestamo p=new Prestamo();
                p.setId(rs.getInt("id")); p.setIdCliente(rs.getInt("idCliente"));
                p.setMonto(rs.getBigDecimal("monto")); p.setPlazoMeses(rs.getInt("plazoMeses"));
                p.setTasaAnual(rs.getBigDecimal("tasaAnual")); p.setEstado(rs.getString("estado"));
                list.add(p);
            }
        }catch(Exception e){ e.printStackTrace();
        }finally{ cerrarResultSet(rs); cerrarPreparedStatement(ps); cerrarConexion(); }
        return list;
    }
}
