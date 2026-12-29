/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package ventanas;

import java.awt.GridBagConstraints;
import utils.GrastemiSQL;
import utils.Alimento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import org.json.JSONArray;
import org.json.JSONObject;
import utils.*;

/**
 *
 * @author Pavel Alexis Moreno Santana
 */
public class Platillos extends javax.swing.JDialog {

    int controlREC;
    int idPlatillo;

    DefaultListModel<Alimento> modeloAliPlatillos = new DefaultListModel<>();


    /**
     * Creates new form CrearPlatillo
     */
    public Platillos(java.awt.Frame parent, boolean modal, int controlREC, int idPlatillo) {
        super(parent, modal);
        initComponents();
        this.pack();
        lstAlimentos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.controlREC = controlREC;
        this.idPlatillo = idPlatillo;
        setLocationRelativeTo(null);
        new GhostTextField(txtNombreAlimento, "Nombre del alimento");
        lstAlimentosPlatillo.setModel(modeloAliPlatillos);
        editarPlatillo(idPlatillo);
        registroAlimentos();
        if (controlREC == 2) { // Consulta
            acomodarConsulta();
        }
    }

    public Platillos(java.awt.Frame parent, boolean modal, int controlREC) {
        super(parent, modal);
        initComponents();
        this.pack();
        lstAlimentos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.controlREC = controlREC;
        setLocationRelativeTo(null);
        new GhostTextField(txtNombreAlimento, "Nombre del alimento");
        lstAlimentosPlatillo.setModel(modeloAliPlatillos);

    }

    public void setREC(int controlREC) {
        this.controlREC = controlREC;
    }
    
    public void setCambios(String titulo) {
        lblTituloPlatillos.setText(titulo + " Platillo");
        btnRegistrar.setText(titulo);
    }

