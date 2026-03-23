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

@WebServlet("/admin/addUser")
public class AddUserServlet extends HttpServlet {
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
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String email = request.getParameter("email");
        String userRole = request.getParameter("role");
        String status = request.getParameter("status");
        
        if (!password.equals(confirmPassword)) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write("<script>alert('密码不匹配！'); history.back();</script>");
            return;
        }
        
        if (userDao.usernameExists(username)) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write("<script>alert('用户名已存在！'); history.back();</script>");
            return;
        }
        
        if (email != null && !email.isEmpty() && userDao.emailExists(email)) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write("<script>alert('邮箱已存在！'); history.back();</script>");
            return;
        }
        
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email != null ? email : "");
        user.setRole(userRole);
        user.setStatus(status != null ? status : "active");
        
        if (userDao.addUser(user)) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write("<script>alert('用户添加成功！'); window.location.href='" + 
                request.getContextPath() + "/admin/users" + "';</script>");
        } else {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write("<script>alert('添加失败！'); history.back();</script>");
        }
    }
}