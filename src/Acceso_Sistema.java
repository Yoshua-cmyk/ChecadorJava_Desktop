//Import general
import java.awt.Dialog;
import java.awt.Dimension;
import javax.swing.JFrame;
//Import hora y fecha
import javax.swing.Timer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
//Import para fucionalidad
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
//Import coneccion
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author alanyoshuagutierrezgutierrez
 */
public class Acceso_Sistema extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Acceso_Sistema.class.getName());
    private String usuariologueado;
    
    private int idUsuarioSesion;
    /**
     * Creates new form Acceso_Sistema
     */
    public Acceso_Sistema(int idUsuario, String sendUsuario){
        initComponents();
        
        this.idUsuarioSesion = idUsuario;
        this.usuariologueado = sendUsuario;
        LblSaludoSistema.setText("Bienvenido/a: " + sendUsuario);
        
        cargarDía(this.idUsuarioSesion);
        iniciarRelojFecha();
    }
    
    private void iniciarRelojFecha() {
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("hh:mm:ss a");
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LocalDateTime ahora = LocalDateTime.now();
                LblHoraActual.setText(ahora.format(formatoHora));
                
                int hora24 = ahora.getHour();
                String saludo = "";
                
                if (hora24 >= 4 && hora24 < 12) {
                    saludo = "Buenos días ";
                } if (hora24 >= 12 && hora24 < 19) {
                    saludo = "Buenas tardes ";
                } else {
                    saludo = "Buenas noches ";
                }
                
                // 4. Actualizamos el saludo en tiempo real manteniendo el nombre intacto
                LblSaludoSistema.setText(saludo + usuariologueado + ", bienvenido/a");  
                
                    LblFechaActual.setText("Hoy es: " + ahora.format(formatoFecha));
            }
        });
        
        LocalDateTime ahora = LocalDateTime.now();
                LblHoraActual.setText(ahora.format(formatoHora));
                
                LblFechaActual.setText("Hoy es: " + ahora.format(formatoFecha));
                timer.start();
    }
                
    public Acceso_Sistema() {
        initComponents();
        iniciarRelojFecha();
    }

    public void abrirPrincipal() {
        JFrame principal = new Principal();
        principal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        principal.setVisible(true);
        this.dispose();
        
    } 
    
    public void cargarDía(int idUsuario) {
        String sql = "SELECT Hora_Entrada, Fecha_Entrada, Hora_Salida, Fecha_Salida " +
                 "FROM RegEntraSale WHERE ID_Usuario = ? AND Fecha_Entrada = CURDATE()";
        try (Connection con = dbConnection.conectar(); // Ajusta según tu clase de conexión
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, idUsuario);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            // Caso A: Ya registró ENTRADA hoy
            String horaEntrada = rs.getString("Hora_Entrada");
            String fechaEntrada = rs.getString("Fecha_Entrada");
            
            TextHoraChecada.setText("Tu Entrada: " + fechaEntrada + " " + horaEntrada);
            btCheckEntrada.setEnabled(false); // Desbloqueado/Bloqueado según la regla

            String horaSalida = rs.getString("Hora_Salida");
            if (horaSalida != null) {
                // Caso B: Ya registró también SALIDA hoy
                String fechaSalida = rs.getString("Fecha_Salida");
                TextSalidaChecada.setText("Tu Salida: " + fechaSalida + " " + horaSalida);
                btCheckSalida.setEnabled(false);
            } else {
                // Caso C: Marcó entrada pero la salida está pendiente
                TextSalidaChecada.setText("Tu Salida:");
                btCheckSalida.setEnabled(true);
            }
        } else {
            // Caso D: No hay registros el día de hoy (Día limpio)
            TextHoraChecada.setText("Tu Entrada:");
            TextSalidaChecada.setText("Tu Salida:");
            btCheckEntrada.setEnabled(true);
            btCheckSalida.setEnabled(false);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error al cargar estado diario: " + e.getMessage());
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

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        LblSaludoSistema = new javax.swing.JLabel();
        LblHoraActual = new javax.swing.JLabel();
        PanelChecar = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        TextHoraChecada = new javax.swing.JTextField();
        TextSalidaChecada = new javax.swing.JTextField();
        btCheckEntrada = new javax.swing.JButton();
        btCheckSalida = new javax.swing.JButton();
        PanelIzquierdo = new javax.swing.JPanel();
        btnHistorial = new javax.swing.JButton();
        btnJustificar = new javax.swing.JButton();
        btnAjustes = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        LblFechaActual = new javax.swing.JLabel();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Acceso | Checador");
        setBackground(new java.awt.Color(255, 230, 223));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(242, 255, 255));

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        jLabel1.setText("Reloj Checador");

        LblSaludoSistema.setFont(new java.awt.Font("Helvetica Neue", 0, 16)); // NOI18N
        LblSaludoSistema.setText("Bienvenido/a: ");

        LblHoraActual.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        LblHoraActual.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblHoraActual.setText("HH:MM:SS ");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(LblSaludoSistema, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LblHoraActual, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LblSaludoSistema, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(LblHoraActual, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        PanelChecar.setBackground(java.awt.Color.white);
        PanelChecar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 0, 18)); // NOI18N
        jLabel2.setText("Registrar Entrada:");

        jLabel3.setFont(new java.awt.Font("Helvetica Neue", 0, 18)); // NOI18N
        jLabel3.setText("Registrar Salida:");

        TextHoraChecada.setEditable(false);
        TextHoraChecada.setBackground(new java.awt.Color(255, 153, 153));
        TextHoraChecada.setText("Tu Entrada:");

        TextSalidaChecada.setEditable(false);
        TextSalidaChecada.setBackground(new java.awt.Color(255, 153, 153));
        TextSalidaChecada.setText("Tu Salida: ");

        btCheckEntrada.setText("Entrada");
        btCheckEntrada.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btCheckEntrada.addActionListener(this::btCheckEntradaActionPerformed);

        btCheckSalida.setText("Salida");
        btCheckSalida.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btCheckSalida.addActionListener(this::btCheckSalidaActionPerformed);

        javax.swing.GroupLayout PanelChecarLayout = new javax.swing.GroupLayout(PanelChecar);
        PanelChecar.setLayout(PanelChecarLayout);
        PanelChecarLayout.setHorizontalGroup(
            PanelChecarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelChecarLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(PanelChecarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addComponent(TextHoraChecada, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE)
                    .addComponent(TextSalidaChecada))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelChecarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btCheckEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btCheckSalida, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(180, Short.MAX_VALUE))
        );
        PanelChecarLayout.setVerticalGroup(
            PanelChecarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelChecarLayout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(PanelChecarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TextHoraChecada, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btCheckEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(52, 52, 52)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addGroup(PanelChecarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TextSalidaChecada, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btCheckSalida, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnHistorial.setBackground(java.awt.SystemColor.controlShadow);
        btnHistorial.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        btnHistorial.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/folder-times_7653214.png"))); // NOI18N
        btnHistorial.setText("Historial");
        btnHistorial.setToolTipText("Ver tu historial de llegadas y salidas");
        btnHistorial.setBorder(null);
        btnHistorial.setContentAreaFilled(false);
        btnHistorial.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnHistorial.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnHistorial.addActionListener(this::btnHistorialActionPerformed);

        btnJustificar.setBackground(java.awt.SystemColor.window);
        btnJustificar.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        btnJustificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/image.png"))); // NOI18N
        btnJustificar.setText("Justificantes");
        btnJustificar.setToolTipText("Aplica justificantes a tus retardos o faltas");
        btnJustificar.setBorder(null);
        btnJustificar.setContentAreaFilled(false);
        btnJustificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnJustificar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnJustificar.addActionListener(this::btnJustificarActionPerformed);

        btnAjustes.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        btnAjustes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/settings_3917058.png"))); // NOI18N
        btnAjustes.setText("Ajustes");
        btnAjustes.setToolTipText("Ver y cambiar los ajustes");
        btnAjustes.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        btnAjustes.setContentAreaFilled(false);
        btnAjustes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAjustes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnAjustes.addActionListener(this::btnAjustesActionPerformed);

        javax.swing.GroupLayout PanelIzquierdoLayout = new javax.swing.GroupLayout(PanelIzquierdo);
        PanelIzquierdo.setLayout(PanelIzquierdoLayout);
        PanelIzquierdoLayout.setHorizontalGroup(
            PanelIzquierdoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelIzquierdoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelIzquierdoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnJustificar, javax.swing.GroupLayout.DEFAULT_SIZE, 246, Short.MAX_VALUE)
                    .addComponent(btnHistorial, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAjustes, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        PanelIzquierdoLayout.setVerticalGroup(
            PanelIzquierdoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelIzquierdoLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(btnHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnJustificar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 402, Short.MAX_VALUE)
                .addComponent(btnAjustes, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel4.setBackground(java.awt.Color.white);

        LblFechaActual.setFont(new java.awt.Font("Helvetica Neue", 0, 18)); // NOI18N
        LblFechaActual.setText("Fecha de hoy:");

        btnSalir.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        btnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/entrance_18994759.png"))); // NOI18N
        btnSalir.setToolTipText("Cerrar sesión y salir");
        btnSalir.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        btnSalir.setContentAreaFilled(false);
        btnSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSalir.addActionListener(this::btnSalirActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(LblFechaActual, javax.swing.GroupLayout.PREFERRED_SIZE, 385, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 247, Short.MAX_VALUE)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(LblFechaActual)
                .addContainerGap(15, Short.MAX_VALUE))
            .addComponent(btnSalir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PanelIzquierdo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PanelChecar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(PanelIzquierdo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PanelChecar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnHistorialActionPerformed

    private void btnJustificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJustificarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnJustificarActionPerformed
   
    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        final javax.swing.JOptionPane optionPane = new javax.swing.JOptionPane(
                "Cerrando sesión... hasta luego", 
                javax.swing.JOptionPane.INFORMATION_MESSAGE, 
                javax.swing.JOptionPane.DEFAULT_OPTION, null, new Object[]{}, null
        );
        
        final javax.swing.JDialog dialog = optionPane.createDialog(this, "Saliendo");
        dialog.setDefaultCloseOperation(javax.swing.JDialog.DO_NOTHING_ON_CLOSE);

        // 2. Creamos un Timer de Swing que se ejecutará a los 3000 milisegundos (3 segundos)
        javax.swing.Timer timer = new javax.swing.Timer(3000, new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                // Cerramos el letrero
                dialog.dispose();

                // 3. Lógica para abrir la ventana Principal y cerrar Acceso_sistema
                abrirPrincipal();

                // Cerramos la ventana actual (Acceso_sistema)
                dispose(); 
            }
        });
    
    // Indicamos que el timer solo se ejecute UNA vez
    timer.setRepeats(false);
    timer.start();

    // 4. Mostramos el diálogo (bloquea el flujo aquí hasta que el timer llame a dialog.dispose())
    dialog.setVisible(true);

    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnAjustesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjustesActionPerformed
        // TODO add your handling code here:
        JFrame Settings = new Settings_Form();
        Settings.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        Settings.setVisible(true);
    }//GEN-LAST:event_btnAjustesActionPerformed

    private void btCheckEntradaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCheckEntradaActionPerformed
        int idUsuario = idUsuarioSesion; // Variable con la sesión actual
        LocalDate fechaActual = LocalDate.now();
        LocalTime horaActual = LocalTime.now();

        DateTimeFormatter formateaHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter formateaFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        String fechaStr = fechaActual.format(formateaFecha);
        String horaStr = horaActual.format(formateaHora);

        String sql = "INSERT INTO RegEntraSale (ID_Usuario, Hora_Entrada, Fecha_Entrada) VALUES (?, ?, ?)";

        try (Connection con = dbConnection.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setString(2, horaStr);
            ps.setString(3, fechaStr);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                TextHoraChecada.setText("Tu Entrada: " + fechaStr + ", " + horaStr);
                btCheckEntrada.setEnabled(false);
                btCheckSalida.setEnabled(true);
                JOptionPane.showMessageDialog(this, "Entrada marcada correctamente.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al marcar entrada: " + e.getMessage());
        }
    }//GEN-LAST:event_btCheckEntradaActionPerformed

    private void btCheckSalidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCheckSalidaActionPerformed
        int idUsuario = idUsuarioSesion;
        LocalDate fechaActual = LocalDate.now();
        LocalTime horaActual = LocalTime.now();

        DateTimeFormatter formateaHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter formateaFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        String fechaStr = fechaActual.format(formateaFecha);
        String horaStr = horaActual.format(formateaHora);

        String sql = "UPDATE RegEntraSale SET Hora_Salida = ?, Fecha_Salida = ? " +
                     "WHERE ID_Usuario = ? AND Fecha_Entrada = CURDATE() AND Hora_Salida IS NULL";

        try (Connection con = dbConnection.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, horaStr);
            ps.setString(2, fechaStr);
            ps.setInt(3, idUsuario);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                TextSalidaChecada.setText("Tu Salida: " + fechaStr + " " + horaStr);
                btCheckSalida.setEnabled(false);
                JOptionPane.showMessageDialog(this, "Salida marcada correctamente.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al marcar salida: " + e.getMessage());
        }

    }//GEN-LAST:event_btCheckSalidaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        dbConnection dbc = new dbConnection();
        dbc.conectar();
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Acceso_Sistema(1, "sendUsuario").setVisible(true));
    }
    public static void mensajeCierreSesion(String mensaje, int milisegundos) {
        JOptionPane optionPane = new JOptionPane(mensaje, JOptionPane.INFORMATION_MESSAGE);
        
        // Creamos un diálogo no modal para que no congele el programa
        java.awt.Dialog dialog = optionPane.createDialog("Aviso");
        dialog.setModal(false); // Permite que el código siga ejecutándose
        
        // Temporizador para cerrar el diálogo
        Timer timer = new Timer(5000, e -> dialog.dispose());
        timer.setRepeats(false); // Se ejecuta solo una vez
        
        // Iniciamos el timer y mostramos el diálogo
        timer.start();
        dialog.setVisible(true);
    }