    public void editarPlatillo(int idPlatillo) {
        try { // Consulta Alimentos
            Connection conn = GrastemiSQL.getConnection();
            String sql = "SELECT * FROM Platillos WHERE id_platillo = " + idPlatillo + "";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                txtNombrePlatillo.setText(rs.getString("nombre_platillo"));
                cmbCategoriaPlatillo.setSelectedItem(rs.getString("categoria_platillo"));
                txtDescripcionPlatillo.setText(rs.getString("descripcion"));
                txtDescripcionPlatillo1.setText(String.valueOf(rs.getInt("porciones")));
                txaIndicacionesPlatillo.setText(rs.getString("instrucciones"));
                txtTiempoPlatillo.setText(String.valueOf(rs.getInt("tiempo_preparacion")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void acomodarConsulta() {
         panAñadirIngredientes.remove(panAlimentos);
            panAñadirIngredientes.remove(panCantidad);
            panAñadirIngredientes.remove(panAlimentoPlatillo);
            panAñadirIngredientes.remove(jLabel1);
            panAñadirIngredientes.remove(jLabel2);
            GridBagConstraints newGbc = new GridBagConstraints();
            newGbc.gridx = 0;
            newGbc.gridy = 1;
            panAñadirIngredientes.add(panAlimentoPlatillo, newGbc);
            newGbc.gridx = 0;
            newGbc.gridy = 0;
            panAñadirIngredientes.add(jLabel2, newGbc);
            panAñadirIngredientes.revalidate();
            panAñadirIngredientes.repaint();
            
            btnRegistrar.setVisible(false);
    }
    
    public void registroAlimentos() {
        try { // Consulta Alimentos
            Connection conn = GrastemiSQL.getConnection();
            String sql = "SELECT id_Alimento, alimento_cantidad FROM Platillos_Alimentos WHERE id_Platillo = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idPlatillo);
            ResultSet rs = ps.executeQuery();

            // Obtener IDs y cantidades de los alimentos
            List<Alimento> alimentos = new ArrayList<>();
            while (rs.next()) {
                alimentos.add(new Alimento(rs.getInt("id_Alimento"), rs.getInt("alimento_cantidad")));
            }
            new USDAListaAlimentos(lstAlimentosPlatillo, alimentos, modeloAliPlatillos).obtenerNombreAlimentos();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void registrarPlatillo() {
        try { // Inserción Platillos
            Connection conn = GrastemiSQL.getConnection();
            String sql = "INSERT INTO Platillos(nombre_platillo, descripcion, categoria_platillo, porciones, tiempo_preparacion, "
                    + "instrucciones) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNombrePlatillo.getText());
            ps.setString(2, txtDescripcionPlatillo.getText());
            ps.setString(3, (String) cmbCategoriaPlatillo.getSelectedItem());
            ps.setInt(4, Integer.parseInt(txtDescripcionPlatillo1.getText()));
            ps.setInt(5, Integer.parseInt(txtTiempoPlatillo.getText()));
            ps.setString(6, txaIndicacionesPlatillo.getText());
            ps.executeUpdate();

            ResultSet generatedKeys = ps.getGeneratedKeys();
            if (generatedKeys.next()) {
                idPlatillo = generatedKeys.getInt(1);
                System.out.println("? ID generado: " + idPlatillo);
            }

            //JOptionPane.showMessageDialog(this, "Platillo insertado correctamente", "Notificacion", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        registrarAlimentos();

        dispose();
    }

    public void registrarAlimentos() {
        try { // Inserción Alimentos
            Connection conn = GrastemiSQL.getConnection();
            for (int i = 0; i < modeloAliPlatillos.getSize(); i++) {
                String sql = "INSERT INTO Platillos_Alimentos(id_Platillo, id_Alimento, alimento_cantidad) VALUES (?, ?, ?)";
                Alimento alimento = modeloAliPlatillos.getElementAt(i);
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, idPlatillo);
                ps.setInt(2, alimento.getId());
                ps.setInt(3, alimento.getCantidad());
                ps.executeUpdate();
            }
            JOptionPane.showMessageDialog(this, "Platillo insertado correctamente", "Notificacion", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void editarPlatillo() {
        try { // Edicion de platillo
            Connection conn = GrastemiSQL.getConnection();
            String sql = "UPDATE Platillos SET nombre_platillo = ?, descripcion = ?, categoria_platillo = ?, porciones = ?, tiempo_preparacion = ?, instrucciones = ? WHERE id_platillo = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNombrePlatillo.getText());
            ps.setString(2, txtDescripcionPlatillo.getText());
            ps.setString(3, (String) cmbCategoriaPlatillo.getSelectedItem());
            ps.setInt(4, Integer.parseInt(txtDescripcionPlatillo1.getText()));
            ps.setInt(5, Integer.parseInt(txtDescripcionPlatillo1.getText()));
            ps.setString(6, txaIndicacionesPlatillo.getText());
            ps.setInt(7, idPlatillo);

            int filasUpdate = ps.executeUpdate();
            if (filasUpdate > 0) {
                JOptionPane.showMessageDialog(this, "Platillo editado correctamente", "Notificacion", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Error", "Notificacion", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        // Edicion de alimento
        try { // Borrar todos registros
            Connection conn = GrastemiSQL.getConnection();
            String sql = "DELETE FROM Platillos_Alimentos WHERE id_Platillo = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idPlatillo);
            ps.executeUpdate();
            registrarAlimentos(); // Se vuelven a registrar
            JOptionPane.showMessageDialog(this, "Platillo editado correctamente", "Notificacion", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error", "Notificacion", JOptionPane.INFORMATION_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        dlgInstruccionesPlatillo = new javax.swing.JDialog();
        lblIndicacionesPlatillo = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txaIndicacionesPlatillo = new javax.swing.JTextArea();
        btnIndicacionesOK = new javax.swing.JButton();
        lblIndicacionesPlatillo1 = new javax.swing.JLabel();
        txtTiempoPlatillo = new javax.swing.JTextField();
        cmbTiempoPlatillo = new javax.swing.JComboBox<>();
        panPlatillos = new javax.swing.JPanel();
        panTitulo = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        lblTituloPlatillos = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblCrearNombrePlatillo = new javax.swing.JLabel();
        txtNombrePlatillo = new javax.swing.JTextField();
        lblCategoría = new javax.swing.JLabel();
        cmbCategoriaPlatillo = new javax.swing.JComboBox<>();
        panAñadirIngredientes = new javax.swing.JPanel();
        panAlimentos = new javax.swing.JPanel();
        txtNombreAlimento = new javax.swing.JTextField();
        btnBuscarAlimento = new javax.swing.JButton();
        cmbCategoriaAlimento = new javax.swing.JComboBox<>();
        cmbPaginaAlimento = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        lstAlimentos = new javax.swing.JList<>();
        panCantidad = new javax.swing.JPanel();
        lblCantidad = new javax.swing.JLabel();
        txtCantidadAlimento = new javax.swing.JTextField();
        btnAgregarAlimento = new javax.swing.JButton();
        btnBorrar = new javax.swing.JButton();
        panAlimentoPlatillo = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        lstAlimentosPlatillo = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        panRegistrar = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        lblBuscarAlimento1 = new javax.swing.JLabel();
        txtDescripcionPlatillo = new javax.swing.JTextField();
        btnInstruccionesPlatillo = new javax.swing.JButton();
        lblPorciones = new javax.swing.JLabel();
        txtDescripcionPlatillo1 = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();

        dlgInstruccionesPlatillo.setModal(true);

        lblIndicacionesPlatillo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblIndicacionesPlatillo.setText("Idicaciones de Elaboración");

        txaIndicacionesPlatillo.setColumns(20);
        txaIndicacionesPlatillo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txaIndicacionesPlatillo.setRows(5);
        txaIndicacionesPlatillo.setText("Lorem ipsum dolor sit amet, consectetur adipiscing elit,\n sed do eiusmod tempor incididunt ut labore et dolore \nmagna aliqua. Ut enim ad minim veniam, quis nostrud \nexercitation ullamco laboris nisi ut aliquip ex ea \ncommodo consequat. \nDuis aute irure dolor in reprehenderit in voluptate velit \nesse cillum dolore eu fugiat nulla pariatur. \nExcepteur sint occaecat cupidatat non proident, \nsunt in culpa qui officia deserunt mollit anim id est \nlaborum.");
        jScrollPane2.setViewportView(txaIndicacionesPlatillo);

        btnIndicacionesOK.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnIndicacionesOK.setText("OK");
        btnIndicacionesOK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIndicacionesOKActionPerformed(evt);
            }
        });

        lblIndicacionesPlatillo1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblIndicacionesPlatillo1.setText("Tiempo");

        txtTiempoPlatillo.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        cmbTiempoPlatillo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "mins", "hrs" }));

        javax.swing.GroupLayout dlgInstruccionesPlatilloLayout = new javax.swing.GroupLayout(dlgInstruccionesPlatillo.getContentPane());
        dlgInstruccionesPlatillo.getContentPane().setLayout(dlgInstruccionesPlatilloLayout);
        dlgInstruccionesPlatilloLayout.setHorizontalGroup(
            dlgInstruccionesPlatilloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgInstruccionesPlatilloLayout.createSequentialGroup()
                .addGap(94, 94, 94)
                .addComponent(lblIndicacionesPlatillo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dlgInstruccionesPlatilloLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(dlgInstruccionesPlatilloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(dlgInstruccionesPlatilloLayout.createSequentialGroup()
                        .addComponent(lblIndicacionesPlatillo1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTiempoPlatillo, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbTiempoPlatillo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnIndicacionesOK))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        dlgInstruccionesPlatilloLayout.setVerticalGroup(
            dlgInstruccionesPlatilloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgInstruccionesPlatilloLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIndicacionesPlatillo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(dlgInstruccionesPlatilloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnIndicacionesOK)
                    .addComponent(lblIndicacionesPlatillo1)
                    .addComponent(txtTiempoPlatillo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbTiempoPlatillo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        panPlatillos.setLayout(new java.awt.GridBagLayout());

        panTitulo.setLayout(new java.awt.GridLayout(2, 1));

        lblTituloPlatillos.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTituloPlatillos.setText("Platillo");
        jPanel1.add(lblTituloPlatillos);

        panTitulo.add(jPanel1);

        jPanel2.setLayout(new java.awt.GridBagLayout());

        lblCrearNombrePlatillo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCrearNombrePlatillo.setText("Nombre del platillo");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 5);
        jPanel2.add(lblCrearNombrePlatillo, gridBagConstraints);

        txtNombrePlatillo.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtNombrePlatillo.setPreferredSize(new java.awt.Dimension(250, 32));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 5, 0, 5);
        jPanel2.add(txtNombrePlatillo, gridBagConstraints);

        lblCategoría.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCategoría.setText("Categoría");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 5, 0, 5);
        jPanel2.add(lblCategoría, gridBagConstraints);

        cmbCategoriaPlatillo.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        cmbCategoriaPlatillo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sin categoría", "Vegetariana", "Keto", "Pollo", "Res" }));
        cmbCategoriaPlatillo.setPreferredSize(new java.awt.Dimension(200, 32));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 5, 0, 0);
        jPanel2.add(cmbCategoriaPlatillo, gridBagConstraints);

        panTitulo.add(jPanel2);

        panPlatillos.add(panTitulo, new java.awt.GridBagConstraints());

        panAñadirIngredientes.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        panAñadirIngredientes.setLayout(new java.awt.GridBagLayout());

        panAlimentos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtNombreAlimento.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N

        btnBuscarAlimento.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnBuscarAlimento.setText("Buscar");
        btnBuscarAlimento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarAlimentoActionPerformed(evt);
            }
        });

        cmbCategoriaAlimento.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        cmbCategoriaAlimento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todo", "Verduras y Frutas", "Cereales y legumbres", "Lácteos", "Carnes", "Grasas y aceites" }));

        cmbPaginaAlimento.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        cmbPaginaAlimento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1" }));

        lstAlimentos.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jScrollPane1.setViewportView(lstAlimentos);

        javax.swing.GroupLayout panAlimentosLayout = new javax.swing.GroupLayout(panAlimentos);
        panAlimentos.setLayout(panAlimentosLayout);
        panAlimentosLayout.setHorizontalGroup(
            panAlimentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panAlimentosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panAlimentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panAlimentosLayout.createSequentialGroup()
                        .addComponent(txtNombreAlimento, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbCategoriaAlimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbPaginaAlimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBuscarAlimento)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        panAlimentosLayout.setVerticalGroup(
            panAlimentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panAlimentosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panAlimentosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombreAlimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbCategoriaAlimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscarAlimento)
                    .addComponent(cmbPaginaAlimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        panAñadirIngredientes.add(panAlimentos, gridBagConstraints);

        panCantidad.setLayout(new java.awt.GridLayout(4, 1, 0, 5));

        lblCantidad.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCantidad.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCantidad.setText("Cantidad");
        panCantidad.add(lblCantidad);

        txtCantidadAlimento.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtCantidadAlimento.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panCantidad.add(txtCantidadAlimento);

        btnAgregarAlimento.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnAgregarAlimento.setText(">>");
        btnAgregarAlimento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarAlimentoActionPerformed(evt);
            }
        });
        panCantidad.add(btnAgregarAlimento);

        btnBorrar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnBorrar.setText("<<");
        btnBorrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBorrarActionPerformed(evt);
            }
        });
        panCantidad.add(btnBorrar);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 5, 0, 5);
        panAñadirIngredientes.add(panCantidad, gridBagConstraints);

        panAlimentoPlatillo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lstAlimentosPlatillo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jScrollPane3.setViewportView(lstAlimentosPlatillo);

        javax.swing.GroupLayout panAlimentoPlatilloLayout = new javax.swing.GroupLayout(panAlimentoPlatillo);
        panAlimentoPlatillo.setLayout(panAlimentoPlatilloLayout);
        panAlimentoPlatilloLayout.setHorizontalGroup(
            panAlimentoPlatilloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 661, Short.MAX_VALUE)
            .addGroup(panAlimentoPlatilloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panAlimentoPlatilloLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 649, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        panAlimentoPlatilloLayout.setVerticalGroup(
            panAlimentoPlatilloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 344, Short.MAX_VALUE)
            .addGroup(panAlimentoPlatilloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panAlimentoPlatilloLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        panAñadirIngredientes.add(panAlimentoPlatillo, gridBagConstraints);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel1.setText("Alimentos");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        panAñadirIngredientes.add(jLabel1, gridBagConstraints);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel2.setText("Platillo");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        panAñadirIngredientes.add(jLabel2, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        panPlatillos.add(panAñadirIngredientes, gridBagConstraints);

        panRegistrar.setLayout(new java.awt.GridLayout(2, 1));

        jPanel3.setLayout(new java.awt.GridBagLayout());

        lblBuscarAlimento1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblBuscarAlimento1.setText("Descripción");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 5);
        jPanel3.add(lblBuscarAlimento1, gridBagConstraints);

        txtDescripcionPlatillo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtDescripcionPlatillo.setPreferredSize(new java.awt.Dimension(250, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);
        jPanel3.add(txtDescripcionPlatillo, gridBagConstraints);

        btnInstruccionesPlatillo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInstruccionesPlatillo.setText("Editar Indicaciones");
        btnInstruccionesPlatillo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInstruccionesPlatilloActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 20, 0, 0);
        jPanel3.add(btnInstruccionesPlatillo, gridBagConstraints);

        lblPorciones.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblPorciones.setText("Porciones");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 0);
        jPanel3.add(lblPorciones, gridBagConstraints);

        txtDescripcionPlatillo1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtDescripcionPlatillo1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtDescripcionPlatillo1.setPreferredSize(new java.awt.Dimension(50, 30));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 5, 0, 0);
        jPanel3.add(txtDescripcionPlatillo1, gridBagConstraints);

        panRegistrar.add(jPanel3);

        btnRegistrar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        jPanel4.add(btnRegistrar);

        panRegistrar.add(jPanel4);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        panPlatillos.add(panRegistrar, gridBagConstraints);

        getContentPane().add(panPlatillos, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnInstruccionesPlatilloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInstruccionesPlatilloActionPerformed
        dlgInstruccionesPlatillo.pack();
        dlgInstruccionesPlatillo.setLocationRelativeTo(this);
        dlgInstruccionesPlatillo.setVisible(true);
    }//GEN-LAST:event_btnInstruccionesPlatilloActionPerformed

    private void btnIndicacionesOKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIndicacionesOKActionPerformed
        dlgInstruccionesPlatillo.dispose();
    }//GEN-LAST:event_btnIndicacionesOKActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        if (controlREC == 0) { // Si es registro
            registrarPlatillo();
        } else if (controlREC == 1) { // Si es edicion
            editarPlatillo();
            
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnAgregarAlimentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarAlimentoActionPerformed
        lstAlimentos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        Alimento alimento = new Alimento(lstAlimentos.getSelectedValue(), Integer.parseInt(txtCantidadAlimento.getText()));
        if (alimento != null) {
            modeloAliPlatillos.addElement(alimento);
        } else {
            System.out.println("NO");
        }
    }//GEN-LAST:event_btnAgregarAlimentoActionPerformed

