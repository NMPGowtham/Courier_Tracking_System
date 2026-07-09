<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CTS-Userlogin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
</head>
<!-- <%--String role = (String)session.getAttribute("userType");
        if(role != null){
            response.sendRedirect("home.jsp");
            return;
        }
    --%> -->
<body>
    <div class="container-fluid" style="align-items: center; justify-content:center; ">
        <div class="card" style="width: 20rem;padding: 2%;    justify-content: center; justify-self: center; vertical-align: middle;">
            <div class="card-img-top">
                <img src="../images/success_ic.png" style="padding: auto;" alt="sucess_icon" width="40%" height="40%">
            </div>
            <h2 class="card-title">${successMessage}</h2>
            <p class="card-subtitle">
                <img src="../images/loading_spinner.gif" alt="loading..." width="20%" height="20%"> Redirecting to Home
            </p>
            <p class="mt-2">if not redirected click <a class="card-link" href="../pages/home.jsp">go to Home</a></p>
        </div>
    </div>
</body>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous">
</script>
<Script>
    window.onload = ()=>{
        window.location.href = "home.jsp";
    }
</Script>
</html>