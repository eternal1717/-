package servlet;

import bean.Anime;
import dao.AnimeDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.util.List;

@WebServlet("/anime/*")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2, // 2MB
    maxFileSize = 1024 * 1024 * 10,      // 10MB
    maxRequestSize = 1024 * 1024 * 50    // 50MB
)
public class AnimeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private AnimeDao animeDao;
    private static final String UPLOAD_DIR = "uploads";
    
    @Override
    public void init() {
        animeDao = new AnimeDao();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getPathInfo();
        if (action == null) {
            action = "";
        }
        
        switch (action) {
            case "/list":
                listAnime(request, response);
                break;
            case "/detail":
                showAnimeDetail(request, response);
                break;
            case "/search":
                searchAnime(request, response);
                break;
            case "/edit":
                showEditForm(request, response);
                break;
            case "/delete":
                deleteAnime(request, response);
                break;
            default:
                listAnime(request, response);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getPathInfo();
        if (action == null) {
            action = "";
        }
        
        switch (action) {
            case "/add":
                addAnime(request, response);
                break;
            case "/update":
                updateAnime(request, response);
                break;
            default:
                listAnime(request, response);
                break;
        }
    }
    
    // 在现有的AnimeServlet.java中，修改listAnime方法：
    private void listAnime(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 获取分页参数
        int page = 1;
        int pageSize = 12;
        
        String pageParam = request.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                page = Integer.parseInt(pageParam);
                if (page < 1) page = 1;
            } catch (NumberFormatException e) {
                page = 1;
            }
        }
        
        List<Anime> animeList = animeDao.getAnimeByPage(page, pageSize);
        int totalAnime = animeDao.getTotalAnimeCount();
        int totalPages = (int) Math.ceil((double) totalAnime / pageSize);
        
        request.setAttribute("animeList", animeList);
        request.setAttribute("currentPage", page);
        request.setAttribute("pageSize", pageSize);
        request.setAttribute("totalAnime", totalAnime);
        request.setAttribute("totalPages", totalPages);
        
        request.getRequestDispatcher("/jsp/admin/manageAnime.jsp").forward(request, response);
    }
    
    private void showAnimeDetail(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Anime anime = animeDao.getAnimeById(id);
            if (anime != null) {
                request.setAttribute("anime", anime);
                request.getRequestDispatcher("/jsp/guest/animeDetail.jsp").forward(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/guest/home?error=动漫不存在");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/guest/home?error=参数错误");
        }
    }
    
    // 修改searchAnime方法：
    private void searchAnime(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        if (keyword == null || keyword.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/anime/list");
            return;
        }
        
        // 获取分页参数
        int page = 1;
        int pageSize = 12;
        
        String pageParam = request.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                page = Integer.parseInt(pageParam);
                if (page < 1) page = 1;
            } catch (NumberFormatException e) {
                page = 1;
            }
        }
        
        List<Anime> animeList = animeDao.searchAnimeByPage(keyword, page, pageSize);
        int totalAnime = animeDao.getSearchAnimeCount(keyword);
        int totalPages = (int) Math.ceil((double) totalAnime / pageSize);
        
        request.setAttribute("animeList", animeList);
        request.setAttribute("currentPage", page);
        request.setAttribute("pageSize", pageSize);
        request.setAttribute("totalAnime", totalAnime);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("keyword", keyword);
        
        HttpSession session = request.getSession();
        String role = (String) session.getAttribute("role");
        
        if ("admin".equals(role)) {
            request.getRequestDispatcher("/jsp/admin/manageAnime.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("/jsp/guest/home.jsp").forward(request, response);
        }
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Anime anime = animeDao.getAnimeById(id);
            if (anime != null) {
                request.setAttribute("anime", anime);
                request.getRequestDispatcher("/jsp/admin/editAnime.jsp").forward(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard?error=动漫不存在");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard?error=参数错误");
        }
    }
    
    private void deleteAnime(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            if (animeDao.deleteAnime(id)) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard?success=动漫删除成功");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard?error=动漫删除失败");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard?error=参数错误");
        }
    }
    
    private void addAnime(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String title = request.getParameter("title");
        if (title == null || title.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/jsp/admin/addAnime.jsp?error=标题不能为空");
            return;
        }
        
        String imagePath = handleFileUpload(request);
        
        Anime anime = new Anime();
        anime.setTitle(title);
        anime.setDescription(request.getParameter("description"));
        anime.setGenre(request.getParameter("genre"));
        
        try {
            anime.setEpisodes(Integer.parseInt(request.getParameter("episodes")));
        } catch (NumberFormatException e) {
            anime.setEpisodes(1);
        }
        
        try {
            anime.setReleaseYear(Integer.parseInt(request.getParameter("releaseYear")));
        } catch (NumberFormatException e) {
            anime.setReleaseYear(2024);
        }
        
        anime.setDirector(request.getParameter("director"));
        anime.setStudio(request.getParameter("studio"));
        
        try {
            anime.setRating(Double.parseDouble(request.getParameter("rating")));
        } catch (NumberFormatException e) {
            anime.setRating(0.0);
        }
        
        anime.setImagePath(imagePath);
        
        if (animeDao.addAnime(anime)) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard?success=动漫添加成功");
        } else {
            response.sendRedirect(request.getContextPath() + "/jsp/admin/addAnime.jsp?error=添加失败");
        }
    }
    
    private void updateAnime(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Anime existingAnime = animeDao.getAnimeById(id);
            
            if (existingAnime == null) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard?error=动漫不存在");
                return;
            }
            
            String imagePath = handleFileUpload(request);
            if (imagePath == null) {
                imagePath = existingAnime.getImagePath();
            }
            
            Anime anime = new Anime();
            anime.setId(id);
            anime.setTitle(request.getParameter("title"));
            anime.setDescription(request.getParameter("description"));
            anime.setGenre(request.getParameter("genre"));
            
            try {
                anime.setEpisodes(Integer.parseInt(request.getParameter("episodes")));
            } catch (NumberFormatException e) {
                anime.setEpisodes(existingAnime.getEpisodes());
            }
            
            try {
                anime.setReleaseYear(Integer.parseInt(request.getParameter("releaseYear")));
            } catch (NumberFormatException e) {
                anime.setReleaseYear(existingAnime.getReleaseYear());
            }
            
            anime.setDirector(request.getParameter("director"));
            anime.setStudio(request.getParameter("studio"));
            
            try {
                anime.setRating(Double.parseDouble(request.getParameter("rating")));
            } catch (NumberFormatException e) {
                anime.setRating(existingAnime.getRating());
            }
            
            anime.setImagePath(imagePath);
            
            if (animeDao.updateAnime(anime)) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard?success=动漫更新成功");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard?error=更新失败");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard?error=参数错误");
        }
    }
    
    private String handleFileUpload(HttpServletRequest request) throws IOException, ServletException {
        Part filePart = request.getPart("image");
        if (filePart == null || filePart.getSize() == 0) {
            return null;
        }
        
        String uploadPath = getServletContext().getRealPath("") + File.separator + "images" + File.separator + UPLOAD_DIR;
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        
        String fileName = System.currentTimeMillis() + "_" + getFileName(filePart);
        String filePath = uploadPath + File.separator + fileName;
        
        filePart.write(filePath);
        
        return "images/" + UPLOAD_DIR + "/" + fileName;
    }
    
    private String getFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        String[] tokens = contentDisp.split(";");
        for (String token : tokens) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf("=") + 2, token.length() - 1);
            }
        }
        return "unknown.jpg";
    }
}	