<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String username = (String) session.getAttribute("username");
    String role = (String) session.getAttribute("role");
    String contextPath = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>动漫管理系统</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-gradient-primary">
        <div class="container-fluid">
            <a class="navbar-brand" href="<%= contextPath %>">
                <i class="fas fa-play-circle me-2"></i>
                <span class="fw-bold">动漫世界</span>
            </a>
            
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <% if ("admin".equals(role)) { %>
                        <li class="nav-item">
                            <a class="nav-link" href="<%= contextPath %>/admin/dashboard">
                                <i class="fas fa-tachometer-alt me-1"></i>控制面板
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="<%= contextPath %>/anime/list">
                                <i class="fas fa-film me-1"></i>动漫管理
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="<%= contextPath %>/admin/users">
                                <i class="fas fa-users me-1"></i>用户管理
                            </a>
                        </li>
                    <% } else if ("guest".equals(role)) { %>
                        <li class="nav-item">
                            <a class="nav-link" href="<%= contextPath %>/guest/home">
                                <i class="fas fa-home me-1"></i>首页
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="#">
                                <i class="fas fa-star me-1"></i>热门推荐
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="#">
                                <i class="fas fa-fire me-1"></i>最新更新
                            </a>
                        </li>
                    <% } %>
                </ul>
                
                <form class="d-flex me-3" action="<%= contextPath %>/anime/search" method="get">
                    <div class="input-group">
                        <input type="text" class="form-control" placeholder="搜索动漫..." name="keyword" required>
                        <button class="btn btn-light" type="submit">
                            <i class="fas fa-search"></i>
                        </button>
                    </div>
                </form>
                
                <!-- 修改用户下拉菜单，在退出登录前添加个人资料链接 -->
                <div class="navbar-nav">
                    <div class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="userDropdown" role="button" 
                           data-bs-toggle="dropdown" aria-expanded="false">
                            <i class="fas fa-user-circle me-1"></i>
                            <%= username != null ? username : "未登录" %>
                        </a>
                        <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="userDropdown">
                            <li><span class="dropdown-item-text">
                                <i class="fas fa-user-tag me-2"></i>
                                <% if ("admin".equals(role)) { %>管理员<% } %>
                                <% if ("guest".equals(role)) { %>游客<% } %>
                            </span></li>
                            <li>
                                <a class="dropdown-item" href="<%= contextPath %>/user/profile">
                                    <i class="fas fa-user-edit me-2"></i>个人资料
                                </a>
                            </li>
                            <li><hr class="dropdown-divider"></li>
                            <li>
                                <a class="dropdown-item" href="<%= contextPath %>/logout">
                                    <i class="fas fa-sign-out-alt me-2"></i>退出登录
                                </a>
                            </li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </nav>
    
    <div class="container-fluid mt-4">