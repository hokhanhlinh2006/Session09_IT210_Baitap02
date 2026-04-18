<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Home</title>
</head>
<body>

<h2>${msg}</h2>

<hr>

<h3>Nhập tên của bạn:</h3>

<form action="save-name" method="post">
    <input type="text" name="name" placeholder="Nhập tên"/>
    <button type="submit">Lưu</button>
</form>

<hr>

<p>Reload lại trang để thấy cookie hoạt động</p>

</body>
</html>