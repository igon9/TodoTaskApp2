<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.Task" %>
<!DOCTYPE html>
<html>
<head>
    <title>タスク詳細</title>
</head>
<body>
    <h2>タスク登録 / 更新</h2>
    <a href="TaskListServlet">一覧へ戻る</a>
    <hr>

    <%
        Task task = (Task)request.getAttribute("task");
        boolean isUpdate = (task != null);
    %>

    <form action="<%= isUpdate ? "TaskUpdateServlet" : "TaskInsertServlet" %>" method="post">
        <input type="hidden" name="id" value="<%= isUpdate ? task.getId() : "" %>">
        タイトル: <input type="text" name="title" value="<%= isUpdate ? task.getTitle() : "" %>"><br>
        内容: <textarea name="description"><%= isUpdate ? task.getDescription() : "" %></textarea><br>
        期限: <input type="date" name="dueDate" value="<%= isUpdate ? task.getDueDate() : "" %>"><br>
        状態: 
        <select name="status">
            <option value="未着手" <%= isUpdate && "未着手".equals(task.getStatus()) ? "selected" : "" %>>未着手</option>
            <option value="進行中" <%= isUpdate && "進行中".equals(task.getStatus()) ? "selected" : "" %>>進行中</option>
            <option value="完了" <%= isUpdate && "完了".equals(task.getStatus()) ? "selected" : "" %>>完了</option>
        </select><br>
        <input type="submit" value="<%= isUpdate ? "更新" : "登録" %>">
    </form>
</body>
</html>