<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ page import="com.cts.models.*" %>
        <%@ page import="java.util.ArrayList" %>
            <!DOCTYPE html>
            <html>

            <head>
                <title>My Addresses</title>

                <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet"
                    integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
                    crossorigin="anonymous">
            </head>

            <body class="bg-light">


                <div class="card mt-4 shadow-sm">

                    <div class="card-header">
                        <h5 class="mb-0">Saved Addresses</h5>
                        <form action="./address" method="get">
                            <button type="submit">Refresh</button>
                        </form>
                    </div>


                    <div class="card-body">

                        <table class="table table-striped table-hover">

                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Address</th>
                                </tr>
                            </thead>

                            <tbody>
                                <% ArrayList<AddressModel> addresses = (ArrayList<AddressModel>)session.getAttribute("address");

                                        if(addresses != null){
                                        for(AddressModel a : addresses){
                                        %>

                                        <tr>
                                            <td>
                                                <%=a.getAid()%>
                                            </td>

                                            <td>
                                                <%=a.getAddress()%>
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

            </html>