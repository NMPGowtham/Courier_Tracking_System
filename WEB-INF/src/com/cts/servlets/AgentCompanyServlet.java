package com.cts.servlets;

import com.cts.dao.AgentCompanyDao;
import com.cts.models.AgentCompanyModel;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.*;
import javax.servlet.http.*;

public class AgentCompanyServlet extends HttpServlet{
    AgentCompanyDao acd = null;
    AgentCompanyModel acm = null;
    
    public void init(ServletConfig sf){
        acd = new AgentCompanyDao();
        acm = new AgentCompanyModel();
    }
    public void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException{
        ArrayList<AgentCompanyModel> company_list = acd.getCompanies();
        HttpSession session = req.getSession();
        if(company_list != null){
            session.setAttribute("company_list",company_list);
            RequestDispatcher dispatcher  = req.getRequestDispatcher("/pages/admin/agent-company.jsp");
            dispatcher.forward(req,res);
        }
    }
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        acm.setC_name(req.getParameter("c_name"));
        boolean success = acd.setAgentCompany(acm);
        if(success){
            res.sendRedirect("/cts/pages/admin/agent-company");
            return;
        }else{
            PrintWriter out = res.getWriter();
            out.println("<script>alert('Failed to Create Company')</script>");
        }
    }
}
