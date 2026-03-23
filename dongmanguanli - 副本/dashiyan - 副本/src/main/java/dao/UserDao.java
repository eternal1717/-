package dao;

import bean.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
    
    public User authenticate(String username, String password) {
        User user = null;
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    user = extractUserFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }
    
    public boolean registerUser(User user) {
        if (usernameExists(user.getUsername())) {
            return false;
        }
        
        String sql = "INSERT INTO users (username, password, role, email, status) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getRole());
            pstmt.setString(4, user.getEmail());
            pstmt.setString(5, user.getStatus() != null ? user.getStatus() : "active");
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean addUser(User user) {
        if (usernameExists(user.getUsername())) {
            return false;
        }
        
        String sql = "INSERT INTO users (username, password, role, email, status) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getRole());
            pstmt.setString(4, user.getEmail());
            pstmt.setString(5, user.getStatus() != null ? user.getStatus() : "active");
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY created_at DESC";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                users.add(extractUserFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }
    
    public User getUserById(int id) {
        User user = null;
        String sql = "SELECT * FROM users WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    user = extractUserFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }
    
    public boolean updateUser(User user) {
        String sql = "UPDATE users SET username = ?, role = ?, email = ?, status = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getRole());
            pstmt.setString(3, user.getEmail());
            pstmt.setString(4, user.getStatus());
            pstmt.setInt(5, user.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean usernameExists(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean emailExists(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public int getUserCount() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM users";
        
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
    
    public int getUserCountByRole(String role) {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM users WHERE role = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, role);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    count = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }
    
    public boolean updateLastLogin(int userId) {
        String sql = "UPDATE users SET last_login = NOW() WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private User extractUserFromResultSet(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setRole(rs.getString("role"));
        user.setEmail(rs.getString("email"));
        user.setStatus(rs.getString("status"));
        user.setCreatedAt(rs.getTimestamp("created_at"));
        user.setLastLogin(rs.getTimestamp("last_login"));
        return user;
    }
    
 // 在现有UserDao类中添加以下方法：

 // 获取用户总数
 public int getTotalUserCount() {
     int count = 0;
     String sql = "SELECT COUNT(*) as total FROM users";
     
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

 // 获取活跃用户数
 public int getActiveUserCount() {
     int count = 0;
     String sql = "SELECT COUNT(*) as active_count FROM users WHERE status = 'active'";
     
     try (Connection conn = DBConnection.getConnection();
          Statement stmt = conn.createStatement();
          ResultSet rs = stmt.executeQuery(sql)) {
         
         if (rs.next()) {
             count = rs.getInt("active_count");
         }
     } catch (SQLException e) {
         e.printStackTrace();
     }
     return count;
 }

 // 分页查询用户
 public List<User> getUsersByPage(int page, int pageSize) {
     List<User> users = new ArrayList<>();
     String sql = "SELECT * FROM users ORDER BY created_at DESC LIMIT ? OFFSET ?";
     
     try (Connection conn = DBConnection.getConnection();
          PreparedStatement pstmt = conn.prepareStatement(sql)) {
         
         int offset = (page - 1) * pageSize;
         pstmt.setInt(1, pageSize);
         pstmt.setInt(2, offset);
         
         try (ResultSet rs = pstmt.executeQuery()) {
             while (rs.next()) {
                 users.add(extractUserFromResultSet(rs));
             }
         }
     } catch (SQLException e) {
         e.printStackTrace();
     }
     return users;
 }

 // 搜索用户（支持分页）
 public List<User> searchUsers(String keyword, int page, int pageSize) {
     List<User> users = new ArrayList<>();
     String sql = "SELECT * FROM users WHERE username LIKE ? OR email LIKE ? ORDER BY created_at DESC LIMIT ? OFFSET ?";
     
     try (Connection conn = DBConnection.getConnection();
          PreparedStatement pstmt = conn.prepareStatement(sql)) {
         
         int offset = (page - 1) * pageSize;
         String likeKeyword = "%" + keyword + "%";
         pstmt.setString(1, likeKeyword);
         pstmt.setString(2, likeKeyword);
         pstmt.setInt(3, pageSize);
         pstmt.setInt(4, offset);
         
         try (ResultSet rs = pstmt.executeQuery()) {
             while (rs.next()) {
                 users.add(extractUserFromResultSet(rs));
             }
         }
     } catch (SQLException e) {
         e.printStackTrace();
     }
     return users;
 }

 // 获取搜索结果总数
 public int getSearchUserCount(String keyword) {
     int count = 0;
     String sql = "SELECT COUNT(*) as total FROM users WHERE username LIKE ? OR email LIKE ?";
     
     try (Connection conn = DBConnection.getConnection();
          PreparedStatement pstmt = conn.prepareStatement(sql)) {
         
         String likeKeyword = "%" + keyword + "%";
         pstmt.setString(1, likeKeyword);
         pstmt.setString(2, likeKeyword);
         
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
//更新用户个人资料（不包含密码）
public boolean updateUserProfile(User user) {
  String sql = "UPDATE users SET username = ?, email = ? WHERE id = ?";
  
  try (Connection conn = DBConnection.getConnection();
       PreparedStatement pstmt = conn.prepareStatement(sql)) {
      
      pstmt.setString(1, user.getUsername());
      pstmt.setString(2, user.getEmail());
      pstmt.setInt(3, user.getId());
      
      return pstmt.executeUpdate() > 0;
  } catch (SQLException e) {
      e.printStackTrace();
      return false;
  }
}

//修改用户密码
public boolean changePassword(int userId, String newPassword) {
  String sql = "UPDATE users SET password = ? WHERE id = ?";
  
  try (Connection conn = DBConnection.getConnection();
       PreparedStatement pstmt = conn.prepareStatement(sql)) {
      
      pstmt.setString(1, newPassword);
      pstmt.setInt(2, userId);
      
      return pstmt.executeUpdate() > 0;
  } catch (SQLException e) {
      e.printStackTrace();
      return false;
  }
}
}