<%@ page language="java" pageEncoding="UTF-8"%>
<%@ page import="bean.Anime" %>
<%
    Anime anime = (Anime) request.getAttribute("anime");
    if (anime == null) {
        response.sendRedirect(request.getContextPath() + "/anime/list");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>编辑动漫</title>
<style type="text/css">
    .form-container {
        max-width: 600px;
        margin: 0 auto;
        background: white;
        border-radius: 15px;
        padding: 30px;
        box-shadow: 0 10px 30px rgba(0,0,0,0.1);
    }
    .form-header {
        text-align: center;
        margin-bottom: 30px;
        padding-bottom: 20px;
        border-bottom: 2px solid #f0f0f0;
    }
    .form-header h2 {
        color: #333;
        font-weight: bold;
    }
    .form-group {
        margin-bottom: 20px;
    }
    .form-group label {
        display: block;
        margin-bottom: 8px;
        color: #555;
        font-weight: 600;
    }
    .form-group input, .form-group textarea {
        width: 100%;
        padding: 10px 15px;
        border: 2px solid #e1e1e1;
        border-radius: 8px;
        font-size: 1rem;
        transition: all 0.3s;
    }
    .form-group input:focus, .form-group textarea:focus {
        border-color: #667eea;
        box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        outline: none;
    }
    .form-group textarea {
        min-height: 120px;
        resize: vertical;
    }
    .form-actions {
        display: flex;
        justify-content: center;
        gap: 20px;
        margin-top: 30px;
    }
    .btn-submit {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        color: white;
        border: none;
        padding: 12px 30px;
        border-radius: 8px;
        font-weight: 600;
        font-size: 16px;
        cursor: pointer;
        transition: all 0.3s;
    }
    .btn-submit:hover {
        transform: translateY(-2px);
        box-shadow: 0 7px 14px rgba(102, 126, 234, 0.3);
    }
    .btn-cancel {
        background: #6c757d;
        color: white;
        border: none;
        padding: 12px 30px;
        border-radius: 8px;
        font-weight: 600;
        font-size: 16px;
        cursor: pointer;
        text-decoration: none;
        display: inline-flex;
        align-items: center;
        justify-content: center;
        transition: all 0.3s;
    }
    .btn-cancel:hover {
        background: #5a6268;
        color: white;
        transform: translateY(-2px);
        text-decoration: none;
    }
</style>
</head>
<body>
    <%@ include file="../header.jsp" %>
    
    <div class="container mt-4">
        <div class="form-container">
            <div class="form-header">
                <h2><i class="fas fa-edit text-warning me-2"></i>编辑动漫信息</h2>
                <p class="text-muted">修改动漫详细信息</p>
            </div>
            
            <form action="<%= request.getContextPath() %>/anime/update" method="post" enctype="multipart/form-data">
                <input type="hidden" name="id" value="<%= anime.getId() %>">
                
                <div class="form-group">
                    <label>标题 *</label>
                    <input type="text" name="title" value="<%= anime.getTitle() != null ? anime.getTitle() : "" %>" required>
                </div>
                
                <div class="form-group">
                    <label>类型 *</label>
                    <input type="text" name="genre" value="<%= anime.getGenre() != null ? anime.getGenre() : "" %>" required>
                </div>
                
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group">
                            <label>集数</label>
                            <input type="number" name="episodes" value="<%= anime.getEpisodes() %>" min="1">
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group">
                            <label>发行年份</label>
                            <input type="number" name="releaseYear" value="<%= anime.getReleaseYear() %>" min="1900" max="2024">
                        </div>
                    </div>
                </div>
                
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group">
                            <label>导演</label>
                            <input type="text" name="director" value="<%= anime.getDirector() != null ? anime.getDirector() : "" %>">
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group">
                            <label>制作公司</label>
                            <input type="text" name="studio" value="<%= anime.getStudio() != null ? anime.getStudio() : "" %>">
                        </div>
                    </div>
                </div>
                
                <div class="form-group">
                    <label>评分 (0-10)</label>
                    <input type="number" step="0.1" name="rating" value="<%= anime.getRating() %>" min="0" max="10" required>
                </div>
                
                <div class="form-group">
                    <label>描述</label>
                    <textarea name="description"><%= anime.getDescription() != null ? anime.getDescription() : "" %></textarea>
                </div>
                
                <div class="form-group">
                    <label>图片 (可选，留空保持原图)</label>
                    <input type="file" name="image" accept="image/*">
                    <% if (anime.getImagePath() != null && !anime.getImagePath().isEmpty()) { %>
                        <div class="mt-2">
                            <small class="text-muted">当前图片: <%= anime.getImagePath() %></small>
                        </div>
                    <% } %>
                </div>
                
                <div class="form-actions">
                    <button type="submit" class="btn-submit">
                        <i class="fas fa-save me-2"></i>保存修改
                    </button>
                    <a href="<%= request.getContextPath() %>/anime/list" class="btn-cancel">
                        <i class="fas fa-times me-2"></i>取消
                    </a>
                </div>
            </form>
        </div>
    </div>
   
</body>
</html>