<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CTS-Userlogin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
</head>
<body>
    <%String role = (String)session.getAttribute("userType");
        if(role != null){
            response.sendRedirect("home.jsp");
            return;
        }
    %>

    <div class="container-fluid" style="align-items: center; justify-content:center; ">
        <div class="card" style="width: 18rem;padding: 2%;    justify-content: center; justify-self: center; vertical-align: middle;">
            <img src="../images/success_ic.png" class="card-img-top" alt="sucess_icon" width="30%" height="30%">
            <h2 class="card-title">${successMessage}</h2>
            <a class="card-link" href="../pages/login.html">go to Login</a>
        </div>
    </div>
</body>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
</html>