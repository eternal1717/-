package servlet;

import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/admin/deleteUser")
public class DeleteUserServlet extends HttpServlet {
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
        String role = (String) session.getAttribute("role");
        
        if (!"admin".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            Integer currentUserId = (Integer) session.getAttribute("userId");
            if (currentUserId != null && currentUserId == id) {
                response.setContentType("text/html;charset=UTF-8");
                response.getWriter().write("<script>alert('不能删除自己！'); history.back();</script>");
                return;
            }
            
            if (userDao.deleteUser(id)) {
                response.setContentType("text/html;charset=UTF-8");
                response.getWriter().write("<script>alert('用户删除成功！'); window.location.href='" + 
                    request.getContextPath() + "/admin/users" + "';</script>");
            } else {
                response.setContentType("text/html;charset=UTF-8");
                response.getWriter().write("<script>alert('删除失败！'); history.back();</script>");
            }
        } catch (NumberFormatException e) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write("<script>alert('参数错误！'); history.back();</script>");
        }
    }
}