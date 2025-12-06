<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
    <title></title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
</head>
<body>
<div class="container">
    <h2>Bài Thi :${exam.title}</h2>
    <a name="" id="" class="btn btn-primary" href="${pageContext.request.contextPath}/add_question/${ExamId}" >Thêm câu hỏi</a>
    <table class="table">
        <thead>
        <tr class="table-primary">
            <th>ID</th>
            <th>Content</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${questionList}" var="q">
           <tr>
            <td scope="row">${q.id}</td>
            <td>${q.content}</td>
            <td><a name="" id="" class="btn btn-primary" href="${pageContext.request.contextPath}/answer/${q.id}" >Xem chi tiết</a></td>
            </tr>
        </c:forEach>

        </tbody>
    </table>
</div>


</body>
</html>

