<!DOCTYPE html>
<html>
<head>
<title>Add Product</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow">
  <div class="container-fluid">

    <a class="navbar-brand fw-bold" href="index.jsp">Inventory</a>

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
<div class="container mt-5">
<div class="card p-4 shadow">

<h2>Update Product</h2>
<%@ page import="com.inventory.model.Product" %>
<%
Product p = (Product) request.getAttribute("product");
%>
<form action="updateProduct" method="post">

<input type="hidden" name="id" value="<%= p.getId() %>" >
<input name="name" class="form-control mb-3" value="<%= p.getName() %>" placeholder="Name">
<input name="quantity" class="form-control mb-3" value="<%= p.getQuantity() %>" placeholder="Quantity">
<input name="price" class="form-control mb-3" value="<%= p.getPrice() %>" placeholder="Price">

<button class="btn btn-primary">Update Product</button>

</form>

</div>
</div>

</body>
</html>