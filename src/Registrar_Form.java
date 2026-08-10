
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.border.Border;
import java.awt.Component;
import java.awt.Container;
import java.awt.FocusTraversalPolicy;
import java.util.Arrays;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author alanyoshuagutierrezgutierrez
 */
public class Registrar_Form extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Registrar_Form.class.getName());

    private void generarCodigoAuto(){
        String nombre = TextRegNombre.getText().trim();
        String apellidos = TextRegApellido.getText().trim();
        
        if (nombre.isEmpty() || apellidos.isEmpty()) {
            TextNewCodigo.setText("");
            return;
        }
        
        String[] partesNombres = nombre.split("\\s+");
        String[] partesApellidos = apellidos.split("\\s+");
        
        //Requerir al menos dos apellidos
        if (partesApellidos.length >= 2) {
            String primerApellido = partesApellidos[0];
            String segundoApellido = partesApellidos[1];
            
            //Validar long minima de apellidos
            if (primerApellido.length() >= 2 && segundoApellido.length() >= 2) {
                //Primer letra del nombre
                String pNombre = partesNombres[0].substring(0, 1);
                
                //Primer letra segundo nombre (si existe)
                String sNombre = "";
                if (partesNombres.length >= 2 && !partesNombres[1].isEmpty()) {
                sNombre = partesNombres[1].substring(0, 1);
            }
                
                //Letras de los apellidos
                String pApe1 = primerApellido.substring(0, 2);
                String pApe2 = segundoApellido.substring(0, 2);
                
                //Num aleatorio
                int numAleatorio = 10 + new Random().nextInt(90);
                
                //Formacion codigo final
                String codigoGenerado = pNombre + sNombre + pApe1 + pApe2 + numAleatorio;
                TextNewCodigo.setText(codigoGenerado.toLowerCase());
            }
        }
    }
    /**
     * Creates new form Registrar_Form
     */
    public Registrar_Form() {
        initComponents();
        TextRegNombre.requestFocus();
        
        DocumentListener listenerAutoCodigo = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                generarCodigoAuto();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                generarCodigoAuto();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                generarCodigoAuto();
            }
        };
        
        TextRegNombre.getDocument().addDocumentListener(listenerAutoCodigo);
        TextRegApellido.getDocument().addDocumentListener(listenerAutoCodigo);
        
        //Lista de tabulación
        List<Component> ordenExacto = Arrays.asList(
        TextRegNombre,
        TextRegApellido,
        TextcreaPass,
        TextConfirmPass,
        ToggleMostOcult,
        BtnComprovar,
        BtnTomarFoto,
        BtnSelectFile,
        BtnRegBiometrico,
        BtnAceptarReg,
        BtnCancelarReg
    );
        this.setFocusTraversalPolicyProvider(true);
    this.setFocusTraversalPolicy(new FocusTraversalPolicy() {
        @Override
        public Component getComponentAfter(Container aContainer, Component aComponent) {
            int index = (ordenExacto.indexOf(aComponent) + 1) % ordenExacto.size();
            return ordenExacto.get(index);
        }

        @Override
        public Component getComponentBefore(Container aContainer, Component aComponent) {
            int index = ordenExacto.indexOf(aComponent) - 1;
            if (index < 0) {
                index = ordenExacto.size() - 1;
            }
            return ordenExacto.get(index);
        }

        @Override
        public Component getFirstComponent(Container aContainer) {
            return ordenExacto.get(0);
        }

        @Override
        public Component getLastComponent(Container aContainer) {
            return ordenExacto.get(ordenExacto.size() - 1);
        }

        @Override
        public Component getDefaultComponent(Container aContainer) {
            return ordenExacto.get(0);
        }
    });
    //Llave de término de initComponents()
    }

    public void LimpiarForm() {
        TextRegNombre.setText("");
        TextRegApellido.setText("");
        TextcreaPass.setText("");
        TextConfirmPass.setText("");
        TextNewCodigo.setText("");
    }
    
    public void abrirLogin() {
        JFrame login = new Principal();
        login.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        login.setVisible(true);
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
        PanelRegistrar = new javax.swing.JPanel();
        LblEscNombre = new javax.swing.JLabel();
        LblEscApellido = new javax.swing.JLabel();
        LblCodigo = new javax.swing.JLabel();
        LblEscPass = new javax.swing.JLabel();
        TextRegNombre = new javax.swing.JTextField();
        TextRegApellido = new javax.swing.JTextField();
        TextNewCodigo = new javax.swing.JTextField();
        TextcreaPass = new javax.swing.JPasswordField();
        LblConfirmPass = new javax.swing.JLabel();
        TextConfirmPass = new javax.swing.JPasswordField();
        jLabel7 = new javax.swing.JLabel();
        BtnAceptarReg = new javax.swing.JButton();
        BtnCancelarReg = new javax.swing.JButton();
        LblAvisos = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel2 = new javax.swing.JPanel();
        BtnTomarFoto = new javax.swing.JButton();
        BtnSelectFile = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        jPanel3 = new javax.swing.JPanel();
        BtnRegBiometrico = new javax.swing.JButton();
        ToggleMostOcult = new javax.swing.JToggleButton();
        BtnComprovar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setAlwaysOnTop(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(242, 255, 255));

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        jLabel1.setText("Registrate");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
        );

        LblEscNombre.setText("Escribe tu nombre(s):");

        LblEscApellido.setText("Escribe tus apellidos:");

        LblCodigo.setText("Este es tu código:");

        LblEscPass.setText("Crea una contraseña (máx 10 caracteres):");

        TextRegNombre.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        TextRegApellido.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        TextNewCodigo.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        TextNewCodigo.setEnabled(false);

        TextcreaPass.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        LblConfirmPass.setText("Confirma tu contraseña:");

        TextConfirmPass.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        jLabel7.setText("Recomendamos guardar tu código, con el iniciarás sesión de ahora en adelante.");

        BtnAceptarReg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/check.png"))); // NOI18N
        BtnAceptarReg.setText("Aceptar");
        BtnAceptarReg.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        BtnAceptarReg.setBorderPainted(false);

        BtnCancelarReg.setBackground(new java.awt.Color(255, 102, 102));
        BtnCancelarReg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/close.png"))); // NOI18N
        BtnCancelarReg.setText("Cancelar");
        BtnCancelarReg.setToolTipText("Se cancela el registro y regresarás al inicio.");
        BtnCancelarReg.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        BtnCancelarReg.setBorderPainted(false);
        BtnCancelarReg.addActionListener(this::BtnCancelarRegActionPerformed);

        LblAvisos.setText(" ");

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel2.setPreferredSize(new java.awt.Dimension(130, 130));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 128, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 128, Short.MAX_VALUE)
        );

        BtnTomarFoto.setText("Abrir cámara");
        BtnTomarFoto.setToolTipText("Tomar foto con tu dispostivo");
        BtnTomarFoto.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        BtnTomarFoto.setBorderPainted(false);

        BtnSelectFile.setText("Seleccionar archivo");
        BtnSelectFile.setToolTipText("Usa una imágen guardada");
        BtnSelectFile.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        BtnSelectFile.setBorderPainted(false);

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setPreferredSize(new java.awt.Dimension(130, 130));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 128, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 128, Short.MAX_VALUE)
        );

        BtnRegBiometrico.setText("Registrar huella");
        BtnRegBiometrico.setToolTipText("usa el lector de huella");
        BtnRegBiometrico.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        BtnRegBiometrico.setBorderPainted(false);
        BtnRegBiometrico.setMinimumSize(new java.awt.Dimension(94, 23));

        ToggleMostOcult.setText("Mostrar");
        ToggleMostOcult.addActionListener(this::ToggleMostOcultActionPerformed);

        BtnComprovar.setText("Comprobar");
        BtnComprovar.addActionListener(this::BtnComprovarActionPerformed);

        javax.swing.GroupLayout PanelRegistrarLayout = new javax.swing.GroupLayout(PanelRegistrar);
        PanelRegistrar.setLayout(PanelRegistrarLayout);
        PanelRegistrarLayout.setHorizontalGroup(
            PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelRegistrarLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelRegistrarLayout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(BtnAceptarReg, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BtnCancelarReg, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(PanelRegistrarLayout.createSequentialGroup()
                        .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LblAvisos)
                            .addGroup(PanelRegistrarLayout.createSequentialGroup()
                                .addGap(48, 48, 48)
                                .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelRegistrarLayout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(ToggleMostOcult)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(BtnComprovar))
                                    .addComponent(TextRegNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 290, Short.MAX_VALUE)
                                    .addComponent(TextRegApellido)
                                    .addComponent(TextNewCodigo)
                                    .addComponent(TextcreaPass)
                                    .addComponent(TextConfirmPass)
                                    .addGroup(PanelRegistrarLayout.createSequentialGroup()
                                        .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(LblConfirmPass)
                                            .addComponent(LblCodigo)
                                            .addComponent(LblEscNombre)
                                            .addComponent(LblEscApellido)
                                            .addComponent(LblEscPass))
                                        .addGap(0, 0, Short.MAX_VALUE)))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37)
                        .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(PanelRegistrarLayout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(BtnSelectFile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(BtnTomarFoto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(PanelRegistrarLayout.createSequentialGroup()
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(BtnRegBiometrico, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(42, 42, 42))))
        );
        PanelRegistrarLayout.setVerticalGroup(
            PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelRegistrarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelRegistrarLayout.createSequentialGroup()
                        .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(PanelRegistrarLayout.createSequentialGroup()
                                .addGap(0, 51, Short.MAX_VALUE)
                                .addComponent(LblAvisos)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(LblEscNombre)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TextRegNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(LblEscApellido)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TextRegApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(LblCodigo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TextNewCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(LblEscPass)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TextcreaPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(LblConfirmPass)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TextConfirmPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jSeparator1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ToggleMostOcult)
                            .addComponent(BtnComprovar))
                        .addGap(35, 35, 35))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelRegistrarLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(PanelRegistrarLayout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(BtnTomarFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(BtnSelectFile, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(37, 37, 37)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelRegistrarLayout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(50, 50, 50))
                            .addGroup(PanelRegistrarLayout.createSequentialGroup()
                                .addGap(33, 33, 33)
                                .addComponent(BtnRegBiometrico, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(41, 41, 41)))))
                .addGroup(PanelRegistrarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnCancelarReg)
                    .addComponent(jLabel7)
                    .addComponent(BtnAceptarReg))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(PanelRegistrar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PanelRegistrar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void BtnCancelarRegActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCancelarRegActionPerformed
        // TODO add your handling code here:
        LimpiarForm();
        abrirLogin();
        this.dispose();
    }//GEN-LAST:event_BtnCancelarRegActionPerformed

    private void ToggleMostOcultActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ToggleMostOcultActionPerformed
        if (ToggleMostOcult.isSelected()){
            TextcreaPass.setEchoChar((char) 0);
            TextConfirmPass.setEchoChar((char) 0);
            ToggleMostOcult.setText(" Ocultar ");
        } else {
            TextcreaPass.setEchoChar('*');
            TextConfirmPass.setEchoChar('*');
            ToggleMostOcult.setText(" Mostrar ");
        }
    }//GEN-LAST:event_ToggleMostOcultActionPerformed

    private void BtnComprovarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnComprovarActionPerformed
        String pass1 = new String(TextcreaPass.getPassword()).trim();
        String pass2 = new String(TextConfirmPass.getPassword()).trim();
        
        Color fondoVerde = new Color(200,247,197);
        Color fondoRojo = new Color(255,205,210);
        Color defaultC = Color.WHITE;
        Border bordeVerde = BorderFactory.createLineBorder(Color.GREEN,2);
        Border bordeRojo = BorderFactory.createLineBorder(Color.RED,2);
        
        if (pass1.trim().isEmpty() || pass2.trim().isEmpty()) {
            TextcreaPass.setBackground(defaultC);
            TextConfirmPass.setBackground(defaultC);
            TextcreaPass.setBorder(bordeRojo);
            TextConfirmPass.setBorder(bordeRojo);
            return;
        }
        
        if (pass1.equals(pass2)) {
            TextcreaPass.setBackground(fondoVerde);
            TextConfirmPass.setBackground(fondoVerde);
            TextcreaPass.setBorder(bordeVerde);
            TextConfirmPass.setBorder(bordeVerde);
        } else {
            TextcreaPass.setBackground(fondoRojo);
            TextConfirmPass.setBackground(fondoRojo);
            TextcreaPass.setBorder(bordeRojo);
            TextConfirmPass.setBorder(bordeRojo);
        }
    }//GEN-LAST:event_BtnComprovarActionPerformed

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Registrar_Form().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnAceptarReg;
    private javax.swing.JButton BtnCancelarReg;
    private javax.swing.JButton BtnComprovar;
    private javax.swing.JButton BtnRegBiometrico;
    private javax.swing.JButton BtnSelectFile;
    private javax.swing.JButton BtnTomarFoto;
    private javax.swing.JLabel LblAvisos;
    private javax.swing.JLabel LblCodigo;
    private javax.swing.JLabel LblConfirmPass;
    private javax.swing.JLabel LblEscApellido;
    private javax.swing.JLabel LblEscNombre;
    private javax.swing.JLabel LblEscPass;
    private javax.swing.JPanel PanelRegistrar;
    private javax.swing.JPasswordField TextConfirmPass;
    private javax.swing.JTextField TextNewCodigo;
    private javax.swing.JTextField TextRegApellido;
    private javax.swing.JTextField TextRegNombre;
    private javax.swing.JPasswordField TextcreaPass;
    private javax.swing.JToggleButton ToggleMostOcult;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    // End of variables declaration//GEN-END:variables
}
