package com.cts.servlets;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

import com.cts.dao.UserDao;
import com.cts.models.UserDetailsModel;
import java.util.ArrayList;

public class UserDetailsServlet extends HttpServlet {
    UserDao ud = null;
    public void init(ServletConfig sf){
        
        ud = new UserDao();
    }
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        HttpSession session = req.getSession();
        ArrayList<UserDetailsModel> usrs = ud.getUsers();
        
        if(usrs != null){
            RequestDispatcher dispatcher = req.getRequestDispatcher("/pages/admin/all-users.jsp");
            session.setAttribute("users",usrs);
            dispatcher.forward(req,res);
            return;
        }
    }
    public void doPost(HttpServletRequest req , HttpServletResponse res)throws ServletException , IOException{
        HttpSession session = req.getSession();
        UserDetailsModel usr = ud.getUser(Integer.parseInt(req.getParameter("uid")));
        if(usr != null)
            session.setAttribute("profile",usr);
    }
}
