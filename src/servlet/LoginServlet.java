package servlet;

import service.UserService;
import model.User;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User user = UserService.login(username, password);
        if (user != null) {
            req.getSession().setAttribute("user", user);
            if (!user.isVerified()) {
                res.sendRedirect("jsp/verify.jsp");
            } else {
                res.sendRedirect("jsp/dashboard.jsp");
            }
        }
        } else {
            req.setAttribute("error", "Login gagal. Periksa username dan password.");
            req.getRequestDispatcher("jsp/login.jsp").forward(req, res);
        }
    }
}
