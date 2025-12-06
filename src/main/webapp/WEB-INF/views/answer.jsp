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
    <h2>Chi tiết câu hỏi</h2>
    <h3>${question.content}</h3>
    <p>Danh sách đáp án</p>
    <ol type="A">
    <c:forEach items="${answerList}" var="a">
            <li>${a.content}${a.correct?"  (Đúng)":""}</li>
    </c:forEach>
    </ol>
    <form method="post" action="${pageContext.request.contextPath}/add_answer/${question.id}">
        <input type="hidden" name="question_id" value="${question.id}">
        <div class="form-group">
            <label for="">Nội dung</label>
            <input type="text" name="content"  class="form-control" >
        </div>
        <div class="form-group">
            <label for="">Đúng hay Sai???</label>
            <select name="correct"  class="form-control">
                <option value="true">Đúng</option>
                <option value="false">Sai</option>
            </select>
        </div>

        <div>
            <button type="submit" class="btn btn-primary">Thêm</button>
        </div>
    </form>
</div>


</body>
</html>

