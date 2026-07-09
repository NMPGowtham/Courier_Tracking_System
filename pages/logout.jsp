<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>LogOut-account</title>
    <link rel="icon" type="image/png" href="../images/favicon/favicon-96x96.png" sizes="96x96" />
    <link rel="icon" type="image/svg+xml" href="../images/favicon/favicon.svg" />
    <link rel="shortcut icon" href="../images/favicon/favicon.ico" />
    <link rel="apple-touch-icon" sizes="180x180" href="../images/favicon/apple-touch-icon.png" />
    <link rel="manifest" href="../images/favicon/site.webmanifest" />
</head>
<body>
    <%if(session != null){ session.invalidate();}%>

    <div class="container-fluid" style="align-items: center; justify-content:center; ">
        <div class="card" style="width: 20rem;padding: 2%;    justify-content: center; justify-self: center; vertical-align: middle;">
            <div class="card-img-top">
                <img src="../images/success_ic.png" style="padding: auto;" alt="sucess_icon" width="40%" height="40%">
            </div>
            <h2 class="card-title">LogOut Successfull!</h2>
            <p class="card-subtitle">
                <img src="../images/loading_spinner.gif" alt="loading..." width="20%" height="20%"> Redirecting to Login
            </p>
            <p class="mt-2">if not redirected click <a class="card-link" href="../index.html">go to Home</a></p>
        </div>
    </div>

</body>
<script>
    window.onload = ()=>{
        sessionStorage.clear();
        window.location.href = "login.html";
    }
</script>
</html>