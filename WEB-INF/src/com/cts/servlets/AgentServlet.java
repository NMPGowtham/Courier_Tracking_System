package com.cts.servlets;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

import com.cts.dao.AgentDao;
import com.cts.dao.NotificationDao;
import com.cts.models.AgentModel;
import com.cts.models.NotificationModel;

public class AgentServlet extends HttpServlet {
    public void init(ServletConfig sf){

    }
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        HttpSession session = req.getSession();
        AgentModel am = new AgentModel();
        am.setUid(Integer.parseInt(req.getParameter("agent_id")));
        am.setC_id(Integer.parseInt(req.getParameter("company_id")));
        boolean success = new AgentDao().setAgent(am);
        NotificationDao ndao = new NotificationDao();
        NotificationModel nm = new NotificationModel();
        nm.setN_title("Agent Notice ");
        nm.setN_desc("You are added to company");
        ndao.createNotification(nm);
        if(success){
            req.setAttribute("successMessage", "Assigning Agent Successful!");
        }else{
            req.setAttribute("successMessage", "Assigning Agent Failed!");
        }
        res.sendRedirect("agent-success.jsp");
            return;
    }
}
