package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BaseDB {
    protected static String driver = "com.mysql.cj.jdbc.Driver";// 定义需要加载的驱动
    protected static String url = "jdbc:mysql://localhost:3306/teamembers";// 定义要使用的数据库资源
    protected static String dbUser = "root";// 定义连接数据库的用户名
    protected static String dbPwd = "shuai123";// 定义连接数据库的密码
    public static Connection conn = null;// 声明与数据库的连接对象

    BaseDB() {
        try {
            if (conn == null) {
                Class.forName(driver);// 加载数据库驱动
                // 按照指定参数，创建与数据库的连接
                conn = DriverManager.getConnection(url, dbUser, dbPwd);
            } else {
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("连接失败:" + e.getMessage());
        }
    }

    /**
     * 成员方法1:创建执行对象,执行查询操作
     *
     * @param sql
     * @return
     */
    public static ResultSet executeQuery(String sql) {
        if (sql != null) {
            if (conn == null) {
                new BaseDB();// 加载驱动，并创建与数据库的连接对象
            }
            try {
                return conn.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
                        ResultSet.CONCUR_UPDATABLE).executeQuery(sql);// 创建执行对象，执行查询操作，并返回结果集
            } catch (SQLException e) {
                System.out.println("查询失败！");//调式
                e.printStackTrace();
                return null;
            }
        } else {
            System.out.println("查询语句为空！");//调式
            return null;
        }
    }

    /**
     * 成员方法2：创建执行对象，执行更新操作
     *
     * @param sql
     * @return
     */
    public static int executeUpdate(String sql) {
        if (sql != null) {
            if (conn == null) {
                new BaseDB();// 加载驱动，并创建与数据库的连接对象
            }
            try {
                return conn.createStatement().executeUpdate(sql);// 创建执行对象，执行更新操作，并返回1
            } catch (SQLException e) {
                System.out.println("更新失败！");//调式
                e.printStackTrace();
                return -1;
            }
        } else {
            System.out.println("更新语句为空！");//调式
            return -1;
        }
    }
        /**
         * 成员方法3：关闭与数据库的连接
         */
        public static void close () {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                    return;
                }
            } else {
                return;
            }
        }
    }
