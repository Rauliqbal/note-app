/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import dao.NoteDAO;
import java.io.IOException;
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
@WebServlet(name = "NoteAddServlet", urlPatterns = {"/add"})
public class NoteAddServlet extends HttpServlet {

    private NoteDAO noteDAO;

    @Override
    public void init() {
        noteDAO = new NoteDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("add.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String title = request.getParameter("title");
        String content = request.getParameter("content");
        
        Note note = new Note();
        
        note.setTitle(title);
        note.setContent(content);
        
        noteDAO.insert(note);
        
//      Redirect
       response.sendRedirect(request.getContextPath() + "/");
    }
}
