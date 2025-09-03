<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, model.TaskInfo" %>   <%-- ★ TaskInfo に修正 --%>
<!DOCTYPE html>
<html>
<head>
    <title>タスク一覧</title>
</head>
<body>
    <h2>タスク一覧</h2>
    <a href="jsp/menu.jsp">メニューへ戻る</a> |
    <a href="jsp/taskdetail.jsp">新規タスク登録</a>
    <hr>

    <table border="1">
        <tr><th>ID</th><th>タイトル</th><th>期限</th><th>状態</th><th>操作</th></tr>
        <%
            List<TaskInfo> taskList = (List<TaskInfo>)request.getAttribute("taskList");  // ★ TaskInfo に変更
            if(taskList != null){
                for(TaskInfo taskInfo : taskList){
        %>
        <tr>
			<td><%= taskInfo.getTaskId() %></td>
			<td><%= taskInfo.getTaskName() %></td>
			<td><%= taskInfo.getTaskLimitDate() %></td>
			<td><%= taskInfo.getTaskStatus() %></td>
			<td>
    			<a href="TaskUpdateServlet?id=<%= taskInfo.getTaskId() %>">編集</a> |
    			<a href="TaskDeleteServlet?id=<%= taskInfo.getTaskId() %>">削除</a>
			</td>
        </tr>
        <%      }
            }
        %>
    </table>
</body>
</html>