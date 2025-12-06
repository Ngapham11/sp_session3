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
    <form method="post" action="add_exam" style="width: 400px;margin: auto;">
        <div class="form-group">
            <label>Description</label>
            <input type="text" class="form-control" name="description">
        </div>
        <div class="form-group">
            <label>Title</label>
            <input type="text" class="form-control" name="title">
        </div>
        <button type="submit" class="btn btn-primary">Add Exam</button>

    </form>
    <table class="table">
        <thead>
        <tr class="table-primary">
            <th>ID</th>
            <th>Description</th>
            <th>Title</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${examEntities}" var="e">
            <tr>
                <td scope="row">${e.id}</td>
                <td>${e.description}</td>
                <td>${e.title}</td>
                <td>
                    <a name="" id="" class="btn btn-primary" href="exam_question/${e.id}" role="button">Xem chi tiết</a>
                </td>
            </tr>
        </c:forEach>

        </tbody>
    </table>
    <nav aria-label="Page navigation">
        <ul class="pagination">
            <c:forEach items="${pages}" var="p">
                <li class="page-item ${(page==p)?"active":""}"><a class="page-link" href="?page=${p}">${p}</a></li>
            </c:forEach>


        </ul>
    </nav>
</div>


</body>
</html>

