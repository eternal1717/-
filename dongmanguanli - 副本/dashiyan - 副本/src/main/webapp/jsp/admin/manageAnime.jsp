<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bean.Anime" %>
<%@ page import="java.util.List" %>
<%
    @SuppressWarnings("unchecked")
    List<Anime> animeList = (List<Anime>) request.getAttribute("animeList");
    String keyword = (String) request.getAttribute("keyword");
    Integer currentPage = (Integer) request.getAttribute("currentPage");
    Integer totalPages = (Integer) request.getAttribute("totalPages");
    Integer totalAnime = (Integer) request.getAttribute("totalAnime");
    Integer pageSize = (Integer) request.getAttribute("pageSize");
    
    if (currentPage == null) currentPage = 1;
    if (totalPages == null) totalPages = 1;
    if (totalAnime == null) totalAnime = 0;
    if (pageSize == null) pageSize = 12;
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>动漫管理</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .anime-card {
            transition: all 0.3s ease;
            border: none;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 5px 15px rgba(0,0,0,0.08);
            height: 100%;
        }
        .anime-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 15px 30px rgba(0,0,0,0.15);
        }
        .anime-image {
            height: 250px;
            object-fit: cover;
            width: 100%;
        }
        .anime-rating {
            position: absolute;
            top: 15px;
            right: 15px;
            background: rgba(0,0,0,0.7);
            color: #ffc107;
            padding: 5px 10px;
            border-radius: 20px;
            font-weight: bold;
        }
        .anime-badge {
            position: absolute;
            top: 15px;
            left: 15px;
            padding: 5px 10px;
            border-radius: 5px;
            font-size: 0.8rem;
            font-weight: 600;
        }
        .action-buttons .btn {
            border-radius: 8px;
            padding: 8px 15px;
            font-size: 0.9rem;
            transition: all 0.3s;
        }
        .action-buttons .btn:hover {
            transform: scale(1.05);
        }
        .search-box {
            max-width: 400px;
        }
        .pagination .page-item.active .page-link {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border-color: #667eea;
        }
        .empty-state {
            text-align: center;
            padding: 80px 20px;
        }
        .empty-state i {
            font-size: 5rem;
            color: #dee2e6;
            margin-bottom: 20px;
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
        .sort-dropdown .dropdown-item.active {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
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
        <div class="row mb-4">
            <div class="col-12">
                <div class="d-flex justify-content-between align-items-center">
                    <div>
                        <h2 class="fw-bold">
                            <i class="fas fa-film text-primary me-2"></i>动漫管理
                        </h2>
                        <p class="text-muted mb-0">管理所有动漫作品</p>
                    </div>
                    <a href="<%= request.getContextPath() %>/jsp/admin/addAnime.jsp" class="btn btn-primary">
                        <i class="fas fa-plus me-2"></i>添加动漫
                    </a>
                </div>
                <nav aria-label="breadcrumb">
                    <ol class="breadcrumb">
                        <li class="breadcrumb-item"><a href="<%= request.getContextPath() %>/admin/dashboard">首页</a></li>
                        <li class="breadcrumb-item active">动漫管理</li>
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
                                <form action="<%= request.getContextPath() %>/anime/search" method="get" class="d-flex">
                                    <div class="input-group search-box">
                                        <input type="text" class="form-control" placeholder="搜索动漫..." 
                                               name="keyword" value="<%= keyword != null ? keyword : "" %>">
                                        <button class="btn btn-outline-primary" type="submit">
                                            <i class="fas fa-search"></i>
                                        </button>
                                    </div>
                                </form>
                            </div>
                            <div class="col-md-6 text-md-end">
                                <div class="dropdown sort-dropdown d-inline-block me-3">
                                    <button class="btn btn-outline-secondary dropdown-toggle" type="button" 
                                            data-bs-toggle="dropdown">
                                        <i class="fas fa-sort me-2"></i>排序
                                    </button>
                                    <ul class="dropdown-menu">
                                        <li><a class="dropdown-item active" href="#">按评分排序</a></li>
                                        <li><a class="dropdown-item" href="#">按时间排序</a></li>
                                        <li><a class="dropdown-item" href="#">按名称排序</a></li>
                                    </ul>
                                </div>
                                <div class="dropdown d-inline-block">
                                    <button class="btn btn-outline-secondary dropdown-toggle" type="button" 
                                            data-bs-toggle="dropdown">
                                        <i class="fas fa-filter me-2"></i>筛选
                                    </button>
                                    <ul class="dropdown-menu">
                                        <li><a class="dropdown-item" href="#">全部类型</a></li>
                                        <li><hr class="dropdown-divider"></li>
                                        <li><a class="dropdown-item" href="#">动作</a></li>
                                        <li><a class="dropdown-item" href="#">奇幻</a></li>
                                        <li><a class="dropdown-item" href="#">科幻</a></li>
                                        <li><a class="dropdown-item" href="#">喜剧</a></li>
                                    </ul>
                                </div>
                            </div>
                        </div>
                        
                        <% if (keyword != null && !keyword.isEmpty()) { %>
                            <div class="mt-3">
                                <span class="filter-badge">
                                    搜索: <%= keyword %>
                                    <span class="close" onclick="clearSearch()">&times;</span>
                                </span>
                            </div>
                        <% } %>
                    </div>
                </div>
            </div>
        </div>

        <% if (animeList != null && !animeList.isEmpty()) { %>
            <div class="row">
                <% for (Anime anime : animeList) { 
                    String description = anime.getDescription();
                    if (description != null && description.length() > 60) {
                        description = description.substring(0, 60) + "...";
                    }
                %>
                    <div class="col-xl-3 col-lg-4 col-md-6 mb-4">
                        <div class="card anime-card">
                            <div class="position-relative">
                                <% if (anime.getImagePath() != null && !anime.getImagePath().isEmpty()) { %>
                                    <img src="<%= request.getContextPath() %>/<%= anime.getImagePath() %>" 
                                         class="anime-image" alt="<%= anime.getTitle() %>">
                                <% } else { %>
                                    <img src="<%= request.getContextPath() %>/images/default.jpg" 
                                         class="anime-image" alt="默认图片">
                                <% } %>
                                <div class="anime-rating">
                                    <i class="fas fa-star me-1"></i><%= anime.getRating() %>
                                </div>
                                <span class="anime-badge bg-primary text-white">
                                    <%= anime.getReleaseYear() %>年
                                </span>
                            </div>
                            <div class="card-body">
                                <h5 class="card-title fw-bold mb-2"><%= anime.getTitle() %></h5>
                                <p class="card-text text-muted small mb-3">
                                    <%= description %>
                                </p>
                                <div class="d-flex flex-wrap mb-3">
                                    <% if (anime.getGenre() != null) { 
                                        String[] genres = anime.getGenre().split(",");
                                        for (String genre : genres) { %>
                                            <span class="badge bg-light text-dark me-1 mb-1"><%= genre.trim() %></span>
                                    <%   }
                                       } %>
                                </div>
                                <div class="d-flex justify-content-between align-items-center">
                                    <small class="text-muted">
                                        <i class="fas fa-video me-1"></i><%= anime.getEpisodes() %>集
                                    </small>
                                    <div class="action-buttons">
                                        <a href="<%= request.getContextPath() %>/anime/detail?id=<%= anime.getId() %>" 
                                           class="btn btn-sm btn-outline-primary me-1" title="查看">
                                            <i class="fas fa-eye"></i>
                                        </a>
                                        <a href="<%= request.getContextPath() %>/anime/edit?id=<%= anime.getId() %>" 
                                           class="btn btn-sm btn-outline-warning me-1" title="编辑">
                                            <i class="fas fa-edit"></i>
                                        </a>
                                        <button class="btn btn-sm btn-outline-danger" 
                                                onclick="confirmDelete(<%= anime.getId() %>, '<%= anime.getTitle().replace("'", "\\'") %>')" title="删除">
                                            <i class="fas fa-trash"></i>
                                        </button>
                                    </div>
                                </div>
                            </div>
                            <div class="card-footer bg-white border-top-0 pt-0">
                                <small class="text-muted">
                                    <i class="fas fa-clock me-1"></i>
                                    更新于: <%= anime.getUpdatedAt() != null ? anime.getUpdatedAt().toString().substring(0, 16) : "" %>
                                </small>
                            </div>
                        </div>
                    </div>
                <% } %>
            </div>
            
            <!-- 分页导航 -->
            <div class="row mt-4">
                <div class="col-12">
                    <div class="card shadow-sm">
                        <div class="card-body">
                            <div class="d-flex justify-content-between align-items-center">
                                <div class="pagination-info">
                                    显示第 <%= ((currentPage - 1) * pageSize) + 1 %> - 
                                    <%= Math.min(currentPage * pageSize, totalAnime) %> 条记录，
                                    共 <%= totalAnime %> 条记录
                                </div>
                                <nav aria-label="Page navigation">
                                    <ul class="pagination justify-content-center mb-0">
                                        <% if (currentPage > 1) { %>
                                        <li class="page-item">
                                            <a class="page-link" href="<%= request.getContextPath() %>/anime/list?page=<%= currentPage-1 %><%= keyword != null && !keyword.isEmpty() ? "&keyword=" + keyword : "" %>">
                                                上一页
                                            </a>
                                        </li>
                                        <% } %>
                                        
                                        <% 
                                        int startPage = Math.max(1, currentPage - 2);
                                        int endPage = Math.min(totalPages, currentPage + 2);
                                        
                                        if (startPage > 1) { %>
                                        <li class="page-item">
                                            <a class="page-link" href="<%= request.getContextPath() %>/anime/list?page=1<%= keyword != null && !keyword.isEmpty() ? "&keyword=" + keyword : "" %>">1</a>
                                        </li>
                                        <% if (startPage > 2) { %>
                                        <li class="page-item disabled">
                                            <span class="page-link">...</span>
                                        </li>
                                        <% } } %>
                                        
                                        <% for (int i = startPage; i <= endPage; i++) { %>
                                        <li class="page-item <%= i == currentPage ? "active" : "" %>">
                                            <a class="page-link" href="<%= request.getContextPath() %>/anime/list?page=<%= i %><%= keyword != null && !keyword.isEmpty() ? "&keyword=" + keyword : "" %>"><%= i %></a>
                                        </li>
                                        <% } %>
                                        
                                        <% if (endPage < totalPages) { 
                                            if (endPage < totalPages - 1) { %>
                                        <li class="page-item disabled">
                                            <span class="page-link">...</span>
                                        </li>
                                        <% } %>
                                        <li class="page-item">
                                            <a class="page-link" href="<%= request.getContextPath() %>/anime/list?page=<%= totalPages %><%= keyword != null && !keyword.isEmpty() ? "&keyword=" + keyword : "" %>"><%= totalPages %></a>
                                        </li>
                                        <% } %>
                                        
                                        <% if (currentPage < totalPages) { %>
                                        <li class="page-item">
                                            <a class="page-link" href="<%= request.getContextPath() %>/anime/list?page=<%= currentPage+1 %><%= keyword != null && !keyword.isEmpty() ? "&keyword=" + keyword : "" %>">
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
            </div>
        <% } else { %>
            <div class="row">
                <div class="col-12">
                    <div class="card shadow-sm">
                        <div class="card-body empty-state">
                            <i class="fas fa-film"></i>
                            <h4 class="text-muted mb-3">暂无动漫数据</h4>
                            <p class="text-muted mb-4">添加你的第一部动漫作品，开始构建动漫库吧！</p>
                            <a href="<%= request.getContextPath() %>/jsp/admin/addAnime.jsp" class="btn btn-primary">
                                <i class="fas fa-plus me-2"></i>添加动漫
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        <% } %>
    </div>
    
    <!-- 删除确认模态框 -->
    <div class="modal fade" id="deleteModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title text-danger">
                        <i class="fas fa-exclamation-triangle me-2"></i>确认删除
                    </h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <p>确定要删除动漫 <span id="animeTitle" class="fw-bold"></span> 吗？</p>
                    <p class="text-danger small">此操作不可撤销，请谨慎操作！</p>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
                    <button type="button" class="btn btn-danger" id="confirmDeleteBtn">确认删除</button>
                </div>
            </div>
        </div>
    </div>

    <!-- 添加 Bootstrap JavaScript 文件 -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        let animeToDelete = null;
        
        function confirmDelete(id, title) {
            animeToDelete = id;
            document.getElementById('animeTitle').textContent = title;
            const modal = new bootstrap.Modal(document.getElementById('deleteModal'));
            modal.show();
        }
        
        document.getElementById('confirmDeleteBtn').addEventListener('click', function() {
            if (animeToDelete) {
                window.location.href = '<%= request.getContextPath() %>/anime/delete?id=' + animeToDelete;
            }
        });
        
        function clearSearch() {
            window.location.href = '<%= request.getContextPath() %>/anime/list';
        }
    </script>
</body>
</html>