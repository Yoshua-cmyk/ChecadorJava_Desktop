/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author alanyoshuagutierrezgutierrez
 */
public class dbConnection {
    private static final String url="jdbc:mysql://192.168.1.78:3306/checador?useSSL=false&allowPublicKeyRetrieval=true&connectTimeout=10000";
    private static final String db_user="checador_user";
    private static final String db_pass="sqlmacuser26.";
    
    public static Connection conectar() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn=DriverManager.getConnection(url,db_user,db_pass);
            System.out.println("Estamos conectados");
            
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No pudimos encontrar el controlador de la DB");
        } catch (SQLException e) {
            System.out.println("Error al intentar conectar a la DB" + e.getMessage());
        }
        return conn;
    }
    public static boolean estaConectado() {
    // Intenta abrir una conexión rápida; el bloque try-with-resources la cerrará de inmediato
    try (java.sql.Connection con = conectar()) {
        return con != null && !con.isClosed();
    } catch (Exception e) {
        return false;
    }
}
    
    public static String[] validarLogin(String usuario, String password) {
        String sql = "SELECT ID_Usuario, Nombre_usuario, Apellido_usuario FROM Usuarios WHERE Codigo = ? AND Password = ?";
        try (Connection con = conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, usuario);
            ps.setString(2, password);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new String[]{
                        rs.getString("ID_Usuario"),
                        rs.getString("Nombre_usuario"), 
                        rs.getString("Apellido_usuario")
                    };
                }
            }
        } catch (SQLException e){
            System.out.println("Error al validar el usuario: " + e.getMessage());
        }
        return null;
    }
}
