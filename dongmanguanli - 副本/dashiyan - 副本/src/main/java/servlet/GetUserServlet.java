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
import java.io.PrintWriter;

// 修复所有 Servlet 包引用，适配 Tomcat 11
@WebServlet("/getUser")
public class GetUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDao userDao;

    @Override
    public void init() {
        userDao = new UserDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        // 权限校验
        HttpSession session = request.getSession();
        String role = (String) session.getAttribute("role");
        if (!"admin".equals(role)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        try {
            // 获取用户ID并查询
            int userId = Integer.parseInt(request.getParameter("id"));
            User user = userDao.getUserById(userId);

            if (user != null) {
                user.setPassword(null); // 隐藏密码
                // 手动构建JSON（避免Gson依赖）
                PrintWriter out = response.getWriter();
                out.print("{" +
                        "\"id\":" + user.getId() + "," +
                        "\"username\":\"" + escapeJson(user.getUsername()) + "\"," +
                        "\"role\":\"" + escapeJson(user.getRole()) + "\"," +
                        "\"email\":\"" + escapeJson(user.getEmail()) + "\"," +
                        "\"status\":\"" + escapeJson(user.getStatus()) + "\"," +
                        "\"createdAt\":\"" + (user.getCreatedAt() != null ? user.getCreatedAt() : "") + "\"" +
                        "}");
                out.flush();
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    // JSON 字符串转义（避免语法错误）
    private String escapeJson(String value) {
        if (value == null) return "";
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
} 	