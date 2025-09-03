package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.TodoTaskDAO;
import model.TaskInfo;

/**
 * Servlet implementation class TaskListServlet
 */
//@WebServlet("/tasklist")
//public class TaskListServlet extends HttpServlet {
//    //protected void doGet(HttpServletRequest request, HttpServletResponse response)
//	
//	protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        HttpSession session = request.getSession(false);
//        if(session == null || session.getAttribute("userId") == null) {
//            request.setAttribute("errorMsg", "セッションが切れていますので、再度ログインして下さい。");
//            request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
//            return;
//        }
//
//        TodoTaskDAO dao = new TodoTaskDAO();
//        List<TaskInfo> list = dao.findAll();
//        request.setAttribute("taskList", list);
//
//        request.getRequestDispatcher("jsp/tasklist.jsp").forward(request, response);
//    }
//}
@WebServlet("/tasklist")
public class TaskListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);  // GET でも同じ処理を使う
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("userId") == null) {
            request.setAttribute("errorMsg", "セッションが切れていますので、再度ログインして下さい。");
            request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
            return;
        }

        TodoTaskDAO dao = new TodoTaskDAO();
        List<TaskInfo> list = dao.findAll();
        request.setAttribute("taskList", list);

        request.getRequestDispatcher("jsp/tasklist.jsp").forward(request, response);
    }
}
