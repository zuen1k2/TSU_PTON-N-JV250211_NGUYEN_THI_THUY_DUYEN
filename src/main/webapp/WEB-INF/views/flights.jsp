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
    <title>Flight List</title>
</head>
<body>
<h2> Danh sach chuyen bay</h2>
<button > <a href="flights/add"> Them moi chuyen bay</a> </button>
<table border="1">
<thead>
<tr>
    <th>Mã chuyến bay</th>
    <th>Tên chuyến bay</th>
    <th>Điểm xuất phát</th>
    <th>Điểm đến</th>
    <th>Ngày khởi hành</th>
    <th>Thời gian chuyến bay</th>
    <th>Đơn vị tính thời gian chuyến bay</th>
    <th>Ảnh tuyến đường chuyến bay</th>
    <th>Trạng Thái</th>
    <th>Hành Động</th>

</tr>
</thead>
    <tbody>
    <c:forEach var="f" items="${flights}">
    <tr>
        <td>${f.id}</td>
        <td>${f.flightName}</td>
        <td><${f.starting}/td>
        <td>${f.destination}</td>
        <td>${f.departureDate}</td>
        <td>${f.travelTime}</td>
        <td>${f.timeUnit}</td>
        <td><img src="${f.image}" alt="flight image" width="50"></td>
        <td>${f.status}</td>
        <td>
           <a href="flights/edit/${f.id}"> Sửa</a>
        </td>

    </tr>
    </c:forEach>
    </tbody>

</table>

</body>
</html>
