<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bean.Anime" %>
<%@ page import="java.util.List" %>
<%
    @SuppressWarnings("unchecked")
    List<Anime> animeList = (List<Anime>) request.getAttribute("animeList");
    @SuppressWarnings("unchecked")
    List<Anime> topAnimeList = (List<Anime>) request.getAttribute("topAnimeList");
    
    Integer animeCount = (Integer) request.getAttribute("animeCount");
    Integer recentAnimeCount = (Integer) request.getAttribute("recentAnimeCount");
    Double avgRating = (Double) request.getAttribute("avgRating");
    
    String keyword = (String) request.getAttribute("keyword");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>动漫世界 - 首页</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .hero-section {
            background: linear-gradient(rgba(0,0,0,0.7), rgba(0,0,0,0.7)), 
                        url('https://images.unsplash.com/photo-1578662996442-48f60103fc96?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80');
            background-size: cover;
            background-position: center;
            color: white;
            padding: 100px 0;
            border-radius: 20px;
            margin-bottom: 50px;
        }
        .hero-title {
            font-size: 3.5rem;
            font-weight: bold;
            margin-bottom: 20px;
            text-shadow: 2px 2px 10px rgba(0,0,0,0.5);
        }
        .hero-subtitle {
            font-size: 1.2rem;
            margin-bottom: 30px;
            opacity: 0.9;
        }
        .featured-card {
            border-radius: 15px;
            overflow: hidden;
            transition: all 0.3s ease;
            border: none;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
        }
        .featured-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 20px 40px rgba(0,0,0,0.2);
        }
        .featured-image {
            height: 400px;
            object-fit: cover;
            width: 100%;
        }
        .genre-filter .btn {
            border-radius: 25px;
            padding: 8px 20px;
            margin: 0 5px 10px;
            transition: all 0.3s;
        }
        .genre-filter .btn:hover, .genre-filter .btn.active {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border-color: #667eea;
        }
        .anime-card-guest {
            border: none;
            border-radius: 15px;
            overflow: hidden;
            transition: all 0.3s;
            height: 100%;
            box-shadow: 0 5px 15px rgba(0,0,0,0.08);
        }
        .anime-card-guest:hover {
            transform: translateY(-5px);
            box-shadow: 0 15px 30px rgba(0,0,0,0.15);
        }
        .anime-image-guest {
            height: 200px;
            object-fit: cover;
            width: 100%;
        }
        .rating-badge {
            position: absolute;
            top: 10px;
            right: 10px;
            background: rgba(0,0,0,0.8);
            color: #ffc107;
            padding: 5px 10px;
            border-radius: 15px;
            font-weight: bold;
            font-size: 0.9rem;
        }
        .trending-badge {
            position: absolute;
            top: 10px;
            left: 10px;
            background: #ff4757;
            color: white;
            padding: 5px 10px;
            border-radius: 5px;
            font-size: 0.8rem;
            font-weight: bold;
        }
        .view-btn {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 8px;
            padding: 8px 20px;
            font-weight: 500;
            transition: all 0.3s;
        }
        .view-btn:hover {
            transform: scale(1.05);
            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.3);
        }
        .section-title {
            position: relative;
            padding-bottom: 15px;
            margin-bottom: 30px;
        }
        .section-title:after {
            content: '';
            position: absolute;
            bottom: 0;
            left: 0;
            width: 60px;
            height: 4px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border-radius: 2px;
        }
        .stat-card {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border-radius: 15px;
            padding: 20px;
            text-align: center;
            transition: all 0.3s;
            box-shadow: 0 10px 20px rgba(102, 126, 234, 0.3);
        }
        .stat-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 15px 30px rgba(102, 126, 234, 0.5);
        }
        .stat-number {
            font-size: 2.5rem;
            font-weight: bold;
            margin-bottom: 5px;
        }
        .stat-label {
            font-size: 0.9rem;
            opacity: 0.9;
        }
        .top-anime-item {
            padding: 10px;
            border-bottom: 1px solid #eee;
            transition: all 0.3s;
        }
        .top-anime-item:hover {
            background: #f8f9fa;
            border-radius: 10px;
        }
        .rank-number {
            width: 30px;
            height: 30px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <%@ include file="../header.jsp" %>
    
    <div class="container-fluid">
        <!-- 英雄区域 -->
        <div class="hero-section text-center">
            <div class="container">
                <h1 class="hero-title">欢迎来到动漫世界</h1>
                <p class="hero-subtitle">探索精彩的二次元世界，发现属于你的动漫宝藏</p>
                <form action="<%= request.getContextPath() %>/anime/search" method="get" class="w-75 mx-auto">
                    <div class="input-group input-group-lg shadow-lg">
                        <input type="text" class="form-control" placeholder="搜索你喜欢的动漫..." 
                               name="keyword" value="<%= keyword != null ? keyword : "" %>" required>
                        <button class="btn btn-primary" type="submit">
                            <i class="fas fa-search me-2"></i>搜索
                        </button>
                    </div>
                </form>
            </div>
        </div>

        <!-- 数据统计卡片 -->
        <div class="row mb-5">
            <div class="col-md-3 mb-4">
                <div class="stat-card">
                    <i class="fas fa-film fa-2x mb-3"></i>
                    <div class="stat-number"><%= animeCount != null ? animeCount : 0 %></div>
                    <div class="stat-label">动漫总数</div>
                </div>
            </div>
            <div class="col-md-3 mb-4">
                <div class="stat-card">
                    <i class="fas fa-plus-circle fa-2x mb-3"></i>
                    <div class="stat-number"><%= recentAnimeCount != null ? recentAnimeCount : 0 %></div>
                    <div class="stat-label">本月新增</div>
                </div>
            </div>
            <div class="col-md-3 mb-4">
                <div class="stat-card">
                    <i class="fas fa-star fa-2x mb-3"></i>
                    <div class="stat-number"><%= avgRating != null ? String.format("%.1f", avgRating) : "0.0" %></div>
                    <div class="stat-label">平均评分</div>
                </div>
            </div>
            <div class="col-md-3 mb-4">
                <div class="stat-card">
                    <i class="fas fa-chart-line fa-2x mb-3"></i>
                    <div class="stat-number">100%</div>
                    <div class="stat-label">数据完整度</div>
                </div>
            </div>
        </div>

        <!-- 热门推荐和排行榜 -->
        <div class="row mb-5">
            <div class="col-lg-8 mb-4">
                <div class="featured-card">
                    <div class="position-relative">
                        <img src="https://images.unsplash.com/photo-1578662996442-48f60103fc96?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80" 
                             class="featured-image" alt="热门动漫">
                        <div class="position-absolute bottom-0 start-0 p-4 text-white">
                            <span class="badge bg-danger fs-6 mb-2">热门推荐</span>
                            <% if (topAnimeList != null && !topAnimeList.isEmpty()) { 
                                Anime topAnime = topAnimeList.get(0);
                                String description = topAnime.getDescription();
                                if (description != null && description.length() > 80) {
                                    description = description.substring(0, 80) + "...";
                                }
                            %>
                                <h2 class="fw-bold"><%= topAnime.getTitle() %></h2>
                                <p class="mb-3">
                                    <%= description %>
                                </p>
                                <div class="d-flex align-items-center">
                                    <div class="rating me-4">
                                        <i class="fas fa-star text-warning"></i>
                                        <i class="fas fa-star text-warning"></i>
                                        <i class="fas fa-star text-warning"></i>
                                        <i class="fas fa-star text-warning"></i>
                                        <i class="fas fa-star text-warning"></i>
                                        <span class="ms-2"><%= String.format("%.1f", topAnime.getRating()) %></span>
                                    </div>
                                    <span><i class="fas fa-video me-1"></i> 
                                        <%= topAnime.getEpisodes() %>集
                                    </span>
                                </div>
                            <% } %>
                        </div>
                    </div>
                </div>
            </div>
            
            <div class="col-lg-4 mb-4">
                <div class="card h-100 featured-card">
                    <div class="card-header bg-white">
                        <h5 class="card-title fw-bold">
                            <i class="fas fa-trophy text-warning me-2"></i>评分排行榜
                        </h5>
                        <p class="text-muted small mb-0">实时更新，按评分排序</p>
                    </div>
                    <div class="card-body">
                        <% if (topAnimeList != null && !topAnimeList.isEmpty()) { 
                            int rank = 0;
                            for (Anime anime : topAnimeList) {
                                rank++;
                        %>
                        <div class="top-anime-item d-flex align-items-center">
                            <div class="rank-number me-3">
                                <span class="badge <%= rank == 1 ? "bg-warning" : rank == 2 ? "bg-secondary" : rank == 3 ? "bg-danger" : "bg-light text-dark" %>">
                                    <%= rank %>
                                </span>
                            </div>
                            <div class="flex-grow-1">
                                <div class="d-flex justify-content-between align-items-center">
                                    <div>
                                        <h6 class="fw-bold mb-1"><%= anime.getTitle() %></h6>
                                        <small class="text-muted">
                                            <%= anime.getReleaseYear() %>年 · 
                                            <%= anime.getEpisodes() %>集
                                        </small>
                                    </div>
                                    <div class="text-warning fw-bold">
                                        <%= String.format("%.1f", anime.getRating()) %>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <% } %>
                        <% } else { %>
                        <div class="text-center py-4">
                            <i class="fas fa-film fa-3x text-muted mb-3"></i>
                            <p class="text-muted">暂无数据</p>
                        </div>
                        <% } %>
                    </div>
                    <div class="card-footer bg-white">
                        <small class="text-muted">
                            <i class="fas fa-sync-alt me-1"></i>数据实时更新
                        </small>
                    </div>
                </div>
            </div>
        </div>

        <!-- 类型筛选 -->
        <div class="row mb-4">
            <div class="col-12">
                <h3 class="section-title">按类型浏览</h3>
                <div class="genre-filter text-center">
                    <button class="btn btn-outline-primary active" onclick="filterByGenre('all')">全部</button>
                    <button class="btn btn-outline-primary" onclick="filterByGenre('冒险')">冒险</button>
                    <button class="btn btn-outline-primary" onclick="filterByGenre('奇幻')">奇幻</button>
                    <button class="btn btn-outline-primary" onclick="filterByGenre('科幻')">科幻</button>
                    <button class="btn btn-outline-primary" onclick="filterByGenre('喜剧')">喜剧</button>
                    <button class="btn btn-outline-primary" onclick="filterByGenre('恋爱')">恋爱</button>
                    <button class="btn btn-outline-primary" onclick="filterByGenre('悬疑')">悬疑</button>
                </div>
            </div>
        </div>

        <!-- 动漫列表 -->
        <div class="row mb-5">
            <div class="col-12 mb-4">
                <div class="d-flex justify-content-between align-items-center">
                    <h3 class="section-title">热门动漫</h3>
                    <a href="#" class="text-primary text-decoration-none">
                        查看更多 <i class="fas fa-arrow-right ms-1"></i>
                    </a>
                </div>
            </div>
            
            <% if (animeList != null && !animeList.isEmpty()) { 
                int count = 0;
                for (Anime anime : animeList) {
                    if (count >= 8) break;
                    String description = anime.getDescription();
                    if (description != null && description.length() > 80) {
                        description = description.substring(0, 80) + "...";
                    }
            %>
                    <div class="col-xl-3 col-lg-4 col-md-6 mb-4">
                        <div class="card anime-card-guest">
                            <div class="position-relative">
                                <% if (anime.getImagePath() != null && !anime.getImagePath().isEmpty()) { %>
                                    <img src="<%= request.getContextPath() %>/<%= anime.getImagePath() %>" 
                                         class="anime-image-guest" alt="<%= anime.getTitle() %>">
                                <% } else { %>
                                    <img src="<%= request.getContextPath() %>/images/default.jpg" 
                                         class="anime-image-guest" alt="默认图片">
                                <% } %>
                                <div class="rating-badge">
                                    <i class="fas fa-star me-1"></i><%= String.format("%.1f", anime.getRating()) %>
                                </div>
                                <% if (count < 3) { %>
                                    <div class="trending-badge">
                                        热门
                                    </div>
                                <% } %>
                            </div>
                            <div class="card-body">
                                <h5 class="card-title fw-bold mb-2"><%= anime.getTitle() %></h5>
                                <p class="card-text text-muted small mb-3">
                                    <%= description %>
                                </p>
                                <div class="d-flex justify-content-between align-items-center">
                                    <div>
                                        <% if (anime.getGenre() != null && anime.getGenre().contains(",")) { %>
                                            <span class="badge bg-light text-dark me-1"><%= anime.getGenre().split(",")[0].trim() %></span>
                                        <% } else if (anime.getGenre() != null) { %>
                                            <span class="badge bg-light text-dark me-1"><%= anime.getGenre() %></span>
                                        <% } %>
                                        <small class="text-muted">
                                            <i class="fas fa-calendar me-1"></i><%= anime.getReleaseYear() %>
                                        </small>
                                    </div>
                                    <a href="<%= request.getContextPath() %>/anime/detail?id=<%= anime.getId() %>" 
                                       class="view-btn btn-sm">
                                        <i class="fas fa-eye me-1"></i>查看
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>
            <% 
                    count++;
                } %>
            <% } else { %>
                <div class="col-12">
                    <div class="text-center py-5">
                        <i class="fas fa-film fa-4x text-muted mb-4"></i>
                        <h4 class="text-muted">暂无动漫数据</h4>
                        <p class="text-muted">稍后再来查看</p>
                    </div>
                </div>
            <% } %>
        </div>
    </div>

    <script>
        document.querySelectorAll('.genre-filter .btn').forEach(btn => {
            btn.addEventListener('click', function() {
                document.querySelectorAll('.genre-filter .btn').forEach(b => {
                    b.classList.remove('active');
                });
                this.classList.add('active');
            });
        });
        
        function filterByGenre(genre) {
            alert('筛选功能：' + genre);
        }
    </script>
</body>
</html>