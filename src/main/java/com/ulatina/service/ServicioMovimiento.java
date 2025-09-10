/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.service;

import com.ulatina.data.Movimiento;
import java.sql.*;
import java.time.LocalDateTime;

public class ServicioMovimiento extends Servicio {
    public void registrar(Movimiento m){
        PreparedStatement ps=null;
        try{
            conectarBD();
            String sql="INSERT INTO movimientos(idCuenta,fecha,monto,descripcion,referencia) VALUES(?,?,?,?,?)";
            ps=getConexion().prepareStatement(sql);
            ps.setInt(1, m.getIdCuenta());
            ps.setTimestamp(2, Timestamp.valueOf(m.getFecha()!=null? m.getFecha(): LocalDateTime.now()));
            ps.setBigDecimal(3, m.getMonto());
            ps.setString(4, m.getDescripcion());
            ps.setString(5, m.getReferencia());
            ps.executeUpdate();
        }catch(Exception e){ e.printStackTrace();
        }finally{ cerrarPreparedStatement(ps); cerrarConexion(); }
    }
}
