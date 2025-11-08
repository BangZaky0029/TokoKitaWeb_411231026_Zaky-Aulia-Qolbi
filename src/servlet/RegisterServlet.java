package servlet;

import service.UserService;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (UserService.isEmailTaken(email) || UserService.isUsernameTaken(username)) {
            req.setAttribute("error", "Email atau Username sudah terdaftar.");
            req.getRequestDispatcher("jsp/register.jsp").forward(req, res);
        } else {
            UserService.register(username, email, password);
            res.sendRedirect("jsp/login.jsp");
        }
    }
}
