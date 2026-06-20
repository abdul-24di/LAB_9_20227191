package lab9.lab9_20227191.dao;

import java.util.ArrayList;

import lab9.lab9_20227191.dto.docenteDTO;
import java.sql.*;

public class docenteDAO {
    private String url = "jdbc:mysql://localhost:3306/lab10_iweb";
    private String user = "root";
    private String pass = "12345678";

    public ArrayList<docenteDTO> listarDocentes() {

        ArrayList<docenteDTO> lista = new ArrayList<>();
        String sql = "SELECT id_docente, nombre, especialidad FROM docente";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass);
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    lista.add(new docenteDTO(rs.getInt(1), rs.getString(2), rs.getString(3)));
                }
            }

        }catch (Exception e) {e.printStackTrace();}
        return lista;


    }

    public docenteDTO obtenerDocentes(int idDocente){
        docenteDTO docente = null;
        String sql = "SELECT id_docente, nombre, especialidad FROM docente WHERE id_docente = ?";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass);
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, idDocente);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        docente = new docenteDTO(rs.getInt(1), rs.getString(2), rs.getString(3));
                    }
                }

            }
        } catch (Exception e) { e.printStackTrace(); }
        return docente;
    }
}

