<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.cts.models.*" %>
<%@ page import="com.cts.dao.*" %>
<%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CTS-add Agent</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet"
                    integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
                    crossorigin="anonymous">
</head>
<body>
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

        <body>
            <div class="d-flex flex-row justify-content-start align-items-center">
                <%-- getAgentsWithoutCompany() --%>
                <div class="container p-4 ustify-content-start">
                    <h2>Add Agent - Admins Only</h2>
                    <form action="../admin/add-agent" method="post">
                    <div class="mb-3">
                        <label for="type" class="form-label">Select Agent</label>
                        <select class="form-select form-control" name="agent_id" aria-label="Default select example">
                            <option selected disabled>SELECT</option>
                            <% ArrayList<UserDetailsModel> agents = new AgentDao().getAgentsWithoutCompany() ;

                                            if (agents != null) {
                                                for (UserDetailsModel a : agents) {
                                                    out.println("<option value= '" + a.getUid() + "'>" + a.getUsername()+"-"+a.getEmail() + "</option>");
                                                }
                                            }else{
                                            out.println("<option disabled>No Agents Found</option>");
                                            }%>
                            
                        </select><a href="createUser.jsp">Add new USER</a>
                    </div>
                    <div class="mb-3">
                        <label for="type" class="form-label">Select Company</label>
                        <select class="form-select form-control" name="company_id" aria-label="Default select example">
                            <option selected disabled>SELECT</option>
                            <% ArrayList<AgentCompanyModel> companies = new AgentCompanyDao().getCompanies() ;

                                            if (companies != null) {
                                                for (AgentCompanyModel c : companies) {
                                                    out.println("<option value= '" + c.getC_id() + "'>" + c.getC_name() + "</option>");
                                                }
                                            }else{
                                            out.println("<option disabled>No Agents Found</option>");
                                            }%>
                            
                        </select><a href="create-agent-company.jsp">Add new Company</a>
                    </div>
                        <button type="submit" class="btn btn-primary">Submit</button>
                    </form>
                </div>
            </div>

        </body>
        <%}%>
</body>
</html>