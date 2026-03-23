package dao;

import bean.Anime;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimeDao {
    
    public List<Anime> getAllAnime() {
        List<Anime> animeList = new ArrayList<>();
        String sql = "SELECT * FROM anime ORDER BY rating DESC";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                animeList.add(extractAnimeFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return animeList;
    }
    
    public Anime getAnimeById(int id) {
        Anime anime = null;
        String sql = "SELECT * FROM anime WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    anime = extractAnimeFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return anime;
    }
    
    public boolean addAnime(Anime anime) {
        String sql = "INSERT INTO anime (title, description, genre, episodes, release_year, director, studio, rating, image_path) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            setAnimeParameters(pstmt, anime);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateAnime(Anime anime) {
        String sql = "UPDATE anime SET title = ?, description = ?, genre = ?, episodes = ?, " +
                    "release_year = ?, director = ?, studio = ?, rating = ?, image_path = ? " +
                    "WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            setAnimeParameters(pstmt, anime);
            pstmt.setInt(10, anime.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteAnime(int id) {
        String sql = "DELETE FROM anime WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Anime> searchAnime(String keyword) {
        List<Anime> animeList = new ArrayList<>();
        String sql = "SELECT * FROM anime WHERE title LIKE ? OR description LIKE ? OR genre LIKE ? " +
                    "OR director LIKE ? OR studio LIKE ? ORDER BY rating DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String likeKeyword = "%" + keyword + "%";
            pstmt.setString(1, likeKeyword);
            pstmt.setString(2, likeKeyword);
            pstmt.setString(3, likeKeyword);
            pstmt.setString(4, likeKeyword);
            pstmt.setString(5, likeKeyword);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    animeList.add(extractAnimeFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return animeList;
    }
    
    public List<Anime> getTopRatedAnime(int limit) {
        List<Anime> animeList = new ArrayList<>();
        String sql = "SELECT * FROM anime ORDER BY rating DESC LIMIT ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, limit);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    animeList.add(extractAnimeFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return animeList;
    }
    
    public int getAnimeCount() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM anime";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }
    
    private Anime extractAnimeFromResultSet(ResultSet rs) throws SQLException {
        Anime anime = new Anime();
        anime.setId(rs.getInt("id"));
        anime.setTitle(rs.getString("title"));
        anime.setDescription(rs.getString("description"));
        anime.setGenre(rs.getString("genre"));
        anime.setEpisodes(rs.getInt("episodes"));
        anime.setReleaseYear(rs.getInt("release_year"));
        anime.setDirector(rs.getString("director"));
        anime.setStudio(rs.getString("studio"));
        anime.setRating(rs.getDouble("rating"));
        anime.setImagePath(rs.getString("image_path"));
        anime.setCreatedAt(rs.getTimestamp("created_at"));
        anime.setUpdatedAt(rs.getTimestamp("updated_at"));
        return anime;
    }
    
    private void setAnimeParameters(PreparedStatement pstmt, Anime anime) throws SQLException {
        pstmt.setString(1, anime.getTitle());
        pstmt.setString(2, anime.getDescription());
        pstmt.setString(3, anime.getGenre());
        pstmt.setInt(4, anime.getEpisodes());
        pstmt.setInt(5, anime.getReleaseYear());
        pstmt.setString(6, anime.getDirector());
        pstmt.setString(7, anime.getStudio());
        pstmt.setDouble(8, anime.getRating());
        pstmt.setString(9, anime.getImagePath());
    }
    
    // 以下是修改后的方法（保留这些，删除旧的重名方法）
    
    // 获取动漫总数
    public int getTotalAnimeCount() {
        int count = 0;
        String sql = "SELECT COUNT(*) as total FROM anime";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                count = rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }

    // 获取最近30天新增动漫数
    public int getRecentAnimeCount() {
        int count = 0;
        String sql = "SELECT COUNT(*) as recent_count FROM anime WHERE created_at >= DATE_SUB(NOW(), INTERVAL 30 DAY)";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                count = rs.getInt("recent_count");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }

    // 获取平均评分
    public double getAverageRating() {
        double avg = 0.0;
        String sql = "SELECT AVG(rating) as avg_rating FROM anime WHERE rating > 0";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                avg = rs.getDouble("avg_rating");
                if (rs.wasNull()) {
                    avg = 0.0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return avg;
    }

    // 分页查询动漫
    public List<Anime> getAnimeByPage(int page, int pageSize) {
        List<Anime> animeList = new ArrayList<>();
        String sql = "SELECT * FROM anime ORDER BY rating DESC LIMIT ? OFFSET ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            int offset = (page - 1) * pageSize;
            pstmt.setInt(1, pageSize);
            pstmt.setInt(2, offset);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    animeList.add(extractAnimeFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return animeList;
    }

    // 搜索动漫（支持分页）
    public List<Anime> searchAnimeByPage(String keyword, int page, int pageSize) {
        List<Anime> animeList = new ArrayList<>();
        String sql = "SELECT * FROM anime WHERE title LIKE ? OR description LIKE ? OR genre LIKE ? " +
                    "OR director LIKE ? OR studio LIKE ? ORDER BY rating DESC LIMIT ? OFFSET ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String likeKeyword = "%" + keyword + "%";
            int offset = (page - 1) * pageSize;
            
            pstmt.setString(1, likeKeyword);
            pstmt.setString(2, likeKeyword);
            pstmt.setString(3, likeKeyword);
            pstmt.setString(4, likeKeyword);
            pstmt.setString(5, likeKeyword);
            pstmt.setInt(6, pageSize);
            pstmt.setInt(7, offset);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    animeList.add(extractAnimeFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return animeList;
    }

    // 获取搜索结果总数
    public int getSearchAnimeCount(String keyword) {
        int count = 0;
        String sql = "SELECT COUNT(*) as total FROM anime WHERE title LIKE ? OR description LIKE ? " +
                    "OR genre LIKE ? OR director LIKE ? OR studio LIKE ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String likeKeyword = "%" + keyword + "%";
            pstmt.setString(1, likeKeyword);
            pstmt.setString(2, likeKeyword);
            pstmt.setString(3, likeKeyword);
            pstmt.setString(4, likeKeyword);
            pstmt.setString(5, likeKeyword);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    count = rs.getInt("total");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }
}