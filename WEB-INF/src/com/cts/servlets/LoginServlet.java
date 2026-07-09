package com.cts.servlets;
import javax.servlet.*;
import javax.servlet.http.*;

import com.cts.dao.AddressDao;
import com.cts.dao.UserDao;
import com.cts.models.AddressModel;
import com.cts.models.UserDetailsModel;
import java.io.IOException;
import java.util.ArrayList;

public class LoginServlet extends HttpServlet {
    UserDao ud = null ;
    public void init(ServletConfig sf){
        ud = new UserDao();
    }
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        HttpSession session = req.getSession();
        UserDetailsModel udm = new UserDetailsModel();
        udm.setEmail(req.getParameter("email"));
        udm.setPassword(req.getParameter("password"));
        UserDetailsModel user = ud.login(udm);
        if(user != null){
            session.setAttribute("uid",user.getUid());
            session.setAttribute("uname",user.getUsername());
            session.setAttribute("email", user.getEmail());
            if(!user.getRole().equals("")){
                req.setAttribute("successMessage", "Login Successful!");
                session.setAttribute("userType",user.getRole());
                req.setAttribute("userType",user.getRole());
                AddressDao ado = new AddressDao();
                ArrayList<AddressModel> address_list = ado.getAddresseList(udm.getUid());
                session.setAttribute("address",address_list);
            }else{
                req.setAttribute("successMessage", "Login Failed!");
            }
            
            RequestDispatcher dispatcher = req.getRequestDispatcher("/pages/authjsps/login-success.jsp?success="+user);
            dispatcher.forward(req,res);
            return;
        }else{
            res.sendError(HttpServletResponse.SC_FORBIDDEN,"Username or password is incorrect.");
        }
    }
}
