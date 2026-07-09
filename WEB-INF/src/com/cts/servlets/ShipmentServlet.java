package com.cts.servlets;
import com.cts.dao.Shipmentdao;
import com.cts.models.ShipmentModel;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.*;
import javax.servlet.http.*;


public class ShipmentServlet extends HttpServlet {
    Shipmentdao sdo = null;
    ShipmentModel sm = null;
    public void init(ServletConfig sf){
        sdo = new Shipmentdao();
        sm = new ShipmentModel();
    }

    public void doGet(HttpServletRequest req, HttpServletResponse res)throws ServletException ,IOException {
        HttpSession session = req.getSession(); 
        ArrayList<ShipmentModel> s_list = new ArrayList<>();
    }

    public void doPost(HttpServletRequest req, HttpServletResponse res)throws ServletException ,IOException {
        HttpSession session = req.getSession();
        int uid = (int)session.getAttribute("uid");
        sm.setFrom_address(Integer.parseInt(req.getParameter("address_id")));
        sm.setTo_address(req.getParameter("to_address"));
        sm.setDelivery_typ(req.getParameter("delivery_type"));
        sm.setPkg_typ(req.getParameter("pkg_type"));
        boolean success = sdo.createShipment(uid, sm);
        if(success){
            req.setAttribute("successMessage", "Created Successful!");
            res.sendRedirect("shipment/shipment-success.jsp");
            return;
        }
    }
}
