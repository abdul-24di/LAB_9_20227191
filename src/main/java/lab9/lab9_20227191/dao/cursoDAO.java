package lab9.lab9_20227191.dao;

import lab9.lab9_20227191.dto.cursoDTO;
import java.sql.*;

public class cursoDAO {
    private String url = "jdbc:mysql://localhost:3306/lab10_iweb";
    private String user = "root";
    private String pass = "12345678";

    public void registrar(cursoDTO curso) {

        String sql = "INSERT INTO curso (codigo, nombre, creditos, id_docente) VALUES (?, ?, ?, ?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass);
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, curso.getCodigo());
                pstmt.setString(2, curso.getNombre());
                pstmt.setInt(3, curso.getCreditos());
                pstmt.setInt(4, curso.getDocente().getIdDocente());
                pstmt.executeUpdate();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}


