<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cts.dao.*"%>
<%@ page import="com.cts.models.*"%>

<%
ArrayList<ShipmentModel> shipment = null;

String sid = request.getParameter("sid");

if(sid != null && !sid.isEmpty()){
    shipment = new Shipmentdao().getShipmentsbyID(Integer.parseInt(sid));
}
%>

<!DOCTYPE html>
<html>

<head>

<title>CTS-MyTracker</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
rel="stylesheet">

<style>

body{
    background:#f4f6f9;
}

.timeline{

    position:relative;
    margin-left:25px;
    border-left:3px solid #fed85d;
}

.timeline-item{

    position:relative;
    padding:20px 20px 20px 35px;
}

.timeline-item::before{

    content:'';
    position:absolute;

    left:-11px;
    top:25px;

    width:18px;
    height:18px;

    background:#fed85d;
    border-radius:50%;
}

.card{

    border-radius:15px;
}

</style>

</head>

<body>

<div class="container py-5">

<div class="row justify-content-center">

<div class="col-lg-9">

<div class="card shadow">

<div class="card-header text-white" style="background-color: #fed85d;">

<h3 class="mb-0">Track Shipment</h3>

</div>

<div class="card-body">

<form method="get">

<div class="input-group">

<input
type="number"
class="form-control"
placeholder="Enter Shipment ID"
name="sid"
required>

<button class="btn" style="background-color: #fed85d;">
Track
</button>

</div>

</form>

</div>

</div>

<%

if(shipment != null){

if(shipment.isEmpty()){

%>

<div class="alert alert-danger mt-4">

Shipment not found.

</div>

<%

}else{

ShipmentModel s = shipment.get(0);

%>

<div class="card mt-4 shadow">

<div class="card-header">

Shipment Details

</div>

<div class="card-body">

<div class="row">

<div class="col-md-6">

<p><b>Shipment ID :</b> <%=sid%></p>

<p><b>Package :</b> <%=s.getPkg_typ()%></p>

<p><b>Delivery :</b> <%=s.getDelivery_typ()%></p>

<p><b>From :</b> <%=s.getU_address()%></p>

<p><b>To :</b> <%=s.getTo_address()%></p>

</div>

<div class="col-md-6">

<p><b>Current Status :</b></p>

<span class="badge bg-success fs-6">
<%=s.getS_status()%>
</span>

<hr>

<p>

<b>Current Location :</b>

<%=s.getS_place()%>

</p>

<p>

<b>Assigned Agent :</b>

<%=s.getAgnt_id()%>

</p>

</div>

</div>

</div>

</div>

<div class="card mt-4 shadow">

<div class="card-header">

Tracking Timeline

</div>

<div class="card-body">

<div class="timeline">

<%

for(ShipmentModel h : shipment){

%>

<div class="timeline-item">

<h6>

<%=h.getS_status()%>

</h6>

<small class="text-muted">

<%=h.getUpdated_at()%>

</small>

</div>

<%

}

%>

</div>

</div>

</div>

<%

}

}

%>

</div>

</div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>

</body>

</html>