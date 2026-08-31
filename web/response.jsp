<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <jsp:useBean id="mybean" scope="session" class="Laboratorio1_Java_Server_Pages.Laboratorio1" />
        <jsp:setProperty name="mybean" property="name" />
        <jsp:setProperty name="mybean" property="birthDate" />
        <jsp:useBean id="clock" class="java.util.Date" />
        <c:choose>
            <c:when test="${clock.hours < 12}">
                <c:set var="saludo" value="Buenos días" />
            </c:when>
            <c:when test="${clock.hours < 18}">
                <c:set var="saludo" value="Buenas tardes" />
            </c:when>
            <c:otherwise>
                <c:set var="saludo" value="Buenas noches" />
            </c:otherwise>
        </c:choose>
        <h1>${saludo}, <jsp:getProperty name="mybean" property="name" />!</h1>
        <p>Tienes <jsp:getProperty name="mybean" property="edad" /> años.</p>
    </body>
</html>