/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import dao.NoteDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Note;

/**
 *
 * @author Rauliqbal
 */
@WebServlet(name = "NoteListServlet", urlPatterns = {"/notes"})
public class NoteListServlet extends HttpServlet {
    private NoteDAO noteDAO = new NoteDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        List<Note> notes = noteDAO.getAll();
        
        request.setAttribute("notes", notes);
        request.getRequestDispatcher("index.jsp").forward(request, response);
        
    }
}
