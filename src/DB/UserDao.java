package DB;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Entity.User;

public class UserDao {
    /** 成员方法1：通过用户名和用户密码，获取一个用户对象 */
    public static User getUser(String name, String pass) {
        User user = null;
        if (name != null || pass != null) {
            // 构造按照用户名和密码查询用户的sql查询语句
            String sql = "select * from user where name=" + "'" + name + "' and password="
                    + "'" + pass + "'";
            ResultSet rs = BaseDB.executeQuery(sql);// 执行查询语句，并返回结果集
            try {
                // 处理查询结果
                if (rs.next()) {// 下移结果集指针，判断记录是否存在？
                    user = new User();// 创建用户对象，并保存用户信息
                    user.setId(rs.getInt("id"));
                    user.setName(rs.getString("name"));
                    user.setPassword(rs.getString("password"));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return user;// 返回用户对象
    }

    /** 成员方法5：添加新用户 */
    public static int InsertUser(String name, String pass) {
        int rtn = 0;
        // 构造添加用户的sql更新语句
        //INSERT INTO user(Name,Password) VALUES ('admin','1')
        String sql = "insert into user (name,password) values ('" + name.trim().toString() + "','" + pass+ "')" ;

        rtn =  BaseDB.executeUpdate(sql); // 执行更新语句，并返回整数
        return rtn;

    }

    /** 成员方法4：查询所有用户对象，并返回用户对象列表 */
    public static List<User> selectUserList() {
        User user = null;
        List<User> list = new ArrayList<User>();// 创建一个放置用户对象的列表
        // 构造查询所有用户的sql查询语句
        String sql = "select * from user";
        ResultSet rs = BaseDB.executeQuery(sql);// 执行查询操作，并返回结果集
        try {
            while (rs.next()) {
                // 创建用户对象，并保存用户信息
                user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setPassword(rs.getString("password"));
                list.add(user);// 将这个用户对象，添加到用户列表中
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;// 返回用户对象列表
    }

    /** 成员方法4：按照字符串类型属性值查询条件，获取读者对象列表 */
    public static List<User> selectUserList(String field, String value) {
        String sql = "select * from user";// 构造默认的sql查询语句
        if ((value != null & value.length() > 0) && field != null) {
            // 构造按照字符串读者属性值来查询的sql查询语句，采用模糊查询
            sql = "select * from user where " + field + " like '%" + value + "%'";
        }
        return selectUserList(sql);// 执行查询语句， 返回读者列表
    }

    /** 成员方法2：通过sql查询语句，获取读者对象列表 */
    public static List<User> selectUserList(String sql) {
        List<User> list = new ArrayList<User>(); // 创建一个保存读者对象的列表
        if (sql != null) {
            User user = null;
            ResultSet rs = BaseDB.executeQuery(sql);// 执行查询语句，并返回结果集
            try {
                while (rs.next()) {// 下移结果集指针，判断记录是否存在？
                    user = new User(); // 创建读者对象，保存读者信息
                    user.setId(Integer.parseInt(rs.getString("id")) );
                    user.setName(rs.getString("name"));
                    user.setPassword(rs.getString("password"));

                    list.add(user);// 向读者列表添加读者对象
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return list;// 返回读者列表
    }
    /** 成员方法7：修改指定用户的密码 */
    public static int updatePass(String name, String pass) {
        if (name != null && pass != null) {
            // 构造按照用户名修改用户密码的sql更新语句
            String sql = "update user set Password='" + pass + "' where Name='" + name + "'";
            return BaseDB.executeUpdate(sql); // 执行更新语句，并返回整数

        } else {
            return -1;
        }
    }

    public static int updateUser(int id, User user) {
        if (id > 0 ) {
            // 构造按照用户名修改用户密码的sql更新语句
            String sql = "update user set Password='" + user.getPassword() + "' where id = " + id ;
            return BaseDB.executeUpdate(sql); // 执行更新语句，并返回整数

        } else {
            return -1;
        }
    }

    /** 成员方法8：删除指定用户 */
    public static int deleteUserById(int id) {
        // 构造按读者编号删除读者的SQL更新语句
        String sql = "delete from user  where id=" + id ;
        return BaseDB.executeUpdate(sql);// 执行更新语句
    }

    public static User getUserById(int id) {
        User user = null;

        // 构造按照用户名和密码查询用户的sql查询语句
        String sql = "select * from user where id=" + id ;
        ResultSet rs = BaseDB.executeQuery(sql);// 执行查询语句，并返回结果集
        try {
            // 处理查询结果
            if (rs.next()) {// 下移结果集指针，判断记录是否存在？
                user = new User();// 创建用户对象，并保存用户信息
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setPassword(rs.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;// 返回用户对象
    }


}
