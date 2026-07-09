package com.cts.servlets;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import com.cts.dao.UserDao;
import com.cts.models.UserDetailsModel;

public class RegisterServlet extends HttpServlet {
    UserDao ud = null ;
    public void init(ServletConfig sf){
        ud = new UserDao();
    }
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        HttpSession session = req.getSession();
        UserDetailsModel udm = new UserDetailsModel();
        udm.setEmail( req.getParameter("email"));
        udm.setPassword(req.getParameter("password"));
        udm.setUsername(req.getParameter("uname"));
        udm.setPhone( req.getParameter("phone"));
        udm.setRole(req.getParameter("role"));
        boolean user = ud.register(udm);
        if(user){
            session.setAttribute("uid",udm.getUid());
            session.setAttribute("email", udm.getEmail());
            session.setAttribute("role",udm.getRole());
            req.setAttribute("successMessage", "Registration Successful!");
            RequestDispatcher dispatcher = req.getRequestDispatcher("/pages/authjsps/register-success.jsp?success="+user);
            dispatcher.forward(req,res);
            return;
        }else{
            res.sendError(HttpServletResponse.SC_FORBIDDEN,"Email already Exists");
            req.setAttribute("successMessage", "Registration Failed!");
        }
    }
}
