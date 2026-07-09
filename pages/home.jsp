<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.cts.models.*" %>
<%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CTS-Home</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet"
        integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
    <link rel="icon" type="image/png" href="../images/favicon/favicon-96x96.png" sizes="96x96" />
    <link rel="icon" type="image/svg+xml" href="../images/favicon/favicon.svg" />
    <link rel="shortcut icon" href="../images/favicon/favicon.ico" />
    <link rel="apple-touch-icon" sizes="180x180" href="../images/favicon/apple-touch-icon.png" />
    <link rel="manifest" href="../images/favicon/site.webmanifest" />
</head>
<body><%String role = (String)session.getAttribute("userType");
  String uname = (String)session.getAttribute("uname");
        if(role == null){
            response.sendRedirect("login.html");
            return;
        }
    %>
    <nav class="navbar navbar-expand navbar-light p-2 flex d-flex flex-row justify-content-between center" style="background-color: #fed85d;">
        <a class="navbar-brand" href="#">Courier Tracker</a>
        <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarsExample02" aria-controls="navbarsExample02" aria-expanded="false" aria-label="Toggle navigation">
          <span class="navbar-toggler-icon"></span>
        </button>
      
        <div class="collapse navbar-collapse" id="navbarsExample02">
          <ul class="navbar-nav mr-auto">
            <li class="nav-item active">
              <a class="nav-link" href="home.jsp">Home</span></a>
            </li>
            <li class="nav-item">
              <a class="nav-link" href="track/mytracker.jsp">Track Shipment</a>
            </li>
            <% 
            if("ADMIN".equals(role)){
            %>
            <li class="nav-item">
              <a class="nav-link" href="admin/createUser.jsp">Create User</a>
            </li>
            <li class="nav-item">
              <a class="nav-link" href="admin/users">Manage Users</a>
            </li>
            <%}%>
            <li class="nav-item">
              <a class="nav-link" href="home/notifications">Notifications</a>
            </li>
          </ul>
          <!-- <form class="form-inline my-2 my-md-0">
            <input class="form-control" type="text" placeholder="Search">
          </form> -->
          <a href="logout.jsp"><button class="btn btn-secondary" type="button">Logout</button></a>
        </div>
      </nav>
      <div class="container col-xl-10 col-xxl-8 px-4 py-5">
    <div class="row align-items-center g-lg-5 py-5">
      <div class="col-lg-7 text-center text-lg-start">
        <h1 class="display-4 fw-bold lh-1 mb-3">Welcome,</h1>
        <p class="col-lg-10 fs-4"><%=uname%> (<%=role%>)</p>
      </div>

      <div class="col-md-10 mx-auto col-lg-5">
        <form action="./shipment" method="post" class="p-4 p-md-5 border rounded-3 bg-light">
          <h2>Create Shipments</h2>
          <div class="mb-3">
                    <label for="type" class="form-label">Select From Address</label>
                    <select class="form-select form-control" name="address_id" aria-label="Default select example">
                        <option selected disabled>type</option>
                        <% ArrayList<AddressModel> addresses = (ArrayList<AddressModel>)session.getAttribute("address");

                                        if (addresses != null) {
                                            for (AddressModel a : addresses) {
                                                out.println("<option value= '" + a.getAid() + "'>" + a.getAddress() + "</option>");
                                            }
                                        }else{
                                          out.println("<option disabled>No Address Found</option>");
                                        }%>
                        
                    </select><a href="home/AddAddress.jsp">Add new Address</a>
          </div>
          <div class="form-floating mb-3">
            <input type="text" class="form-control" id="floatingInput1" name="to_address" placeholder="name@example.com">
            <label for="floatingInput1">To Address</label>
          </div>
          <div class="mb-3">
                    <label for="type" class="form-label">Select Package Type</label>
          <select class="form-select form-control" name="pkg_type" aria-label="Default select example">
                        <option selected disabled>type</option>
                        <option value="CARGO">Cargo</option>
                        <option value="FRAGILE">Fragile Package</option>
                        <option value="INFLAMABLE">Inflamable</option>
                        <option value="CONFIDENTIAL">Confidential</option>
                        
                    </select>
                  </div>
                  <div class="mb-3">
                    <label for="type" class="form-label">Select Delivery Type</label>
          <select class="form-select form-control" name="delivery_type" aria-label="Default select example">
                        <option selected disabled>type</option>
                        <option value="FAST">Fast</option>
                        <option value="EXPRESS">Express</option>
                        <option value="STANDARD">STANDARD</option>
                        
                    </select>
                    </div>
          
          <button class="w-100 btn btn-lg btn-primary" type="submit">Create Shipment</button>
          <!-- <hr class="my-4"> -->
        </form>
      </div>
    </div>
  </div>
    <a href="home/address">Address</a>
    <a href="home/AddAddress.jsp">Add Address</a>
    
</body>
</html>