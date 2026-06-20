<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="lab9.lab9_20227191.dto.cursoDTO" %>
<html>
<head>
  <title>Resultado</title>
</head>
<body style="font-family: Arial, sans-serif; background-color: #fcfcfc;">
<br><br>
<div style="border: 1px solid #ddd; background-color: white; padding: 20px; width: 500px; margin: auto; box-shadow: 0 4px 8px rgba(0,0,0,0.1);">
  <h3 style="color: green; text-align: center;">✅ CURSO REGISTRADO EXITOSAMENTE</h3>
  <hr style="border: 0; border-top: 1px solid #ccc; margin-bottom: 20px;">
  <%
    cursoDTO curso = (cursoDTO) request.getAttribute("curso");
    if (curso != null) {
  %>
  <table style="margin: auto; text-align: left;">
    <tr>
      <td style="font-weight: bold; padding: 5px; width: 150px; text-align: right;">Código:</td>
      <td style="padding: 5px;"><%= curso.getCodigo() %></td>
    </tr>
    <tr>
      <td style="font-weight: bold; padding: 5px; text-align: right;">Nombre:</td>
      <td style="padding: 5px;"><%= curso.getNombre() %></td>
    </tr>
    <tr>
      <td style="font-weight: bold; padding: 5px; text-align: right;">Créditos:</td>
      <td style="padding: 5px;"><%= curso.getCreditos() %></td>
    </tr>
    <tr>
      <td style="font-weight: bold; padding: 5px; text-align: right;">Docente Asignado:</td>
      <td style="padding: 5px;"><%= curso.getDocente().getNombre() %> (<%= curso.getDocente().getEspecialidad() %>)</td>
    </tr>
  </table>
  <%
    }
  %>
</div>
<div style="text-align: center; margin-top: 20px;">
  <a href="<%= request.getContextPath() %>/" style="text-decoration: none; color: blue;">Volver al inicio</a>
</div>
</body>
</html>