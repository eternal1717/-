package servlet;

import bean.User;
import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/user/profile")
public class UserProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDao userDao;
    
    @Override
    public void init() {
        userDao = new UserDao();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        // 从数据库获取最新用户信息
        User currentUser = userDao.getUserById(user.getId());
        request.setAttribute("user", currentUser);
        request.getRequestDispatcher("/jsp/user/profile.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("user");
        
        if (currentUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String action = request.getParameter("action");
        
        if ("updateProfile".equals(action)) {
            updateProfile(request, response, currentUser);
        } else if ("changePassword".equals(action)) {
            changePassword(request, response, currentUser);
        }
    }
    
    private void updateProfile(HttpServletRequest request, HttpServletResponse response, User currentUser) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        
        // 检查用户名是否已存在（排除当前用户）
        if (!currentUser.getUsername().equals(username) && userDao.usernameExists(username)) {
            request.setAttribute("errorMessage", "用户名已存在");
            request.getRequestDispatcher("/jsp/user/profile.jsp").forward(request, response);
            return;
        }
        
        // 检查邮箱是否已存在（排除当前用户）
        if (email != null && !email.isEmpty() && !email.equals(currentUser.getEmail()) 
                && userDao.emailExists(email)) {
            request.setAttribute("errorMessage", "邮箱已存在");
            request.getRequestDispatcher("/jsp/user/profile.jsp").forward(request, response);
            return;
        }
        
        currentUser.setUsername(username);
        currentUser.setEmail(email);
        
        if (userDao.updateUserProfile(currentUser)) {
            // 更新session中的用户信息
            request.getSession().setAttribute("user", currentUser);
            request.getSession().setAttribute("username", currentUser.getUsername());
            
            request.setAttribute("successMessage", "个人信息更新成功");
            request.getRequestDispatcher("/jsp/user/profile.jsp").forward(request, response);
        } else {
            request.setAttribute("errorMessage", "更新失败，请稍后重试");
            request.getRequestDispatcher("/jsp/user/profile.jsp").forward(request, response);
        }
    }
    
    private void changePassword(HttpServletRequest request, HttpServletResponse response, User currentUser) 
            throws ServletException, IOException {
        
        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");
        
        // 验证当前密码
        if (!currentUser.getPassword().equals(currentPassword)) {
            request.setAttribute("errorMessage", "当前密码错误");
            request.getRequestDispatcher("/jsp/user/profile.jsp").forward(request, response);
            return;
        }
        
        // 验证新密码和确认密码
        if (!newPassword.equals(confirmPassword)) {
            request.setAttribute("errorMessage", "新密码和确认密码不一致");
            request.getRequestDispatcher("/jsp/user/profile.jsp").forward(request, response);
            return;
        }
        
        // 更新密码
        if (userDao.changePassword(currentUser.getId(), newPassword)) {
            // 更新session中的用户密码
            currentUser.setPassword(newPassword);
            request.getSession().setAttribute("user", currentUser);
            
            request.setAttribute("successMessage", "密码修改成功");
            request.getRequestDispatcher("/jsp/user/profile.jsp").forward(request, response);
        } else {
            request.setAttribute("errorMessage", "密码修改失败");
            request.getRequestDispatcher("/jsp/user/profile.jsp").forward(request, response);
        }
    }
}