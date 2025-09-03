<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>メニュー</title>
</head>
<body>
    <h2>メニュー</h2>
    <p>ようこそ、<%= session.getAttribute("userId") %> さん</p>
    <ul>
    <li><a href="tasklist">タスク一覧</a></li>
    <li><a href="logout">ログアウト</a></li>
 <!--<li><a href="${pageContext.request.contextPath}/tasklist">タスク一覧</a></li> -->
 <!--<li><a href="${pageContext.request.contextPath}/jsp/menu.jsp">メニューへ戻る</a></li> -->
 
 
 
    </ul>
</body>
</html>