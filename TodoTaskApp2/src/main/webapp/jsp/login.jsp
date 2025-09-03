<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>ログイン</title></head>
<body>
<h2 style="color:red;">※※ ToDoタスク管理 ※※</h2>

<!-- ここで初心者向けの気軽なサイトであることをアピールする -->
<!-- <form action="login" method="post"> -->
<form action="login" method="post">
  ユーザーID <input type="text" name="userId"><br>
  パスワード <input type="password" name="userPass"><br>
  <input type="submit" value="ログイン">
</form>

<c:if test="${not empty errorMsg}">
  <p style="color:red;">${errorMsg}</p>
</c:if>
</body>
</html>