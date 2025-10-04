<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: nguyenthithuyduyen
  Date: 4/10/25
  Time: 12:14
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Flight</title>
    <style>
        .error{
            color: red;
        }
    </style>
</head>
<body>
<h2> Them chuyen bay</h2>
<form:form action="/flights/add" method="post" modelAttribute="flight" enctype="multipart/form-data">
    <form:input path="flightName" placeholder="Ten chuyen bay"/>
    <form:errors path="flightName" cssClass="error"/>
    <br>
    <form:input path="starting" placeholder="Diem xuat phat"/>
    <form:errors path="starting" cssClass="error"/>
    <br>

    <form:input path="destination" placeholder="Diem den"/>
    <form:errors path="destination" cssClass="error"/>
    <br>

    <form:input path="departureDate" type="date" />
    <form:errors path="departureDate" cssClass="error"/>
    <br>

    <form:input path="travelTime" placeholder="Thoi gian chuyen bay"/>
    <form:errors path="travelTime" cssClass="error"/>
    <br>

    <form:input path="timeUnit" placeholder="Don vi tinh thoi gian chuyen bay"/>
    <form:errors path="timeUnit" cssClass="error"/>
    <br>

    <input type="file" name="image">
    <form:errors path="image" cssClass="error"/>
    <br>

    <form:select path="status">
        <form:option value="0" label="Huy bo"/>
        <form:option value="1" label="Dang thuc hien"/>
        <form:option value="2" label="Da hoan thanh"/>
    </form:select>

    <form:errors path="status" cssClass="error"/>
    <button type="submit"> Them chuyen bay</button>

</form:form>
<c:if test="${not empty message}">
    <script>
        alert("${message}")
    </script>

</c:if>

</body>
</html>
