<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>添加动漫</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .form-container {
            max-width: 800px;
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
        .form-label {
            font-weight: 600;
            color: #555;
            margin-bottom: 8px;
        }
        .form-control, .form-select {
            border: 2px solid #e1e1e1;
            border-radius: 10px;
            padding: 12px 15px;
            transition: all 0.3s;
        }
        .form-control:focus, .form-select:focus {
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        }
        .rating-stars {
            color: #ffc107;
            font-size: 24px;
            cursor: pointer;
        }
        .rating-stars .star {
            margin-right: 5px;
        }
        .image-upload {
            border: 2px dashed #ccc;
            border-radius: 10px;
            padding: 30px;
            text-align: center;
            cursor: pointer;
            transition: all 0.3s;
        }
        .image-upload:hover {
            border-color: #667eea;
            background: #f8f9ff;
        }
        .image-preview {
            width: 200px;
            height: 280px;
            object-fit: cover;
            border-radius: 10px;
            display: none;
            margin: 0 auto;
        }
        .submit-btn {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            padding: 15px 40px;
            border-radius: 10px;
            font-weight: 600;
            font-size: 16px;
            transition: all 0.3s;
        }
        .submit-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 7px 14px rgba(102, 126, 234, 0.3);
        }
        .genre-tags {
            display: flex;
            flex-wrap: wrap;
            gap: 10px;
            margin-top: 10px;
        }
        .genre-tag {
            background: #eef2ff;
            color: #667eea;
            padding: 5px 15px;
            border-radius: 20px;
            cursor: pointer;
            transition: all 0.3s;
            border: 2px solid transparent;
        }
        .genre-tag:hover {
            background: #667eea;
            color: white;
        }
        .genre-tag.active {
            background: #667eea;
            color: white;
            border-color: #667eea;
        }
    </style>
