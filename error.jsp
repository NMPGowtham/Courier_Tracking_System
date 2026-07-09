<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>An Error Occurred</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f8f9fa; }
        .error-container { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        h1 { color: #dc3545; }
        .meta-info { margin-top: 20px; padding: 15px; background: #eee; border-left: 5px solid #dc3545; }
    </style>
    <link rel="icon" type="image/png" href="images/favicon/favicon-96x96.png" sizes="96x96" />
    <link rel="icon" type="image/svg+xml" href="images/favicon/favicon.svg" />
    <link rel="shortcut icon" href="images/favicon/favicon.ico" />
    <link rel="apple-touch-icon" sizes="180x180" href="images/favicon/apple-touch-icon.png" />
    <link rel="manifest" href="images/favicon/site.webmanifest" />
</head>
<body>

<div class="error-container">
    <!-- 1. Automatically display the HTTP Status Code -->
    <h1>Error ${requestScope['javax.servlet.error.status_code']}</h1>
    
    <p>Oops! Something went wrong on our end.</p>
    
    <div class="meta-info">
        <!-- 2. Automatically display the Error Message -->
        <p><strong>Message:</strong> ${requestScope['javax.servlet.error.message']}</p>
        
        <!-- 3. Optional: Automatically display the broken URL request -->
        <p><strong>Requested URI:</strong> ${requestScope['javax.servlet.error.request_uri']}</p>
    </div>
    
    <p><a href="${pageContext.request.contextPath}/">Return to Home Page</a></p>
</div>

</body>
</html>
