<%@ page import="java.util.*,com.inventory.model.Product" %>

<!DOCTYPE html>
<html>
<head>
<title>Products</title>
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
<div class="container mt-5">

<h2>Products</h2>

<table class="table table-bordered">

<tr>
<th>ID</th>
<th>Name</th>
<th>Quantity</th>
<th>Price</th>
<th>Action</th>
</tr>

<%
List<Product> list=(List<Product>)request.getAttribute("productList");
for(Product p:list){
%>

<tr>
<td><%=p.getId()%></td>
<td><%=p.getName()%></td>
<td><%=p.getQuantity()%></td>
<td><%=p.getPrice()%></td>
<td>
<%-- "delete?id=<%=p.getId()%>" --%>
<a href="delete?id=<%=p.getId()%>" class="btn btn-danger btn-sm">Delete</a>
<a href="edit?id=<%=p.getId()%>" class="btn btn-danger btn-sm">Edit</a>
</td>
</tr>

<% } %>

</table>

</div>

</body>
</html>