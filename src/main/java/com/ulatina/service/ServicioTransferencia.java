/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */package com.ulatina.service;

import com.ulatina.data.Cuenta;
import com.ulatina.data.Movimiento;
import com.ulatina.data.Transferencia;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.UUID;

public class ServicioTransferencia extends Servicio {
    private final ServicioCuenta sc = new ServicioCuenta();
    private final ServicioMovimiento sm = new ServicioMovimiento();

    public String transferirInterna(String nOri, String nDest, BigDecimal monto, String desc){
        PreparedStatement ps=null;
        try{
            Cuenta ori = sc.obtenerPorNumero(nOri);
            Cuenta dst = sc.obtenerPorNumero(nDest);
            if(ori==null || dst==null) throw new IllegalArgumentException("Cuenta inválida");
            if(ori.getSaldo().compareTo(monto)<0) throw new IllegalArgumentException("Saldo insuficiente");

            conectarBD();
            getConexion().setAutoCommit(false);

            sc.actualizarSaldo(ori.getId(), ori.getSaldo().subtract(monto));
            sc.actualizarSaldo(dst.getId(), dst.getSaldo().add(monto));

            String ref = UUID.randomUUID().toString().replace("-","");
            Movimiento m1=new Movimiento(); m1.setIdCuenta(ori.getId()); m1.setMonto(monto.negate());
            m1.setDescripcion("Transf. a "+nDest+" - "+desc); m1.setReferencia(ref); m1.setFecha(LocalDateTime.now());
            sm.registrar(m1);

            Movimiento m2=new Movimiento(); m2.setIdCuenta(dst.getId()); m2.setMonto(monto);
            m2.setDescripcion("Transf. de "+nOri+" - "+desc); m2.setReferencia(ref); m2.setFecha(LocalDateTime.now());
            sm.registrar(m2);

            ps = getConexion().prepareStatement(
                "INSERT INTO transferencias(idCuentaOrigen,idCuentaDestino,tipo,estado,monto,fecha,comprobante) VALUES(?,?,?,?,?,?,?)");
            ps.setInt(1, ori.getId()); ps.setInt(2, dst.getId()); ps.setString(3,"INTERNA");
            ps.setString(4,"CONFIRMADA"); ps.setBigDecimal(5, monto);
            ps.setTimestamp(6, Timestamp.valueOf(LocalDateTime.now())); ps.setString(7, ref);
            ps.executeUpdate();

            getConexion().commit();
            return ref;
        }catch(Exception e){
            try{ if(getConexion()!=null) getConexion().rollback(); }catch(Exception ignored){}
            throw new RuntimeException(e.getMessage(), e);
        }finally{
            try{ if(getConexion()!=null) getConexion().setAutoCommit(true);}catch(Exception ignored){}
            cerrarPreparedStatement(ps); cerrarConexion();
        }
    }

    public String transferirSinpe(String nOri, String ibanDestino, BigDecimal monto){
        // Stub: descuenta y deja CONFIRMADA con comprobante
        return transferirInterna(nOri, nOri /*mismo origen para registrar salida*/, monto,
                "SINPE hacia "+ibanDestino);
    }
}
