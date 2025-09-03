package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.TodoTaskDAO;
import model.TaskInfo;

/**
 * Servlet implementation class TaskUpdateServlet
 */
@WebServlet("/TaskUpdateServlet")
public class TaskUpdateServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        TodoTaskDAO dao = new TodoTaskDAO();
        TaskInfo taskInfo = dao.findById(id);

        req.setAttribute("taskInfo", taskInfo);
        RequestDispatcher rd = req.getRequestDispatcher("taskdetail.jsp");
        rd.forward(req, res);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        int id = Integer.parseInt(req.getParameter("id"));
        String title = req.getParameter("title");
        String description = req.getParameter("description");
        String dueDate = req.getParameter("dueDate");
        String status = req.getParameter("status");

        TaskInfo taskInfo = new TaskInfo();
        TodoTaskDAO dao = new TodoTaskDAO();
        dao.update(taskInfo);

        res.sendRedirect("TaskListServlet");
    }
}
