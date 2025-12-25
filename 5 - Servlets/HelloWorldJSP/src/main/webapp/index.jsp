<%-- 
    Document   : index
    Created on : 4 may 2025, 12:28:41
    Author     : gabyolmos
--%>
<%-- A JSP is translated into a Servlet --%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Hello World JSPs</title>
    </head>
    <body>
        <h1>Hello World JSPs</h1>
        <ul>
            <li><% out.println("Hello world with Scriptlets"); %></li>
            <li>${"Hello World with Expression Language (EL)"}</li>
            <li><%="Hello World with Expressions" %></li>
            <li><c:out value="Hello World with JSTL"/></li>
        </ul>
    </body>
</html>
