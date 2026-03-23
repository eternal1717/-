<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>添加用户</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
    <div class="container">
        <h1>添加新用户</h1>
        
        <% 
            String errorMessage = (String) request.getAttribute("errorMessage");
            if (errorMessage != null) { 
        %>
            <div class="alert error"><%= errorMessage %></div>
        <% } %>
        
        <form action="<%= request.getContextPath() %>/admin/addUser" method="post">
            <div class="form-group">
                <label>用户名：</label>
                <input type="text" name="username" required onblur="checkMinLength(this, 3)">
            </div>
            <div class="form-group">
                <label>密码：</label>
                <input type="password" name="password" required onblur="checkMinLength(this, 6)">
            </div>
            <div class="form-group">
                <label>确认密码：</label>
                <input type="password" name="confirmPassword" required>
            </div>
            <div class="form-group">
                <label>角色：</label>
                <select name="role" required>
                    <option value="user">普通用户</option>
                    <option value="admin">管理员</option>
                </select>
            </div>
            <button type="submit" class="btn btn-primary">提交</button>
            <a href="<%= request.getContextPath() %>/admin/users" class="btn btn-default">返回</a>
        </form>
    </div>

    <script>
        function checkMinLength(input, min) {
            if (input.value.length < min) {
                alert("输入内容不能少于" + min + "位");
                input.focus();
                return false;
            }
            return true;
        }
    </script>
</body>
</html>