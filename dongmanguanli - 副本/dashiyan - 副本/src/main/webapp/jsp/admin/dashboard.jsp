<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%  // 直接使用 Java 代码格式化数字
    String success = request.getParameter("success");
    String error = request.getParameter("error");
    
    Integer totalAnime = (Integer) request.getAttribute("totalAnime");
    Integer totalUsers = (Integer) request.getAttribute("totalUsers");
    Integer activeUsers = (Integer) request.getAttribute("activeUsers");
    Double avgRating = (Double) request.getAttribute("avgRating");
    Integer recentAnime = (Integer) request.getAttribute("recentAnime");
    
    // 设置默认值
    if (totalAnime == null) totalAnime = 0;
    if (totalUsers == null) totalUsers = 0;
    if (activeUsers == null) activeUsers = 0;
    if (avgRating == null) avgRating = 0.0;
    if (recentAnime == null) recentAnime = 0;
    
    // 格式化评分，保留一位小数
    String formattedRating = String.format("%.1f", avgRating);
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>管理员控制面板</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .stat-card {
            transition: transform 0.3s, box-shadow 0.3s;
            border: none;
            border-radius: 15px;
            overflow: hidden;
        }
        .stat-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 20px rgba(0,0,0,0.1);
        }
        .stat-icon {
            width: 60px;
            height: 60px;
            border-radius: 12px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 24px;
        }
        .bg-gradient-primary {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        .bg-gradient-success {
            background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
        }
        .bg-gradient-warning {
            background: linear-gradient(135deg, #f7971e 0%, #ffd200 100%);
        }
        .bg-gradient-info {
            background: linear-gradient(135deg, #36d1dc 0%, #5b86e5 100%);
        }
        .recent-activity {
            max-height: 400px;
            overflow-y: auto;
        }
        .activity-item {
            padding: 15px;
            border-left: 4px solid #667eea;
            margin-bottom: 10px;
            background: #f8f9fa;
            border-radius: 8px;
        }
        .quick-actions .btn {
            border-radius: 10px;
            padding: 12px 20px;
            font-weight: 500;
            transition: all 0.3s;
        }
        .quick-actions .btn:hover {
            transform: scale(1.05);
        }
    </style>
</head>
<body>
    <%@ include file="../header.jsp" %>
    
    <div class="container-fluid">
        <!-- 消息提示 -->
        <% if (success != null) { %>
        <div class="alert alert-success alert-dismissible fade show" role="alert" style="margin: 15px;">
            <i class="fas fa-check-circle me-2"></i> <%= success %>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <% } %>
        
        <% if (error != null) { %>
        <div class="alert alert-danger alert-dismissible fade show" role="alert" style="margin: 15px;">
            <i class="fas fa-exclamation-circle me-2"></i> <%= error %>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <% } %>
        
        <div class="row mb-4">
            <div class="col-12">
                <div class="d-flex justify-content-between align-items-center">
                    <h2 class="fw-bold">
                        <i class="fas fa-tachometer-alt text-primary me-2"></i>控制面板
                    </h2>
                    <div class="text-muted">
                        <i class="fas fa-calendar-alt me-1"></i>
                        <span id="currentDate"></span>
                    </div>
                </div>
                <nav aria-label="breadcrumb">
                    <ol class="breadcrumb">
                        <li class="breadcrumb-item"><a href="<%= request.getContextPath() %>/admin/dashboard">首页</a></li>
                        <li class="breadcrumb-item active">控制面板</li>
                    </ol>
                </nav>
            </div>
        </div>

        <div class="row mb-4">
            <div class="col-xl-3 col-md-6 mb-4">
                <div class="card stat-card shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <h6 class="text-muted mb-2">动漫总数</h6>
                                <h3 class="fw-bold mb-0"><%= totalAnime %></h3>
                            </div>
                            <div class="stat-icon bg-gradient-primary text-white">
                                <i class="fas fa-film"></i>
                            </div>
                        </div>
                        <div class="mt-3">
                            <span class="text-success">
                                <i class="fas fa-arrow-up me-1"></i><%= recentAnime %> 新增
                            </span>
                            <span class="text-muted ms-2">本月新增</span>
                        </div>
                    </div>
                </div>
            </div>

            <div class="col-xl-3 col-md-6 mb-4">
                <div class="card stat-card shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <h6 class="text-muted mb-2">用户总数</h6>
                                <h3 class="fw-bold mb-0"><%= totalUsers %></h3>
                            </div>
                            <div class="stat-icon bg-gradient-success text-white">
                                <i class="fas fa-users"></i>
                            </div>
                        </div>
                        <div class="mt-3">
                            <span class="text-success">
                                <i class="fas fa-user-check me-1"></i><%= activeUsers %> 活跃
                            </span>
                            <span class="text-muted ms-2">活跃用户</span>
                        </div>
                    </div>
                </div>
            </div>

            <div class="col-xl-3 col-md-6 mb-4">
                <div class="card stat-card shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <h6 class="text-muted mb-2">平均评分</h6>
                                <h3 class="fw-bold mb-0"><%= formattedRating %></h3>
                            </div>
                            <div class="stat-icon bg-gradient-warning text-white">
                                <i class="fas fa-star"></i>
                            </div>
                        </div>
                        <div class="mt-3">
                            <span class="text-success">
                                <i class="fas fa-chart-line me-1"></i>实时更新
                            </span>
                            <span class="text-muted ms-2">来自数据库</span>
                        </div>
                    </div>
                </div>
            </div>

            <div class="col-xl-3 col-md-6 mb-4">
                <div class="card stat-card shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <h6 class="text-muted mb-2">访问量</h6>
                                <h3 class="fw-bold mb-0">1,248</h3>
                            </div>
                            <div class="stat-icon bg-gradient-info text-white">
                                <i class="fas fa-eye"></i>
                            </div>
                        </div>
                        <div class="mt-3">
                            <span class="text-success">
                                <i class="fas fa-arrow-up me-1"></i>24% 增长
                            </span>
                            <span class="text-muted ms-2">今日访问</span>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <script>
        const now = new Date();
        const options = { year: 'numeric', month: 'long', day: 'numeric', weekday: 'long' };
        document.getElementById('currentDate').textContent = now.toLocaleDateString('zh-CN', options);
    </script>
</body>
</html>