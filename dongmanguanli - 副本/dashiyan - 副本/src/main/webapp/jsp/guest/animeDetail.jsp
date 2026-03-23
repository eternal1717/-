<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bean.Anime" %>
<%
    Anime anime = (Anime) request.getAttribute("anime");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= anime != null ? anime.getTitle() : "动漫详情" %> - 动漫详情</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .detail-hero {
            background: linear-gradient(rgba(0,0,0,0.8), rgba(0,0,0,0.8));
            color: white;
            padding: 60px 0;
            border-radius: 20px;
            margin-bottom: 40px;
        }
        .detail-poster {
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 20px 40px rgba(0,0,0,0.3);
            transition: transform 0.3s;
        }
        .detail-poster:hover {
            transform: scale(1.02);
        }
        .detail-poster img {
            width: 100%;
            height: 400px;
            object-fit: cover;
        }
        .detail-info {
            padding: 20px;
        }
        .detail-title {
            font-size: 2.5rem;
            font-weight: bold;
            margin-bottom: 20px;
        }
        .detail-rating {
            background: rgba(255,255,255,0.1);
            padding: 10px 20px;
            border-radius: 10px;
            display: inline-block;
            margin-bottom: 20px;
        }
        .detail-rating i {
            color: #ffc107;
            margin-right: 5px;
        }
        .detail-meta {
            margin-bottom: 25px;
        }
        .meta-item {
            margin-bottom: 10px;
            display: flex;
            align-items: center;
        }
        .meta-item i {
            width: 30px;
            color: #667eea;
        }
        .genre-badges .badge {
            font-size: 0.9rem;
            padding: 8px 15px;
            margin-right: 10px;
            margin-bottom: 10px;
            border-radius: 20px;
            background: rgba(102, 126, 234, 0.1);
            color: #667eea;
            border: 1px solid #667eea;
        }
        .description-box {
            background: #f8f9fa;
            border-radius: 15px;
            padding: 30px;
            margin-bottom: 40px;
        }
        .section-title {
            border-left: 4px solid #667eea;
            padding-left: 15px;
            margin-bottom: 20px;
            font-weight: bold;
        }
        .staff-card {
            background: white;
            border-radius: 10px;
            padding: 20px;
            text-align: center;
            transition: all 0.3s;
            border: 1px solid #eee;
        }
        .staff-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 20px rgba(0,0,0,0.1);
        }
        .staff-avatar {
            width: 80px;
            height: 80px;
            border-radius: 50%;
            object-fit: cover;
            margin-bottom: 15px;
        }
        .recommendation-card {
            border-radius: 10px;
            overflow: hidden;
            transition: all 0.3s;
            border: none;
            box-shadow: 0 5px 15px rgba(0,0,0,0.08);
        }
        .recommendation-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 15px 30px rgba(0,0,0,0.15);
        }
        .recommendation-image {
            height: 150px;
            object-fit: cover;
            width: 100%;
        }
        .action-buttons .btn {
            border-radius: 10px;
            padding: 12px 25px;
            font-weight: 500;
            transition: all 0.3s;
        }
        .action-buttons .btn:hover {
            transform: translateY(-2px);
        }
        .back-btn {
            background: #6c757d;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 10px;
            text-decoration: none;
            display: inline-flex;
            align-items: center;
            transition: all 0.3s;
        }
        .back-btn:hover {
            background: #5a6268;
            color: white;
            transform: translateX(-5px);
        }
    </style>
