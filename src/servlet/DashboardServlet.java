package servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class DashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        if (req.getSession().getAttribute("user") == null) {
            res.sendRedirect("jsp/login.jsp");
        } else {
            req.getRequestDispatcher("jsp/dashboard.jsp").forward(req, res);
        }
    }
}
