package lab9.lab9_20227191.servlet;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

import lab9.lab9_20227191.dto.docenteDTO;
import lab9.lab9_20227191.dto.cursoDTO;
import lab9.lab9_20227191.dao.cursoDAO;
import lab9.lab9_20227191.dao.docenteDAO;


@WebServlet({"/", "/registrarCurso"})

public class cursoSERVLET extends HttpServlet{

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        docenteDAO docenteDAO = new docenteDAO();
        request.setAttribute("docentes", docenteDAO.listarDocentes());
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getServletPath();
        if ("/registrarCurso".equals(action)) {
            String codigo = request.getParameter("codigo");
            String nombre = request.getParameter("nombre");
            int creditos = Integer.parseInt(request.getParameter("creditos"));
            int idDocente = Integer.parseInt(request.getParameter("idDocente"));

            docenteDAO docenteDAO = new docenteDAO();
            docenteDTO docente = docenteDAO.obtenerDocentes(idDocente);


            cursoDTO curso = new cursoDTO(0, codigo, nombre, creditos, docente);

            cursoDAO cursoDAO = new cursoDAO();
            cursoDAO.registrar(curso);

            request.setAttribute("curso", curso);
            request.getRequestDispatcher("resultado.jsp").forward(request, response);
        }


    }


}
