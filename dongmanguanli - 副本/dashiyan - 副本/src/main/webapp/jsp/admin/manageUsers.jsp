<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bean.User" %>
<%@ page import="java.util.List" %>
<%
    @SuppressWarnings("unchecked")
    List<User> users = (List<User>) request.getAttribute("users");
    String success = request.getParameter("success");
    String error = request.getParameter("error");
    String search = request.getParameter("search");
    Integer currentPage = (Integer) request.getAttribute("currentPage");
    Integer totalPages = (Integer) request.getAttribute("totalPages");
    Integer totalUsers = (Integer) request.getAttribute("totalUsers");
    Integer pageSize = (Integer) request.getAttribute("pageSize");
    
    if (currentPage == null) currentPage = 1;
    if (totalPages == null) totalPages = 1;
    if (totalUsers == null) totalUsers = 0;
    if (pageSize == null) pageSize = 10;
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>用户管理 - 动漫管理系统</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .user-card {
            transition: all 0.3s;
            border: none;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 5px 15px rgba(0,0,0,0.08);
        }
        .user-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.15);
        }
        .user-avatar {
            width: 80px;
            height: 80px;
            border-radius: 50%;
            object-fit: cover;
            border: 3px solid #fff;
            box-shadow: 0 3px 10px rgba(0,0,0,0.1);
        }
        .user-role-badge {
            padding: 5px 12px;
            border-radius: 20px;
            font-size: 0.8rem;
            font-weight: 600;
        }
        .role-admin {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }
        .role-guest {
            background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
            color: white;
        }
        .user-status {
            font-size: 0.85rem;
            padding: 3px 10px;
            border-radius: 15px;
        }
        .status-active {
            background: #d4edda;
            color: #155724;
        }
        .status-inactive {
            background: #f8d7da;
            color: #721c24;
        }
        .action-buttons .btn {
            border-radius: 8px;
            padding: 6px 12px;
            font-size: 0.85rem;
            transition: all 0.3s;
        }
        .action-buttons .btn:hover {
            transform: scale(1.05);
        }
        .search-box {
            max-width: 300px;
        }
        .filter-badge {
            background: #eef2ff;
            color: #667eea;
            border: 1px solid #667eea;
            border-radius: 20px;
            padding: 5px 15px;
            margin-right: 10px;
            margin-bottom: 10px;
            display: inline-flex;
            align-items: center;
        }
        .filter-badge .close {
            margin-left: 8px;
            font-size: 1.2rem;
            cursor: pointer;
        }
        .add-user-btn {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            padding: 10px 25px;
            border-radius: 10px;
            font-weight: 500;
            transition: all 0.3s;
        }
        .add-user-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 7px 14px rgba(102, 126, 234, 0.3);
        }
        .empty-state {
            text-align: center;
            padding: 60px 20px;
        }
        .empty-state i {
            font-size: 4rem;
            color: #dee2e6;
            margin-bottom: 20px;
        }
        .alert-message {
            animation: fadeIn 0.5s;
        }
        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(-10px); }
            to { opacity: 1; transform: translateY(0); }
        }
        .pagination-info {
            color: #6c757d;
            font-size: 0.9rem;
        }
    </style>
