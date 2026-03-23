package servlet;

import bean.Anime;
import dao.AnimeDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/guest/*")
public class GuestServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private AnimeDao animeDao;

    @Override
    public void init() {
        animeDao = new AnimeDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        if (session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getPathInfo();
        if (action == null || "/home".equals(action)) {
            List<Anime> animeList = animeDao.getAllAnime();
            List<Anime> topAnimeList = animeDao.getTopRatedAnime(5);
            
            int animeCount = animeDao.getAnimeCount();
            int recentAnimeCount = animeDao.getRecentAnimeCount();
            double avgRating = animeDao.getAverageRating();
            
            request.setAttribute("animeList", animeList);
            request.setAttribute("topAnimeList", topAnimeList);
            request.setAttribute("animeCount", animeCount);
            request.setAttribute("recentAnimeCount", recentAnimeCount);
            request.setAttribute("avgRating", avgRating);
            
            request.getRequestDispatcher("/jsp/guest/home.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}