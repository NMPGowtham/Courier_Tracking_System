package com.cts.servlets;

import javax.servlet.*;
import javax.servlet.http.*;

import com.cts.dao.NotificationDao;
import com.cts.models.NotificationModel;

import java.io.IOException;
import java.util.ArrayList;

public class NotificationServlet extends HttpServlet {
    NotificationDao ndao = new NotificationDao();
    public void init(ServletConfig sf){
    }
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException , IOException{
        HttpSession session = req.getSession();
        int uid = (int)session.getAttribute("uid");
        ArrayList<NotificationModel> nm = ndao.getNotifications(uid);
        if(nm != null){
            session.setAttribute("notifications",nm);
            RequestDispatcher dispatcher = req.getRequestDispatcher("/pages/home/notification.jsp");
            dispatcher.forward(req,res);
            return;
        }
    }
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException , IOException{
        
        int uid = Integer.parseInt( req.getParameter("uid"));
        String type = (String) req.getParameter("type");
        String title = (String) req.getParameter("title");
        String desc = (String) req.getParameter("desc");

        NotificationModel n = new NotificationModel();
        n.setN_desc(desc);
        n.setUid(uid);
        n.setN_title(title);
        n.setN_type(type);
        boolean success = ndao.createNotification(n);
        if(success){
            res.sendRedirect("/pages/home/notification");
            return;
        }
    }
}
