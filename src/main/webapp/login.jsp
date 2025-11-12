<%--
 autor: Eric Campoverde
 Fecha y versión: 11/11/2025  Versión: 1.0
 Página de login
 Muestra el formulario de autenticación.
 No se cambia la lógica del formulario, solo estilos y comentarios.
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <%-- Sección: Metadatos y estilos (carga de CSS minimalista) --%>
    <title>Iniciar Sesión</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<%-- Contenedor centrado para el formulario de login --%>
<div class="login-container">
    <h1 class="login-title">Iniciar Sesión</h1>

    <%-- Formulario de autenticación --%>
    <form class="login-form" action="login" method="post">
        <%-- Grupo de campo Usuario --%>
        <div class="form-group">
            <label for="user">Usuario</label>
            <input type="text" id="user" name="user" placeholder="Ingrese su usuario" required>
        </div>

        <%-- Grupo de campo Contraseña --%>
        <div class="form-group">
            <label for="password">Contraseña</label>
            <input type="password" id="password" name="password" placeholder="Ingrese su contraseña" required>
        </div>

        <%-- Botón de envío --%>
        <div class="form-group">
            <input type="submit" class="btn btn-primario ancho-total" value="Entrar">
        </div>
    </form>
</div>
</body>
</html>