</head>
<body>
    <%@ include file="../header.jsp" %>
    
    <div class="container-fluid">
        <!-- 返回按钮 -->
        <div class="row mb-4">
            <div class="col-12">
                <a href="javascript:history.back()" class="back-btn">
                    <i class="fas fa-arrow-left me-2"></i>返回
                </a>
            </div>
        </div>

        <!-- 动漫详情 -->
        <% if (anime != null) { %>
        <div class="detail-hero">
            <div class="container">
                <div class="row">
                    <div class="col-lg-4 mb-4">
                        <div class="detail-poster">
                            <% if (anime.getImagePath() != null && !anime.getImagePath().isEmpty()) { %>
                                <img src="<%= request.getContextPath() %>/<%= anime.getImagePath() %>" 
                                     alt="<%= anime.getTitle() %>">
                            <% } else { %>
                                <img src="<%= request.getContextPath() %>/images/default.jpg" 
                                     alt="默认图片">
                            <% } %>
                        </div>
                    </div>
                    <div class="col-lg-8">
                        <div class="detail-info">
                            <h1 class="detail-title"><%= anime.getTitle() %></h1>
                            
                            <div class="detail-rating">
                                <i class="fas fa-star"></i>
                                <span class="h4 fw-bold"><%= anime.getRating() %></span>
                                <span class="ms-2">/ 10</span>
                            </div>
                            
                            <div class="detail-meta">
                                <div class="meta-item">
                                    <i class="fas fa-calendar"></i>
                                    <span class="ms-3">发行年份: <%= anime.getReleaseYear() %></span>
                                </div>
                                <div class="meta-item">
                                    <i class="fas fa-video"></i>
                                    <span class="ms-3">集数: <%= anime.getEpisodes() %>集</span>
                                </div>
                                <% if (anime.getDirector() != null && !anime.getDirector().isEmpty()) { %>
                                <div class="meta-item">
                                    <i class="fas fa-user-tie"></i>
                                    <span class="ms-3">导演: <%= anime.getDirector() %></span>
                                </div>
                                <% } %>
                                <% if (anime.getStudio() != null && !anime.getStudio().isEmpty()) { %>
                                <div class="meta-item">
                                    <i class="fas fa-building"></i>
                                    <span class="ms-3">制作公司: <%= anime.getStudio() %></span>
                                </div>
                                <% } %>
                            </div>
                            
                            <% if (anime.getGenre() != null && !anime.getGenre().isEmpty()) { %>
                            <div class="genre-badges">
                                <% 
                                String[] genres = anime.getGenre().split(",");
                                for (String genre : genres) { %>
                                    <span class="badge"><%= genre.trim() %></span>
                                <% } %>
                            </div>
                            <% } %>
                            
                            <div class="action-buttons mt-4">
                                <% if (session.getAttribute("role") != null && "admin".equals(session.getAttribute("role"))) { %>
                                    <a href="<%= request.getContextPath() %>/anime/edit?id=<%= anime.getId() %>" 
                                       class="btn btn-warning me-3">
                                        <i class="fas fa-edit me-2"></i>编辑
                                    </a>
                                <% } %>
                                <button class="btn btn-outline-light me-3">
                                    <i class="fas fa-star me-2"></i>收藏
                                </button>
                                <button class="btn btn-outline-light">
                                    <i class="fas fa-share-alt me-2"></i>分享
                                </button>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- 详细介绍 -->
        <div class="container">
            <% if (anime.getDescription() != null && !anime.getDescription().isEmpty()) { %>
            <div class="description-box">
                <h3 class="section-title">剧情简介</h3>
                <p class="fs-5"><%= anime.getDescription() %></p>
            </div>
            <% } %>

            <div class="row mb-5">
                <div class="col-lg-8">
                    <!-- 制作人员 -->
                    <h3 class="section-title">制作人员</h3>
                    <div class="row">
                        <% if (anime.getDirector() != null && !anime.getDirector().isEmpty()) { %>
                        <div class="col-md-6 mb-3">
                            <div class="staff-card">
                                <img src="https://via.placeholder.com/80" 
                                     class="staff-avatar" alt="导演">
                                <h5 class="fw-bold mb-1"><%= anime.getDirector() %></h5>
                                <p class="text-muted mb-0">导演</p>
                            </div>
                        </div>
                        <% } %>
                        <% if (anime.getStudio() != null && !anime.getStudio().isEmpty()) { %>
                        <div class="col-md-6 mb-3">
                            <div class="staff-card">
                                <img src="https://via.placeholder.com/80" 
                                     class="staff-avatar" alt="制作公司">
                                <h5 class="fw-bold mb-1"><%= anime.getStudio() %></h5>
                                <p class="text-muted mb-0">制作公司</p>
                            </div>
                        </div>
                        <% } %>
                    </div>

                    <!-- 详细信息 -->
                    <h3 class="section-title mt-5">详细信息</h3>
                    <div class="card">
                        <div class="card-body">
                            <table class="table">
                                <tbody>
                                    <tr>
                                        <th width="150">更新日期</th>
                                        <td><%= anime.getUpdatedAt() != null ? anime.getUpdatedAt().toString().substring(0, 10) : "" %></td>
                                    </tr>
                                    <tr>
                                        <th>创建日期</th>
                                        <td><%= anime.getCreatedAt() != null ? anime.getCreatedAt().toString().substring(0, 10) : "" %></td>
                                    </tr>
                                    <tr>
                                        <th>状态</th>
                                        <td>
                                            <% 
                                            String badgeClass = "bg-secondary";
                                            String statusText = "未指定";
                                            if (anime.getEpisodes() == 1) {
                                                badgeClass = "bg-success";
                                                statusText = "电影版";
                                            } else if (anime.getEpisodes() > 1 && anime.getEpisodes() <= 13) {
                                                badgeClass = "bg-info";
                                                statusText = "季度番";
                                            } else if (anime.getEpisodes() > 13 && anime.getEpisodes() <= 26) {
                                                badgeClass = "bg-warning";
                                                statusText = "半年番";
                                            } else if (anime.getEpisodes() > 26) {
                                                badgeClass = "bg-primary";
                                                statusText = "长篇";
                                            }
                                            %>
                                            <span class="badge <%= badgeClass %>"><%= statusText %></span>
                                        </td>
                                    </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4">
                    <!-- 推荐动漫 -->
                    <h3 class="section-title">推荐动漫</h3>
                    <% for (int i = 1; i <= 3; i++) { %>
                    <div class="card recommendation-card mb-3">
                        <div class="row g-0">
                            <div class="col-4">
                                <img src="https://via.placeholder.com/120x150" 
                                     class="recommendation-image" alt="推荐动漫">
                            </div>
                            <div class="col-8">
                                <div class="card-body">
                                    <h6 class="card-title fw-bold mb-2">进击的巨人</h6>
                                    <p class="card-text small text-muted mb-2">
                                        人类与巨人的生存之战...
                                    </p>
                                    <div class="d-flex justify-content-between align-items-center">
                                        <span class="badge bg-warning">
                                            <i class="fas fa-star me-1"></i>9.0
                                        </span>
                                        <button class="btn btn-sm btn-outline-primary">查看</button>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                    <% } %>

                    <!-- 评分统计 -->
                    <h3 class="section-title mt-5">评分分布</h3>
                    <div class="card">
                        <div class="card-body">
                            <canvas id="ratingChart" height="150"></canvas>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <% } else { %>
        <div class="alert alert-danger">
            <h4><i class="fas fa-exclamation-triangle me-2"></i>动漫不存在</h4>
            <p>请求的动漫信息不存在或已被删除。</p>
            <a href="<%= request.getContextPath() %>/guest/home" class="btn btn-primary">返回首页</a>
        </div>
        <% } %>
    </div>

 
    
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <script>
        // 评分分布图表
        const ctx = document.getElementById('ratingChart');
        if (ctx) {
            new Chart(ctx.getContext('2d'), {
                type: 'doughnut',
                data: {
                    labels: ['五星', '四星', '三星', '二星', '一星'],
                    datasets: [{
                        data: [65, 20, 10, 3, 2],
                        backgroundColor: [
                            '#667eea',
                            '#764ba2',
                            '#36d1dc',
                            '#5b86e5',
                            '#f7971e'
                        ],
                        borderWidth: 0
                    }]
                },
                options: {
                    responsive: true,
                    plugins: {
                        legend: {
                            position: 'bottom',
                        }
                    }
                }
            });
        }
    </script>
</body>
</html>