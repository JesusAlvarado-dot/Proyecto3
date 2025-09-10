/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.service;
import com.ulatina.data.Movimiento; import java.sql.*; import java.util.*;

public class ServicioReporte extends Servicio{
    public java.util.List<Movimiento> movimientosDeCuenta(int idCuenta){
        List<Movimiento> list=new ArrayList<>(); PreparedStatement ps=null; ResultSet rs=null;
        try{ conectarBD();
            ps=getConexion().prepareStatement("SELECT * FROM movimientos WHERE idCuenta=? ORDER BY fecha DESC");
            ps.setInt(1,idCuenta); rs=ps.executeQuery();
            while(rs.next()){ Movimiento m=new Movimiento();
                m.setId(rs.getInt("id")); m.setIdCuenta(rs.getInt("idCuenta"));
                m.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                m.setMonto(rs.getBigDecimal("monto")); m.setDescripcion(rs.getString("descripcion"));
                m.setReferencia(rs.getString("referencia")); list.add(m);
            }
        }catch(Exception e){ e.printStackTrace();
        }finally{ cerrarResultSet(rs); cerrarPreparedStatement(ps); cerrarConexion(); }
        return list;
    }
}
