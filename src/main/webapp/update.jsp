<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Operation</title>
</head>
<body>
<h3>Update operation</h3>
<form action="UpdateServlet"method="post">
<table>
<tr>
<td>Book Id*</td>
<td><input type="text" name="T1"></td>
</tr>

<tr>
<td>Book title*</td>
<td><input type="text" name="T2"></td>
</tr>

<tr>
<td>Price*</td>
<td><input type="text" name="T3"></td>
</tr>

<tr>
<td></td>
<td><input type="submit" value="update"></td>
</tr>
</table>
</form>
</body>
</html>