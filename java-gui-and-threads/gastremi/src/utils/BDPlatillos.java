/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import utils.GrastemiSQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author pavex
 */
public class BDPlatillos {

    private javax.swing.JList<Platillo> jList;

    public BDPlatillos(javax.swing.JList<Platillo> jList) {
        this.jList = jList;
    }

    public void consultarListaPlatillos(String nombre, String categoria) throws SQLException {
        try { // Consulta Alimentos
            Connection conn = GrastemiSQL.getConnection();
            String sql = "SELECT id_platillo, nombre_platillo, categoria_platillo FROM Platillos";
            List<String> conditions = new ArrayList<>();
            List<Object> parameters = new ArrayList<>();

            if (!nombre.trim().equals("")) {
                conditions.add("nombre_platillo LIKE ?");
                parameters.add("%" + nombre + "%");
            }
            if (!categoria.trim().equals("Todos")) {
                conditions.add("categoria_platillo = ?");
                parameters.add(categoria);
            }

            if (!conditions.isEmpty()) {
                sql += " WHERE " + String.join(" AND ", conditions);
            }
            System.out.println("SQL: " + sql);

            PreparedStatement ps = conn.prepareStatement(sql);

// Bind parameters
            for (int i = 0; i < parameters.size(); i++) {
                ps.setObject(i + 1, parameters.get(i));
            }

            ResultSet rs = ps.executeQuery();

            // Llenar lista Platillos
            javax.swing.DefaultListModel<Platillo> listaPlatillos = new javax.swing.DefaultListModel<>();
            while (rs.next()) {
                int id = rs.getInt("id_platillo");
                nombre = rs.getString("nombre_platillo");
                Platillo platillo = new Platillo(id, nombre);
                listaPlatillos.addElement(platillo);
            }
            jList.setModel(listaPlatillos);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
}
