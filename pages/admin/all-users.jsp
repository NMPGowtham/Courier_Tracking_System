<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ page import="com.cts.models.*" %>
        <%@ page import="java.util.ArrayList" %>
            <!DOCTYPE html>
            <html lang="en">

            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>CTS-Admin</title>
                <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet"
                    integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
                    crossorigin="anonymous">
            </head>

            <%String role=(String)session.getAttribute("userType"); if(!"ADMIN".equals(role)){ %>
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
                        <h5 class="mb-0">All Users</h5>
                        <form action="./users" method="get">
                            <button type="submit">Refresh</button>
                        </form>
                    </div>

                    <div class="card-body">

                        <table class="table table-striped table-hover">

                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>UserName</th>
                                    <th>Email</th>
                                    <th>Status</th>
                                    <th>Action</th>
                                </tr>
                            </thead>

                            <tbody>
                                <% ArrayList<UserDetailsModel> users = (ArrayList<UserDetailsModel>
                                        )session.getAttribute("users");
                                        
                                        if(users != null){
                                        for(UserDetailsModel u : users){
                                        %>

                                        <tr>
                                            <td>
                                                <%=u.getUid()%>
                                            </td>

                                            <td>
                                                <%=u.getUsername()%>
                                            </td>
                                            <td>
                                                <%=u.getEmail()%>
                                            </td>
                                            <td>
                                                <%=u.getStatus()%>
                                            </td>
                                            <td>
                                                <button type="button">Edit</button>
                                                <button type="button">Delete</button>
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
<%}%>
            </html>