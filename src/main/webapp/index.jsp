<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="lab9.lab9_20227191.dto.docenteDTO" %>
<html>
<head>
    <title>Registro de Curso Nuevo</title>
</head>
<body style="font-family: Arial, sans-serif; background-color: #fcfcfc;">
<br><br>
<div style="border: 1px solid #ddd; background-color: white; padding: 20px; width: 450px; margin: auto; text-align: center; box-shadow: 0 4px 8px rgba(0,0,0,0.1);">
    <h2>Registro de Curso Nuevo</h2>
    <form action="registrarCurso" method="POST">
        <div style="margin-bottom: 10px; text-align: left; margin-left: 20px;">
            <label style="display:inline-block; width:100px;">Código:</label>
            <input type="text" name="codigo" required>
        </div>
        <div style="margin-bottom: 10px; text-align: left; margin-left: 20px;">
            <label style="display:inline-block; width:100px;">Nombre:</label>
            <input type="text" name="nombre" required>
        </div>
        <div style="margin-bottom: 10px; text-align: left; margin-left: 20px;">
            <label style="display:inline-block; width:100px;">Créditos:</label>
            <input type="number" name="creditos" min="1" required>
        </div>
        <div style="margin-bottom: 20px; text-align: left; margin-left: 20px;">
            <label style="display:inline-block; width:100px;">Docente:</label>
            <select name="idDocente" required>
                <%
                    ArrayList<docenteDTO> docentes = (ArrayList<docenteDTO>) request.getAttribute("docentes");
                    if (docentes != null) {
                        for (docenteDTO d : docentes) {
                %>
                <option value="<%= d.getIdDocente() %>">[ <%= d.getIdDocente() %> - <%= d.getNombre() %> ]</option>
                <%
                        }
                    }
                %>
            </select>
        </div>
        <button type="submit" style="background-color: #778899; color: white; border: none; padding: 10px 20px; cursor: pointer;">Registrar Curso</button>
    </form>
</div>
</body>
</html>