package servlet;

import bean.User;
import dao.UserDao;
import dao.AnimeDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/*")
public class AdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDao userDao;
    private AnimeDao animeDao;
    
    @Override
    public void init() {
        userDao = new UserDao();
        animeDao = new AnimeDao();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        String role = (String) session.getAttribute("role");
        
        if (!"admin".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String action = request.getPathInfo();
        if (action == null) {
            action = "";
        }
        
        switch (action) {
            case "/dashboard":
                showDashboard(request, response);
                break;
            case "/users":
                listUsers(request, response);
                break;
            default:
                showDashboard(request, response);
                break;
        }
    }
    
    private void showDashboard(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // 从数据库获取实时数据
        int totalAnime = animeDao.getTotalAnimeCount();
        int totalUsers = userDao.getTotalUserCount();
        int activeUsers = userDao.getActiveUserCount();
        double avgRating = animeDao.getAverageRating();
        int recentAnime = animeDao.getRecentAnimeCount();
        
        request.setAttribute("totalAnime", totalAnime);
        request.setAttribute("totalUsers", totalUsers);
        request.setAttribute("activeUsers", activeUsers);
        request.setAttribute("avgRating", avgRating);
        request.setAttribute("recentAnime", recentAnime);
        
        request.getRequestDispatcher("/jsp/admin/dashboard.jsp").forward(request, response);
    }
    
    private void listUsers(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // 获取分页参数
        int page = 1;
        int pageSize = 10;
        
        String pageParam = request.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                page = Integer.parseInt(pageParam);
            } catch (NumberFormatException e) {
                page = 1;
            }
        }
        
        // 获取搜索参数
        String search = request.getParameter("search");
        List<User> users;
        int totalUsers;
        
        if (search != null && !search.trim().isEmpty()) {
            users = userDao.searchUsers(search, page, pageSize);
            totalUsers = userDao.getSearchUserCount(search);
            request.setAttribute("search", search);
        } else {
            users = userDao.getUsersByPage(page, pageSize);
            totalUsers = userDao.getTotalUserCount();
        }
        
        int totalPages = (int) Math.ceil((double) totalUsers / pageSize);
        
        request.setAttribute("users", users);
        request.setAttribute("currentPage", page);
        request.setAttribute("pageSize", pageSize);
        request.setAttribute("totalUsers", totalUsers);
        request.setAttribute("totalPages", totalPages);
        request.getRequestDispatcher("/jsp/admin/manageUsers.jsp").forward(request, response);
    }
}