/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulatina.service;

import com.ulatina.data.Cuenta;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class ServicioCuenta extends Servicio {

    public void crearCuenta(Cuenta c) throws ClassNotFoundException {
        PreparedStatement ps=null;
        try{
            conectarBD();
            String sql="INSERT INTO cuentas(numero,moneda,saldo,estado,idCliente) VALUES(?,?,?,?,?)";
            ps=getConexion().prepareStatement(sql);
            ps.setString(1,c.getNumero());
            ps.setString(2,c.getMoneda());
            ps.setBigDecimal(3,c.getSaldo());
            ps.setString(4,c.getEstado());
            ps.setInt(5,c.getIdCliente());
            ps.executeUpdate();
        }catch(Exception e){ e.printStackTrace();
        }finally{ cerrarPreparedStatement(ps); cerrarConexion(); }
    }

    public List<Cuenta> listarPorCliente(int idCliente){
        List<Cuenta> list=new ArrayList<>(); PreparedStatement ps=null; ResultSet rs=null;
        try{
            conectarBD();
            ps=getConexion().prepareStatement("SELECT * FROM cuentas WHERE idCliente=?");
            ps.setInt(1,idCliente); rs=ps.executeQuery();
            while(rs.next()){
                Cuenta c=new Cuenta();
                c.setId(rs.getInt("id"));
                c.setNumero(rs.getString("numero"));
                c.setMoneda(rs.getString("moneda"));
                c.setSaldo(rs.getBigDecimal("saldo"));
                c.setEstado(rs.getString("estado"));
                c.setIdCliente(rs.getInt("idCliente"));
                list.add(c);
            }
        }catch(Exception e){ e.printStackTrace();
        }finally{ cerrarResultSet(rs); cerrarPreparedStatement(ps); cerrarConexion(); }
        return list;
    }

    public Cuenta obtenerPorNumero(String numero){
        PreparedStatement ps=null; ResultSet rs=null;
        try{
            conectarBD();
            ps=getConexion().prepareStatement("SELECT * FROM cuentas WHERE numero=?");
            ps.setString(1, numero); rs=ps.executeQuery();
            if(rs.next()){
                return new Cuenta(
                    rs.getInt("id"), rs.getString("numero"), rs.getString("moneda"),
                    rs.getBigDecimal("saldo"), rs.getString("estado"), rs.getInt("idCliente"));
            }
        }catch(Exception e){ e.printStackTrace();
        }finally{ cerrarResultSet(rs); cerrarPreparedStatement(ps); cerrarConexion(); }
        return null;
    }

    public void actualizarSaldo(int idCuenta, BigDecimal nuevoSaldo){
        PreparedStatement ps=null;
        try{
            conectarBD();
            ps=getConexion().prepareStatement("UPDATE cuentas SET saldo=? WHERE id=?");
            ps.setBigDecimal(1, nuevoSaldo); ps.setInt(2, idCuenta); ps.executeUpdate();
        }catch(Exception e){ e.printStackTrace();
        }finally{ cerrarPreparedStatement(ps); cerrarConexion(); }
    }
}
