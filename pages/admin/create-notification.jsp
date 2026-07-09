<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CTS-Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet"
        integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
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

        <body>
            <div class="d-flex flex-row justify-content-start align-items-center">
                
                <div class="container p-4 ustify-content-start">
                    <h2>Create Notificaton - Admins Only</h2>
                    <form action="../home/notifications" method="post">
                        <div class="mb-3">
                            <label for="type" class="form-label">Notification Type</label>
                            <select class="form-select form-control" name="type" aria-label="Default select example">
                                <option selected disabled>type</option>
                                <option value="GLOBAL">Global</option>
                                <option value="PROCESSED">Processed</option>
                                <option value="SHIPPED">Shipped</option>
                                <option value="DELIVERED">Delivered</option>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label for="uname" class="form-label">Title</label>
                            <input type="text" class="form-control" id="uname" aria-describedby="usr nameHelp"
                                name="title">
                        </div>
                        <div class="mb-3">
                            <label for="uname" class="form-label">User Id</label>
                            <input type="text" class="form-control" id="uname" aria-describedby="usr nameHelp"
                                name="uid">
                        </div>
                        <div class="mb-3">
                            <label for="InputEmail" class="form-label">Description</label>
                            <input type="text" class="form-control" id="InputEmail" aria-describedby="emailHelp"
                                name="desc">
                        </div>
                        <button type="submit" class="btn btn-primary">Submit</button>
                    </form>
                </div>
            </div>

        </body>
        <%}%>
    
</body>
</html>