</head>
<body>
    <%@ include file="../header.jsp" %>
    
    <div class="container-fluid">
        <!-- 消息提示 -->
        <% if (success != null) { %>
        <div class="alert alert-success alert-dismissible fade show alert-message" role="alert">
            <i class="fas fa-check-circle me-2"></i> <%= success %>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <% } %>
        
        <% if (error != null) { %>
        <div class="alert alert-danger alert-dismissible fade show alert-message" role="alert">
            <i class="fas fa-exclamation-circle me-2"></i> <%= error %>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <% } %>
        
        <div class="row mb-4">
            <div class="col-12">
                <div class="d-flex justify-content-between align-items-center">
                    <div>
                        <h2 class="fw-bold">
                            <i class="fas fa-users text-primary me-2"></i>用户管理
                        </h2>
                        <p class="text-muted mb-0">管理系统用户账户</p>
                    </div>
                    <button class="add-user-btn" onclick="showAddUserModal()">
                        <i class="fas fa-plus me-2"></i>添加用户
                    </button>
                </div>
                <nav aria-label="breadcrumb">
                    <ol class="breadcrumb">
                        <li class="breadcrumb-item"><a href="<%= contextPath %>/admin/dashboard">首页</a></li>
                        <li class="breadcrumb-item active">用户管理</li>
                    </ol>
                </nav>
            </div>
        </div>

        <div class="row mb-4">
            <div class="col-12">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <div class="row">
                            <div class="col-md-6">
                                <form action="<%= contextPath %>/admin/users" method="get" class="d-flex">
                                    <div class="input-group search-box">
                                        <input type="text" class="form-control" placeholder="搜索用户名或邮箱..." 
                                               name="search" value="<%= search != null ? search : "" %>">
                                        <button class="btn btn-outline-primary" type="submit">
                                            <i class="fas fa-search"></i>
                                        </button>
                                    </div>
                                </form>
                            </div>
                            <div class="col-md-6 text-md-end">
                                <div class="dropdown d-inline-block me-3">
                                    <button class="btn btn-outline-secondary dropdown-toggle" type="button" 
                                            data-bs-toggle="dropdown">
                                        <i class="fas fa-filter me-2"></i>筛选
                                    </button>
                                    <ul class="dropdown-menu">
                                        <li><a class="dropdown-item" href="<%= contextPath %>/admin/users">所有用户</a></li>
                                        <li><hr class="dropdown-divider"></li>
                                        <li><a class="dropdown-item" href="<%= contextPath %>/admin/users?role=admin">管理员</a></li>
                                        <li><a class="dropdown-item" href="<%= contextPath %>/admin/users?role=guest">游客</a></li>
                                    </ul>
                                </div>
                                <div class="dropdown d-inline-block">
                                    <button class="btn btn-outline-secondary dropdown-toggle" type="button" 
                                            data-bs-toggle="dropdown">
                                        <i class="fas fa-sort me-2"></i>排序
                                    </button>
                                    <ul class="dropdown-menu">
                                        <li><a class="dropdown-item" href="<%= contextPath %>/admin/users?sort=newest">最新注册</a></li>
                                        <li><a class="dropdown-item" href="<%= contextPath %>/admin/users?sort=oldest">最早注册</a></li>
                                        <li><a class="dropdown-item" href="<%= contextPath %>/admin/users?sort=name">按姓名</a></li>
                                    </ul>
                                </div>
                            </div>
                        </div>
                        
                        <% if (search != null && !search.isEmpty()) { %>
                            <div class="mt-3">
                                <span class="filter-badge">
                                    搜索: <%= search %>
                                    <a href="<%= contextPath %>/admin/users" class="close">&times;</a>
                                </span>
                            </div>
                        <% } %>
                    </div>
                </div>
            </div>
        </div>

        <div class="row" id="userList">
            <% if (users != null && !users.isEmpty()) { 
                for (User user : users) { %>
                <div class="col-xl-4 col-lg-6 col-md-6 mb-4 user-item" 
                     data-role="<%= user.getRole() %>"
                     data-name="<%= user.getUsername().toLowerCase() %>"
                     data-email="<%= user.getEmail() != null ? user.getEmail().toLowerCase() : "" %>">
                    <div class="card user-card">
                        <div class="card-body">
                            <div class="d-flex align-items-start mb-3">
                                <div class="me-3">
                                    <img src="<%= contextPath %>/images/default-avatar.jpg" 
                                         class="user-avatar" alt="用户头像" onerror="this.src='https://via.placeholder.com/80'">
                                </div>
                                <div class="flex-grow-1">
                                    <div class="d-flex justify-content-between align-items-start">
                                        <div>
                                            <h5 class="fw-bold mb-1"><%= user.getUsername() %></h5>
                                            <p class="text-muted small mb-1">
                                                <i class="fas fa-envelope me-1"></i><%= user.getEmail() != null ? user.getEmail() : "未设置邮箱" %>
                                            </p>
                                        </div>
                                        <div>
                                            <span class="user-role-badge <%= "admin".equals(user.getRole()) ? "role-admin" : "role-guest" %>">
                                                <%= "admin".equals(user.getRole()) ? "管理员" : "游客" %>
                                            </span>
                                        </div>
                                    </div>
                                    <div class="mt-2">
                                        <span class="user-status <%= "active".equals(user.getStatus()) ? "status-active" : "status-inactive" %>">
                                            <%= "active".equals(user.getStatus()) ? "活跃" : "禁用" %>
                                        </span>
                                        <span class="text-muted small ms-3">
                                            注册: <%= user.getCreatedAt() != null ? 
                                                  user.getCreatedAt().toString().substring(0, 10) : "" %>
                                        </span>
                                    </div>
                                    <% if (user.getLastLogin() != null) { %>
                                    <div class="mt-1">
                                        <small class="text-muted">
                                            最后登录: <%= user.getLastLogin().toString().substring(0, 16) %>
                                        </small>
                                    </div>
                                    <% } %>
                                </div>
                            </div>
                            
                            <div class="action-buttons d-flex justify-content-end">
                                <button class="btn btn-sm btn-outline-warning me-2" 
                                        onclick="showEditUserModal(<%= user.getId() %>, '<%= user.getUsername() %>', '<%= user.getEmail() != null ? user.getEmail() : "" %>', '<%= user.getRole() %>', '<%= user.getStatus() %>')">
                                    <i class="fas fa-edit"></i>
                                </button>
                                <button class="btn btn-sm btn-outline-danger" 
                                        onclick="confirmDeleteUser(<%= user.getId() %>, '<%= user.getUsername().replace("'", "\\'") %>')">
                                    <i class="fas fa-trash"></i>
                                </button>
                            </div>
                        </div>
                    </div>
                </div>
            <% } %>
            
            <!-- 分页导航 -->
            <div class="col-12">
                <div class="card shadow-sm mt-4">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center">
                            <div class="pagination-info">
                                显示第 <%= ((currentPage - 1) * pageSize) + 1 %> - 
                                <%= Math.min(currentPage * pageSize, totalUsers) %> 条记录，
                                共 <%= totalUsers %> 条记录
                            </div>
                            <nav aria-label="Page navigation">
                                <ul class="pagination justify-content-center mb-0">
                                    <% if (currentPage > 1) { %>
                                    <li class="page-item">
                                        <a class="page-link" href="?page=<%= currentPage-1 %><%= search != null && !search.isEmpty() ? "&search=" + search : "" %>">
                                            上一页
                                        </a>
                                    </li>
                                    <% } %>
                                    
                                    <% 
                                    int startPage = Math.max(1, currentPage - 2);
                                    int endPage = Math.min(totalPages, currentPage + 2);
                                    
                                    if (startPage > 1) { %>
                                    <li class="page-item">
                                        <a class="page-link" href="?page=1<%= search != null && !search.isEmpty() ? "&search=" + search : "" %>">1</a>
                                    </li>
                                    <% if (startPage > 2) { %>
                                    <li class="page-item disabled">
                                        <span class="page-link">...</span>
                                    </li>
                                    <% } } %>
                                    
                                    <% for (int i = startPage; i <= endPage; i++) { %>
                                    <li class="page-item <%= i == currentPage ? "active" : "" %>">
                                        <a class="page-link" href="?page=<%= i %><%= search != null && !search.isEmpty() ? "&search=" + search : "" %>"><%= i %></a>
                                    </li>
                                    <% } %>
                                    
                                    <% if (endPage < totalPages) { 
                                        if (endPage < totalPages - 1) { %>
                                    <li class="page-item disabled">
                                        <span class="page-link">...</span>
                                    </li>
                                    <% } %>
                                    <li class="page-item">
                                        <a class="page-link" href="?page=<%= totalPages %><%= search != null && !search.isEmpty() ? "&search=" + search : "" %>"><%= totalPages %></a>
                                    </li>
                                    <% } %>
                                    
                                    <% if (currentPage < totalPages) { %>
                                    <li class="page-item">
                                        <a class="page-link" href="?page=<%= currentPage+1 %><%= search != null && !search.isEmpty() ? "&search=" + search : "" %>">
                                            下一页
                                        </a>
                                    </li>
                                    <% } %>
                                </ul>
                            </nav>
                        </div>
                    </div>
                </div>
            </div>
            
            <% } else { %>
                <div class="col-12">
                    <div class="card shadow-sm">
                        <div class="card-body empty-state">
                            <i class="fas fa-users"></i>
                            <h4 class="text-muted mb-3">暂无用户数据</h4>
                            <p class="text-muted mb-4">还没有用户注册，点击上方按钮添加第一个用户吧！</p>
                        </div>
                    </div>
                </div>
            <% } %>
        </div>
    </div>

    <!-- 添加用户模态框 -->
    <div class="modal fade" id="addUserModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">
                        <i class="fas fa-user-plus text-primary me-2"></i>添加新用户
                    </h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <form id="addUserForm" action="<%= contextPath %>/admin/addUser" method="post">
                    <div class="modal-body">
                        <div class="mb-3">
                            <label class="form-label">用户名 *</label>
                            <input type="text" class="form-control" name="username" required 
                                   placeholder="请输入用户名">
                        </div>
                        <div class="mb-3">
                            <label class="form-label">邮箱</label>
                            <input type="email" class="form-control" name="email" 
                                   placeholder="请输入邮箱">
                        </div>
                        <div class="mb-3">
                            <label class="form-label">密码 *</label>
                            <input type="password" class="form-control" name="password" required 
                                   placeholder="请输入密码">
                        </div>
                        <div class="mb-3">
                            <label class="form-label">确认密码 *</label>
                            <input type="password" class="form-control" name="confirmPassword" required 
                                   placeholder="请再次输入密码">
                        </div>
                        <div class="mb-3">
                            <label class="form-label">角色 *</label>
                            <select class="form-select" name="role" required>
                                <option value="guest">游客</option>
                                <option value="admin">管理员</option>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">状态 *</label>
                            <select class="form-select" name="status" required>
                                <option value="active">活跃</option>
                                <option value="inactive">禁用</option>
                            </select>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
                        <button type="submit" class="btn btn-primary">添加用户</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- 编辑用户模态框 -->
    <div class="modal fade" id="editUserModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">
                        <i class="fas fa-edit text-warning me-2"></i>编辑用户
                    </h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <form id="editUserForm" action="<%= contextPath %>/admin/updateUser" method="post">
                    <input type="hidden" id="editUserId" name="id">
                    <div class="modal-body">
                        <div class="mb-3">
                            <label class="form-label">用户名 *</label>
                            <input type="text" class="form-control" id="editUsername" name="username" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">邮箱</label>
                            <input type="email" class="form-control" id="editEmail" name="email">
                        </div>
                        <div class="mb-3">
                            <label class="form-label">角色 *</label>
                            <select class="form-select" id="editRole" name="role" required>
                                <option value="guest">游客</option>
                                <option value="admin">管理员</option>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">状态 *</label>
                            <select class="form-select" id="editStatus" name="status" required>
                                <option value="active">活跃</option>
                                <option value="inactive">禁用</option>
                            </select>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
                        <button type="submit" class="btn btn-warning">更新用户</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- 删除确认模态框 -->
    <div class="modal fade" id="deleteUserModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title text-danger">
                        <i class="fas fa-exclamation-triangle me-2"></i>确认删除
                    </h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <p>确定要删除用户 <span id="deleteUserName" class="fw-bold"></span> 吗？</p>
                    <p class="text-danger small">此操作不可撤销，所有相关数据将被删除！</p>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
                    <button type="button" class="btn btn-danger" id="confirmDeleteUserBtn">确认删除</button>
                </div>
            </div>
        </div>
    </div>

    <!-- 添加 Bootstrap JavaScript 文件 -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        function showAddUserModal() {
            const modal = new bootstrap.Modal(document.getElementById('addUserModal'));
            modal.show();
        }
        
        function showEditUserModal(id, username, email, role, status) {
            document.getElementById('editUserId').value = id;
            document.getElementById('editUsername').value = username;
            document.getElementById('editEmail').value = email || '';
            document.getElementById('editRole').value = role;
            document.getElementById('editStatus').value = status;
            
            const modal = new bootstrap.Modal(document.getElementById('editUserModal'));
            modal.show();
        }
        
        let userToDelete = null;
        
        function confirmDeleteUser(id, username) {
            userToDelete = id;
            document.getElementById('deleteUserName').textContent = username;
            const modal = new bootstrap.Modal(document.getElementById('deleteUserModal'));
            modal.show();
        }
        
        document.getElementById('confirmDeleteUserBtn').addEventListener('click', function() {
            if (userToDelete) {
                window.location.href = '<%= contextPath %>/admin/deleteUser?id=' + userToDelete;
            }
        });
        
        function filterUsers() {
            const searchTerm = document.getElementById('searchInput').value.toLowerCase();
            const userItems = document.querySelectorAll('.user-item');
            
            userItems.forEach(item => {
                const userName = item.getAttribute('data-name');
                const userEmail = item.getAttribute('data-email');
                
                if (userName.includes(searchTerm) || userEmail.includes(searchTerm)) {
                    item.style.display = 'block';
                } else {
                    item.style.display = 'none';
                }
            });
        }
        
        function filterByRole(role) {
            const userItems = document.querySelectorAll('.user-item');
            
            userItems.forEach(item => {
                const userRole = item.getAttribute('data-role');
                if (role === 'all' || userRole === role) {
                    item.style.display = 'block';
                } else {
                    item.style.display = 'none';
                }
            });
        }
        
        function sortUsers(sortBy) {
            const container = document.getElementById('userList');
            const items = Array.from(container.querySelectorAll('.user-item'));
            
            items.sort((a, b) => {
                if (sortBy === 'name') {
                    const nameA = a.getAttribute('data-name');
                    const nameB = b.getAttribute('data-name');
                    return nameA.localeCompare(nameB);
                }
                return 0;
            });
            
            items.forEach(item => container.appendChild(item));
        }
        
        document.getElementById('addUserForm').addEventListener('submit', function(e) {
            const password = this.querySelector('input[name="password"]');
            const confirmPassword = this.querySelector('input[name="confirmPassword"]');
            
            if (password.value !== confirmPassword.value) {
                e.preventDefault();
                alert('两次输入的密码不一致！');
                confirmPassword.focus();
            }
        });
    </script>
</body>
</html>