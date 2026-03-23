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

@WebServlet("/admin/updateUser")
public class UpdateUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDao userDao;
    
    @Override
    public void init() {
        userDao = new UserDao();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        String role = (String) session.getAttribute("role");
        
        if (!"admin".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String username = request.getParameter("username");
            String email = request.getParameter("email");
            String userRole = request.getParameter("role");
            String status = request.getParameter("status");
            
            User existingUser = userDao.getUserById(id);
            if (!existingUser.getUsername().equals(username) && userDao.usernameExists(username)) {
                response.setContentType("text/html;charset=UTF-8");
                response.getWriter().write("<script>alert('用户名已存在！'); history.back();</script>");
                return;
            }
            
            User user = new User();
            user.setId(id);
            user.setUsername(username);
            user.setEmail(email);
            user.setRole(userRole);
            user.setStatus(status);
            
            if (userDao.updateUser(user)) {
                response.setContentType("text/html;charset=UTF-8");
                response.getWriter().write("<script>alert('用户更新成功！'); window.location.href='" + 
                    request.getContextPath() + "/admin/users" + "';</script>");
            } else {
                response.setContentType("text/html;charset=UTF-8");
                response.getWriter().write("<script>alert('更新失败！'); history.back();</script>");
            }
        } catch (NumberFormatException e) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write("<script>alert('参数错误！'); history.back();</script>");
        }
    }
}