</head>
<body>
    <%@ include file="../header.jsp" %>
    
    <div class="container mt-4">
        <div class="form-container">
            <div class="form-header">
                <h2><i class="fas fa-plus-circle text-primary me-2"></i>添加新动漫</h2>
                <p class="text-muted">请填写动漫的详细信息</p>
            </div>
            
            <form action="<%= request.getContextPath() %>/anime/add" method="post" enctype="multipart/form-data">
                <div class="row mb-4">
                    <div class="col-md-8">
                        <div class="mb-3">
                            <label class="form-label">动漫名称 *</label>
                            <input type="text" class="form-control" name="title" required 
                                   placeholder="请输入动漫名称">
                        </div>
                        
                        <div class="mb-3">
                            <label class="form-label">动漫描述</label>
                            <textarea class="form-control" name="description" rows="4" 
                                      placeholder="请输入动漫描述..."></textarea>
                        </div>
                        
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">集数</label>
                                <input type="number" class="form-control" name="episodes" 
                                       placeholder="如：12, 24, 50...">
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">发行年份</label>
                                <input type="number" class="form-control" name="releaseYear" 
                                       placeholder="如：2020">
                            </div>
                        </div>
                        
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">导演</label>
                                <input type="text" class="form-control" name="director" 
                                       placeholder="请输入导演姓名">
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">制作公司</label>
                                <input type="text" class="form-control" name="studio" 
                                       placeholder="请输入制作公司">
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-4">
                        <div class="mb-3">
                            <label class="form-label">封面图片</label>
                            <div class="image-upload" onclick="document.getElementById('imageInput').click()">
                                <i class="fas fa-cloud-upload-alt fa-3x text-muted mb-3"></i>
                                <p class="mb-2">点击上传图片</p>
                                <p class="text-muted small">支持 JPG, PNG 格式</p>
                                <input type="file" id="imageInput" name="image" accept="image/*" 
                                       style="display: none;" onchange="previewImage(event)">
                            </div>
                            <img id="imagePreview" class="image-preview mt-3" alt="图片预览">
                        </div>
                    </div>
                </div>
                
                <div class="mb-4">
                    <label class="form-label">类型标签</label>
                    <div class="genre-tags" id="genreTags">
                        <span class="genre-tag" onclick="toggleGenre(this)">冒险</span>
                        <span class="genre-tag" onclick="toggleGenre(this)">奇幻</span>
                        <span class="genre-tag" onclick="toggleGenre(this)">动作</span>
                        <span class="genre-tag" onclick="toggleGenre(this)">科幻</span>
                        <span class="genre-tag" onclick="toggleGenre(this)">喜剧</span>
                        <span class="genre-tag" onclick="toggleGenre(this)">恋爱</span>
                        <span class="genre-tag" onclick="toggleGenre(this)">悬疑</span>
                        <span class="genre-tag" onclick="toggleGenre(this)">热血</span>
                        <span class="genre-tag" onclick="toggleGenre(this)">校园</span>
                        <span class="genre-tag" onclick="toggleGenre(this)">治愈</span>
                    </div>
                    <input type="hidden" id="genreInput" name="genre" value="">
                </div>
                
                <div class="mb-4">
                    <label class="form-label">评分</label>
                    <div class="rating-stars mb-2" id="ratingStars">
                        <span class="star" data-value="1"><i class="far fa-star"></i></span>
                        <span class="star" data-value="2"><i class="far fa-star"></i></span>
                        <span class="star" data-value="3"><i class="far fa-star"></i></span>
                        <span class="star" data-value="4"><i class="far fa-star"></i></span>
                        <span class="star" data-value="5"><i class="far fa-star"></i></span>
                        <span class="star" data-value="6"><i class="far fa-star"></i></span>
                        <span class="star" data-value="7"><i class="far fa-star"></i></span>
                        <span class="star" data-value="8"><i class="far fa-star"></i></span>
                        <span class="star" data-value="9"><i class="far fa-star"></i></span>
                        <span class="star" data-value="10"><i class="far fa-star"></i></span>
                    </div>
                    <input type="hidden" id="ratingInput" name="rating" value="0">
                    <div class="d-flex justify-content-between">
                        <span class="text-muted">1星 - 很差</span>
                        <span class="text-muted">10星 - 完美</span>
                    </div>
                </div>
                
                <div class="text-center mt-5">
                    <button type="submit" class="submit-btn me-3">
                        <i class="fas fa-save me-2"></i>保存动漫
                    </button>
                    <a href="<%= request.getContextPath() %>/anime/list" class="btn btn-outline-secondary">
                        <i class="fas fa-times me-2"></i>取消
                    </a>
                </div>
            </form>
        </div>
    </div>    
    <script>
        function previewImage(event) {
            const input = event.target;
            const preview = document.getElementById('imagePreview');
            
            if (input.files && input.files[0]) {
                const reader = new FileReader();
                
                reader.onload = function(e) {
                    preview.src = e.target.result;
                    preview.style.display = 'block';
                }
                
                reader.readAsDataURL(input.files[0]);
            }
        }
        
        const stars = document.querySelectorAll('#ratingStars .star');
        const ratingInput = document.getElementById('ratingInput');
        
        stars.forEach(star => {
            star.addEventListener('click', function() {
                const value = parseInt(this.getAttribute('data-value'));
                ratingInput.value = value;
                
                stars.forEach((s, index) => {
                    const starIcon = s.querySelector('i');
                    if (index < value) {
                        starIcon.className = 'fas fa-star';
                    } else {
                        starIcon.className = 'far fa-star';
                    }
                });
            });
            
            star.addEventListener('mouseover', function() {
                const value = parseInt(this.getAttribute('data-value'));
                
                stars.forEach((s, index) => {
                    const starIcon = s.querySelector('i');
                    if (index < value) {
                        starIcon.className = 'fas fa-star';
                    } else {
                        starIcon.className = 'far fa-star';
                    }
                });
            });
            
            star.addEventListener('mouseout', function() {
                const currentRating = parseInt(ratingInput.value);
                
                stars.forEach((s, index) => {
                    const starIcon = s.querySelector('i');
                    if (index < currentRating) {
                        starIcon.className = 'fas fa-star';
                    } else {
                        starIcon.className = 'far fa-star';
                    }
                });
            });
        });
        
        let selectedGenres = [];
        
        function toggleGenre(element) {
            const genre = element.textContent;
            
            if (element.classList.contains('active')) {
                element.classList.remove('active');
                selectedGenres = selectedGenres.filter(g => g !== genre);
            } else {
                element.classList.add('active');
                selectedGenres.push(genre);
            }
            
            document.getElementById('genreInput').value = selectedGenres.join(',');
        }
        
        document.addEventListener('DOMContentLoaded', function() {
            ratingInput.value = 0;
        });
    </script>
</body>
</html>