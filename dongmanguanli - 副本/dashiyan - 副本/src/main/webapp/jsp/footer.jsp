<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%String contextPath = request.getContextPath();%>
    </div>

    <footer class="footer mt-auto py-4 bg-light">
        <div class="container">
            <div class="row">
                <div class="col-md-4">
                    <h5><i class="fas fa-play-circle text-primary me-2"></i>动漫世界</h5>
                    <p class="text-muted">专业的动漫收藏与管理平台，为您提供最佳的二次元体验。</p>
                </div>
                <div class="col-md-4">
                    <h5>快速链接</h5>
                    <ul class="list-unstyled">
                        <li><a href="#" class="text-decoration-none text-muted">关于我们</a></li>
                        <li><a href="#" class="text-decoration-none text-muted">联系我们</a></li>
                        <li><a href="#" class="text-decoration-none text-muted">隐私政策</a></li>
                    </ul>
                </div>
                <div class="col-md-4">
                    <h5>技术支持</h5>
                    <p class="text-muted">
                        <i class="fas fa-envelope me-2"></i>support@anime.com<br>
                        <i class="fas fa-phone me-2"></i>888-123-4567
                    </p>
                </div>
            </div>
            <hr>
            <div class="text-center text-muted">
                <p>&copy; 2024 动漫管理系统. 版权所有.</p>
            </div>
        </div>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
    <script src="<%= contextPath %>/js/script.js"></script>
</body>
</html>