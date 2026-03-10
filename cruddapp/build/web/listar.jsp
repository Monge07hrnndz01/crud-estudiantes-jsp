<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.estudiante" %>

<!DOCTYPE html>
<html>
<head>
    <title>Listado de Estudiantes</title>

    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>

<body class="container mt-4">

<h2 class="mb-4">Listado de Estudiantes</h2>

<a href="controlador?accion=nuevo" class="btn btn-primary mb-3">Agregar Estudiante</a>


<%
    String msg = request.getParameter("msg");
    if (msg != null) {
%>
<div class="alert alert-info alert-dismissible fade show" role="alert">
    <%= msg %>
    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
</div>
<%
    }
%>


<div class="row">

<%
    List<estudiante> lista = (List<estudiante>) request.getAttribute("lista");

    if (lista != null) {
        for (estudiante e : lista) {
%>

<div class="col-md-4 mb-3">
    <div class="card">

        <img src="<%= e.getImagen() %>" class="card-img-top" alt="Foto">

        <div class="card-body">

            <h5 class="card-title"><%= e.getNombre() %></h5>

            <p class="card-text">
                Carrera: <%= e.getCarrera() %><br>
                Edad: <%= e.getEdad() %>
            </p>

            <a href="controlador?accion=editar&id=<%= e.getId() %>" class="btn btn-warning">Editar</a>

            <a href="controlador?accion=eliminar&id=<%= e.getId() %>" class="btn btn-danger">Eliminar</a>

        </div>
    </div>
</div>

<%
        }
    }
%>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>