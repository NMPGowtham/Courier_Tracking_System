<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.cts.models.*" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Date"%>
<!DOCTYPE html>
<html>
<head>
    <title>Notifications</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-4">

    <div class="card shadow-sm">

        <div class="card-header bg-dark text-white">
            <h4 class="mb-0">
                Notifications
            </h4>
        </div>

        <div class="card-body">
            <div class="flex flex-d flex-rows">
            <a class="p-2" href="../home.jsp"><button class="btn btn-secondary card-btn m-2" >Back</button></a>
            <%String role=(String)session.getAttribute("userType"); if("ADMIN".equals(role)){ %>
            <a class="p-2" href="../admin/create-notification.jsp"><button class="btn btn-secondary card-btn m-2" >Create Notification</button></a>
            <%}%>
        </div>
            <div class="list-group">

                <%
                ArrayList<NotificationModel> notifications = (ArrayList<NotificationModel>)session.getAttribute("notifications");

                if(notifications != null & !notifications.isEmpty()){
                for(NotificationModel n : notifications){
                %>

                <div class="list-group-item">

                    <div class="d-flex justify-content-between">

                        <div>

                            <h6 class="mb-1">
                                <%=n.getN_title()%>
                            </h6>

                            <p class="mb-1">
                                <%=n.getN_desc()%>
                            </p>

                            <small class="text-muted">
                                <%=n.getCreateted_at()%>
                            </small>

                        </div>

                        <div>

                            <span class="badge bg-success">
                                New
                            </span>

                        </div>

                    </div>

                </div>

                

                <%
                }
            }else{
                %>
                <p>No Notifications Found</p>
                <%}%>
                
            </div>
            
        </div>
        
    </div>

</div>

</body>
</html>