    private void btnBuscarAlimentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarAlimentoActionPerformed
        if (!txtNombreAlimento.getText().equals("Nombre del alimento")) {
            String nombre = txtNombreAlimento.getText().replace(" ", "%20");
            String categoria = (String) cmbCategoriaAlimento.getSelectedItem();
            String pagina = (String) cmbPaginaAlimento.getSelectedItem();
            new USDAListaAlimentos(lstAlimentos, cmbPaginaAlimento, nombre, categoria, pagina).consultarMostrarAlimentos();
        } else {
            JOptionPane.showMessageDialog(this, "Escribe alimento en el TextField", "Datos insuficientes", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBuscarAlimentoActionPerformed

    private void btnBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarActionPerformed
        modeloAliPlatillos.remove(lstAlimentosPlatillo.getSelectedIndex());
        
    }//GEN-LAST:event_btnBorrarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarAlimento;
    private javax.swing.JButton btnBorrar;
    private javax.swing.JButton btnBuscarAlimento;
    private javax.swing.JButton btnIndicacionesOK;
    private javax.swing.JButton btnInstruccionesPlatillo;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cmbCategoriaAlimento;
    private javax.swing.JComboBox<String> cmbCategoriaPlatillo;
    private javax.swing.JComboBox<String> cmbPaginaAlimento;
    private javax.swing.JComboBox<String> cmbTiempoPlatillo;
    private javax.swing.JDialog dlgInstruccionesPlatillo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblBuscarAlimento1;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblCategoría;
    private javax.swing.JLabel lblCrearNombrePlatillo;
    private javax.swing.JLabel lblIndicacionesPlatillo;
    private javax.swing.JLabel lblIndicacionesPlatillo1;
    private javax.swing.JLabel lblPorciones;
    private javax.swing.JLabel lblTituloPlatillos;
    private javax.swing.JList<utils.Alimento> lstAlimentos;
    private javax.swing.JList<utils.Alimento> lstAlimentosPlatillo;
    private javax.swing.JPanel panAlimentoPlatillo;
    private javax.swing.JPanel panAlimentos;
    private javax.swing.JPanel panAñadirIngredientes;
    private javax.swing.JPanel panCantidad;
    private javax.swing.JPanel panPlatillos;
    private javax.swing.JPanel panRegistrar;
    private javax.swing.JPanel panTitulo;
    private javax.swing.JTextArea txaIndicacionesPlatillo;
    private javax.swing.JTextField txtCantidadAlimento;
    private javax.swing.JTextField txtDescripcionPlatillo;
    private javax.swing.JTextField txtDescripcionPlatillo1;
    private javax.swing.JTextField txtNombreAlimento;
    private javax.swing.JTextField txtNombrePlatillo;
    private javax.swing.JTextField txtTiempoPlatillo;
    // End of variables declaration//GEN-END:variables
}
