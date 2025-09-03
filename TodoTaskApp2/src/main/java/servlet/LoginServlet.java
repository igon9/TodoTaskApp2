package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.TodoTaskDAO;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // login.jsp を表示
        request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	request.setCharacterEncoding("utf-8");
        String userId = request.getParameter("userId");
        String userPass = request.getParameter("userPass");
        
        System.out.println("入力されたID: " + userId);
        System.out.println("入力されたPASS: " + userPass);

        TodoTaskDAO dao = new TodoTaskDAO();
        boolean result = dao.loginCheck(userId, userPass);
        
//        if (dao.loginCheck(userId, userPass)) {
//            HttpSession session = request.getSession();
//            session.setAttribute("userId", userId);
//            response.sendRedirect("MenuServlet");
//        } else {
//            request.setAttribute("errorMsg", "ユーザーIDまたはパスワードが違います");
//            request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
//        }
        if (result) {
            HttpSession session = request.getSession();
            session.setAttribute("userId", userId);
            // JSP にフォワード
            request.getRequestDispatcher("jsp/menu.jsp").forward(request, response);
        } else {
            request.setAttribute("errorMsg", "ユーザーIDまたはパスワードが違います");
            request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
        }
        
        
        
        
        
        
        
        
    }
}