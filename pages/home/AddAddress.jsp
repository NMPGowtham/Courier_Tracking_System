<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CTS-Add Address</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
</head>
<body>
    <div class="container mt-4">

    <div class="card shadow-sm">
        <div class="card-header bg-primary text-white">
            <h4 class="mb-0">Manage Addresses</h4>
        </div>

        <div class="card-body">

            <form action="./address" method="post">

                <div class="mb-3">
                    <label class="form-label">
                        Add New Address
                    </label>

                    <textarea
                        class="form-control"
                        name="address"
                        rows="4"
                        placeholder="Enter full address..."
                        required></textarea>
                </div>

                <button type="submit" class="btn btn-success">
                    Save Address
                </button>

            </form>

        </div>
    </div>
</body>
</html>