@Override
protected void processWindowEvent(java.awt.event.WindowEvent e) {
    if (e.getID() == java.awt.event.WindowEvent.WINDOW_CLOSING) {
        // Aquí detectamos que el usuario pulsó la 'X' y simplemente 
        // NO llamamos al super.processWindowEvent(e).
        // Al no hacer nada, la ventana no se cierra.
        
        // Opcional: Puedes mostrar un mensaje aquí si quieres
        javax.swing.JOptionPane.showMessageDialog(this, 
            "Por seguridad, utiliza el botón de 'Salir' del sistema para guardar los cambios.", 
            "Acción no permitida por el sistema", 
            javax.swing.JOptionPane.WARNING_MESSAGE);
            
    } else {
        // Si el evento no es de cierre (ej. minimizar, restaurar), 
        // dejamos que el sistema lo maneje normalmente.
        super.processWindowEvent(e);
    }
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LblFechaActual;
    private javax.swing.JLabel LblHoraActual;
    private javax.swing.JLabel LblSaludoSistema;
    private javax.swing.JPanel PanelChecar;
    private javax.swing.JPanel PanelIzquierdo;
    private javax.swing.JTextField TextHoraChecada;
    private javax.swing.JTextField TextSalidaChecada;
    private javax.swing.JButton btCheckEntrada;
    private javax.swing.JButton btCheckSalida;
    private javax.swing.JButton btnAjustes;
    private javax.swing.JButton btnHistorial;
    private javax.swing.JButton btnJustificar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    // End of variables declaration//GEN-END:variables
}
