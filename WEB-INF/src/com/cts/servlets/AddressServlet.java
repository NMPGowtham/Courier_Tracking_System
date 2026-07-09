package com.cts.servlets;
import com.cts.dao.AddressDao;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.*;
import javax.servlet.http.*;

import com.cts.models.AddressModel;
import java.util.ArrayList;

public class AddressServlet extends HttpServlet{
    public void init(ServletConfig sf){
    }
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session = req.getSession();
        String address = (String)req.getParameter("address");
        int uid = (int) session.getAttribute("uid");
        AddressModel am = new AddressModel(uid,address);
        AddressDao ado = new AddressDao();
        boolean is_sucess = ado.setAddress(am);
        PrintWriter out = res.getWriter();
        if(is_sucess)
            out.println("<script>alert('Address Successfully')"+
                                "window.onload = ()=>{\r\n" +
                                "        sessionStorage.clear();\r\n" + 
                                "        window.location.href = \"pages\\home\\address.jsp\";\r\n" +
                                "    }</script>");
        else
            out.println("<p>Failed to Add Address");
    }
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        HttpSession session = req.getSession();
        int uid = (int) session.getAttribute("uid");
        AddressDao ado = new AddressDao();
        ArrayList<AddressModel> address_list = ado.getAddresseList(uid);
        if(address_list != null){
            RequestDispatcher dispatcher = req.getRequestDispatcher("/pages/home/address.jsp");
            session.setAttribute("address",address_list);
            dispatcher.forward(req,res);
            return;
        }
    }
}
