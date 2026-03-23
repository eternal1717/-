<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bean.User" %>
<%
    User user = (User) request.getAttribute("user");
    if (user == null) {
        user = (User) session.getAttribute("user");
    }
    
    String successMessage = (String) request.getAttribute("successMessage");
    String errorMessage = (String) request.getAttribute("errorMessage");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>个人资料 - 动漫管理系统</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .profile-container {
            max-width: 800px;
            margin: 0 auto;
            background: white;
            border-radius: 15px;
            padding: 30px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
        }
        .profile-header {
            text-align: center;
            margin-bottom: 30px;
            padding-bottom: 20px;
            border-bottom: 2px solid #f0f0f0;
        }
        .profile-avatar {
            width: 150px;
            height: 150px;
            border-radius: 50%;
            object-fit: cover;
            border: 5px solid #667eea;
            margin-bottom: 20px;
        }
        .nav-tabs .nav-link {
            border: none;
            color: #666;
            font-weight: 500;
            padding: 12px 25px;
        }
        .nav-tabs .nav-link.active {
            color: #667eea;
            border-bottom: 3px solid #667eea;
            background: none;
        }
        .form-label {
            font-weight: 600;
            color: #555;
            margin-bottom: 8px;
        }
        .form-control {
            border: 2px solid #e1e1e1;
            border-radius: 10px;
            padding: 12px 15px;
            transition: all 0.3s;
        }
        .form-control:focus {
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        }
        .btn-update {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            padding: 12px 30px;
            border-radius: 10px;
            font-weight: 600;
            transition: all 0.3s;
        }
        .btn-update:hover {
            transform: translateY(-2px);
            box-shadow: 0 7px 14px rgba(102, 126, 234, 0.3);
        }
    </style>
</head>
<body>
    <%@ include file="../header.jsp" %>
    
    <div class="container-fluid mt-4">
        <div class="profile-container">
            <div class="profile-header">
                <img src="<%= request.getContextPath() %>/images/default-avatar.jpg" 
                     class="profile-avatar" alt="用户头像">
                <h2><%= user.getUsername() %></h2>
                <p class="text-muted">
                    <i class="fas fa-user-tag me-1"></i>
                    <% if ("admin".equals(user.getRole())) { %>管理员<% } else { %>游客<% } %>
                </p>
            </div>
            
            <% if (successMessage != null) { %>
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fas fa-check-circle me-2"></i> <%= successMessage %>
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
            <% } %>
            
            <% if (errorMessage != null) { %>
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-circle me-2"></i> <%= errorMessage %>
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
            <% } %>
            
            <ul class="nav nav-tabs mb-4" id="profileTabs">
                <li class="nav-item">
                    <a class="nav-link active" data-bs-toggle="tab" href="#basicInfo">基本信息</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" data-bs-toggle="tab" href="#editInfo">编辑资料</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" data-bs-toggle="tab" href="#changePassword">修改密码</a>
                </li>
            </ul>
            
            <div class="tab-content">
                <!-- 基本信息 -->
                <div class="tab-pane fade show active" id="basicInfo">
                    <div class="row">
                        <div class="col-md-6">
                            <div class="mb-3">
                                <label class="form-label">用户名</label>
                                <input type="text" class="form-control" value="<%= user.getUsername() %>" readonly>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">角色</label>
                                <input type="text" class="form-control" 
                                       value="<% if ("admin".equals(user.getRole())) { %>管理员<% } else { %>游客<% } %>" readonly>
                            </div>
                        </div>
                        <div class="col-md-6">
                            <div class="mb-3">
                                <label class="form-label">邮箱</label>
                                <input type="text" class="form-control" 
                                       value="<%= user.getEmail() != null && !user.getEmail().isEmpty() ? user.getEmail() : "未设置" %>" readonly>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">状态</label>
                                <input type="text" class="form-control" 
                                       value="<%= "active".equals(user.getStatus()) ? "活跃" : "禁用" %>" readonly>
                            </div>
                        </div>
                    </div>
                    <div class="row">
                        <div class="col-md-6">
                            <div class="mb-3">
                                <label class="form-label">注册时间</label>
                                <input type="text" class="form-control" 
                                       value="<%= user.getCreatedAt() != null ? user.getCreatedAt().toString().substring(0, 10) : "" %>" readonly>
                            </div>
                        </div>
                        <div class="col-md-6">
                            <div class="mb-3">
                                <label class="form-label">最后登录</label>
                                <input type="text" class="form-control" 
                                       value="<%= user.getLastLogin() != null ? user.getLastLogin().toString().substring(0, 16) : "从未登录" %>" readonly>
                            </div>
                        </div>
                    </div>
                </div>
                
                <!-- 编辑资料 -->
                <div class="tab-pane fade" id="editInfo">
                    <form action="<%= request.getContextPath() %>/user/profile" method="post">
                        <input type="hidden" name="action" value="updateProfile">
                        <div class="mb-3">
                            <label class="form-label">用户名 *</label>
                            <input type="text" class="form-control" name="username" 
                                   value="<%= user.getUsername() %>" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">邮箱</label>
                            <input type="email" class="form-control" name="email" 
                                   value="<%= user.getEmail() != null ? user.getEmail() : "" %>">
                        </div>
                        <div class="text-end">
                            <button type="submit" class="btn btn-update">更新资料</button>
                        </div>
                    </form>
                </div>
                
                <!-- 修改密码 -->
                <div class="tab-pane fade" id="changePassword">
                    <form action="<%= request.getContextPath() %>/user/profile" method="post">
                        <input type="hidden" name="action" value="changePassword">
                        <div class="mb-3">
                            <label class="form-label">当前密码 *</label>
                            <input type="password" class="form-control" name="currentPassword" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">新密码 *</label>
                            <input type="password" class="form-control" name="newPassword" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">确认新密码 *</label>
                            <input type="password" class="form-control" name="confirmPassword" required>
                        </div>
                        <div class="text-end">
                            <button type="submit" class="btn btn-update">修改密码</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // 页面加载后根据URL参数显示对应选项卡
        const urlParams = new URLSearchParams(window.location.search);
        const tab = urlParams.get('tab');
        
        if (tab) {
            const triggerEl = document.querySelector(`#profileTabs .nav-link[href="#${tab}"]`);
            if (triggerEl) {
                const tabInstance = new bootstrap.Tab(triggerEl);
                tabInstance.show();
            }
        }
        
        // 表单验证
        document.querySelectorAll('form').forEach(form => {
            form.addEventListener('submit', function(e) {
                const newPassword = this.querySelector('input[name="newPassword"]');
                const confirmPassword = this.querySelector('input[name="confirmPassword"]');
                
                if (newPassword && confirmPassword) {
                    if (newPassword.value !== confirmPassword.value) {
                        e.preventDefault();
                        alert('新密码和确认密码不一致！');
                        confirmPassword.focus();
                    }
                }
            });
        });
    </script>
</body>
</html>