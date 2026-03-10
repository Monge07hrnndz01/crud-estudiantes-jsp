<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.estudiante" %>

<!DOCTYPE html>
<html>
<head>
    <title>Editar Estudiante</title>

    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>

<body class="container mt-4">

<h2 class="mb-4">Editar Estudiante</h2>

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

<%
    estudiante e = (estudiante) request.getAttribute("estudiante");
%>

<form action="controlador" method="post">

    <input type="hidden" name="accion" value="actualizar">
    <input type="hidden" name="id" value="<%= e.getId() %>">

    <div class="mb-3">
        <label class="form-label">Nombre</label>
        <input type="text" name="nombre" class="form-control" value="<%= e.getNombre() %>" required>
    </div>

    <div class="mb-3">
        <label class="form-label">Carrera</label>
        <input type="text" name="carrera" class="form-control" value="<%= e.getCarrera() %>" required>
    </div>

    <div class="mb-3">
        <label class="form-label">Edad</label>
        <input type="number" name="edad" class="form-control" value="<%= e.getEdad() %>" min="1" max="120" required>
    </div>

    <div class="mb-3">
        <label class="form-label">URL Imagen</label>
        <input type="url" name="imagen" class="form-control" value="<%= e.getImagen() %>" required>
    </div>

    <button type="submit" class="btn btn-success">Actualizar</button>
    <a href="controlador?accion=listar" class="btn btn-secondary">Cancelar</a>

</form>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>