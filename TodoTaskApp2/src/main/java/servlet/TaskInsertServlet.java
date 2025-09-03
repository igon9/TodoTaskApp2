package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.TodoTaskDAO;
import model.TaskInfo;

/**
 * Servlet implementation class TaskInsertServlet
 */
@WebServlet("/TaskInsertServlet")
public class TaskInsertServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String title = req.getParameter("title");
        String description = req.getParameter("description");
        String dueDate = req.getParameter("dueDate");
        String status = req.getParameter("status");

        TaskInfo taskInfo = new TaskInfo();
        TodoTaskDAO dao = new TodoTaskDAO();
        dao.insert(taskInfo);

        res.sendRedirect("TaskListServlet");
    }
}
