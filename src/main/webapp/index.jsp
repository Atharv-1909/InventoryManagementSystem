<!DOCTYPE html>
<html>
<head>
<title>Inventory</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow">
  <div class="container-fluid">

    <a class="navbar-brand fw-bold" href="index.jsp"> Inventory</a>

    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
      <span class="navbar-toggler-icon"></span>
    </button>

    <div class="collapse navbar-collapse" id="navbarNav">
      <ul class="navbar-nav ms-auto">

        <li class="nav-item">
          <a class="nav-link" href="index.jsp">Home</a>
        </li>

        <li class="nav-item">
          <a class="nav-link" href="addProduct.jsp">Add Product</a>
        </li>

        <li class="nav-item">
          <a class="nav-link" href="viewProducts">View Products</a>
        </li>

      </ul>
    </div>

  </div>
</nav>
<div class="container text-center mt-5">
    <h1>Inventory System</h1>

    <a href="addProduct.jsp" class="btn btn-primary m-3">Add Product</a>
    <a href="viewProducts" class="btn btn-success m-3">View Products</a>
</div>

</body>
</html>