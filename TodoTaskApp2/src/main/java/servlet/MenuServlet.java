package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MenuServlet
 */
@WebServlet("/MenuServlet")
public class MenuServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
	//protected void doPost(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {
        RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
        rd.forward(req, res);
    }
}
