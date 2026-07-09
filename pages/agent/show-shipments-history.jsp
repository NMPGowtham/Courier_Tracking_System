<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.cts.models.*" %>
<%@ page import="com.cts.dao.*" %>
<%@ page import="java.util.ArrayList" %>
            <!DOCTYPE html>
            <html>

            <head>
                <title>Shipment History</title>

                <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet"
                    integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
                    crossorigin="anonymous">
            </head>
            <%String role=(String)session.getAttribute("userType"); if(!"ADMIN".equals(role) && !"AGENT".equals(role)){ %>
    <style>
        .custom-bg {
            background: linear-gradient(to right, #e2e8f0, #e5e7eb);
        }

        .custom-btn:hover {
            background-color: #fed85d !important;
            transition: background-color 0.3s ease-in-out;
        }

        @media (prefers-color-scheme: dark) {
            .custom-bg {
                background: linear-gradient(to right, #1f2937, #111827);
                color: white !important;
            }

            .custom-btn {
                background-color: #374151 !important;
                color: white !important;
            }

            .custom-btn:hover {
                background-color: #4b5563 !important;
            }
        }
    </style>

    <body>
        <div class="custom-bg text-dark">
            <div class="d-flex align-items-center justify-content-center min-vh-100 px-2">
                <div class="text-center">
                    <h1 class="display-1 fw-bold">403</h1>
                    <p class="fs-2 fw-medium mt-4">Oops! Access Forbidden</p>
                    <p class="mt-4 mb-5">The page you're looking for cannot be accessed.</p>
                    <a href="/cts" class="btn btn-light fw-semibold rounded-pill px-4 py-2 custom-btn">
                        Go Home
                    </a>
                </div>
            </div>
        </div>
    </body>

    <% }else{ %>

            <body class="bg-light">


                <div class="card mt-4 shadow-sm">

                    <div class="card-header">
                        <h5 class="mb-0">Shipment History</h5>
                            <button onclick="window.location.reload()">Refresh</button>
                    </div>


                    <div class="card-body">

                        <table class="table table-striped table-hover">

                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Shipment Id</th>
                                    <th>Agent id</th>
                                    <th>Updated at</th>
                                </tr>
                            </thead>

                            <tbody>
                                <% ArrayList<ShipmentHistoryModel> history = new Shipmentdao().getShipmentsHistory((int)session.getAttribute("uid"));

                                        if(history != null){
                                        for(ShipmentHistoryModel s : history){
                                        %>

                                        <tr>
                                            <td>
                                                <%=s.getShid()%>
                                            </td>
                                            <td>
                                                <%=s.getSid()%>
                                            </td>
                                            <td>
                                                <%=s.getAgent_id()%>
                                            </td>

                                            <td>
                                                <%=s.getUpdated_at()%>
                                            </td>
                                        </tr>

                                        <% } }else{ %>
                                            <tr>
                                                <td colspan="2" class="text-center">
                                                    No Record Found
                                                </td>
                                            </tr>
                                            <% }%>
                            </tbody>

                        </table>

                    </div>
                </div>

                </div>

            </body>
<% } %>
            </html>