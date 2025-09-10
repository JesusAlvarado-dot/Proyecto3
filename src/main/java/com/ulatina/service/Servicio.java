package com.ulatina.service;

import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.sql.*;

public abstract class Servicio {

    protected Connection conexion = null;

    private String host = "localhost";
    private String puerto = "3306";
    private String sid = "defaultdb";  // corregido
    private String usuario = "root";
    private String clave = "adminadmin";

    public void conectarBD() throws ClassNotFoundException, SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://" + host + ":" + puerto + "/" + sid + "?useSSL=false&serverTimezone=UTC";
            conexion = DriverManager.getConnection(url, usuario, clave);
            System.out.println("Conexión establecida a MySQL en BD: " + sid);
        } catch (SQLException e) {
            System.err.println(" Error de conexión: " + e.getMessage());
            throw e;
        }
    }

    public void cerrarPreparedStatement(PreparedStatement ps) {
        if (ps != null) {
            try { ps.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    public void cerrarResultSet(ResultSet rs) {
        if (rs != null) {
            try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    public void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                conexion = null;
                System.out.println("🔒 Conexión cerrada.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    protected Connection getConexion() {
        return conexion;
    }

    protected void setConexion(Connection conexion) {
        this.conexion = conexion;
    }

    public void redireccionar(String ruta) {
        try {
            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            FacesContext.getCurrentInstance().getExternalContext().redirect(request.getContextPath() + ruta);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
