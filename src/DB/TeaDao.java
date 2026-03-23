package DB;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Entity.Tea;

public class TeaDao {
    // 成员方法5：添加
    public static int insertTea(int Tid, String Tname, String Tformula, String Tcup, String Tmoney) {
        int rtn = 0;
        // 修正SQL语句语法，确保字段名用反引号包裹，并处理好值的拼接
        String sql = "insert into tea (`Tid`, `Tname`, `Tformula`, `Tcup`, `Tmoney`) values (" + Tid + ",'" + Tname.trim() + "','" + Tformula + "','" + Tcup + "','" + Tmoney + "')";
        rtn = BaseDB.executeUpdate(sql);
        return rtn;
    }

    // 成员方法4：查询所有用户对象，并返回用户对象列表
    public static List<Tea> selectTeaList() {
        Tea tea = null;
        List<Tea> list = new ArrayList<>();
        String sql = "select * from tea";
        ResultSet rs = BaseDB.executeQuery(sql);
        try {
            while (rs.next()) {
                tea = new Tea();
                tea.setTid(rs.getInt("Tid"));
                tea.setTname(rs.getString("Tname"));
                tea.setTformula(rs.getString("Tformula"));
                tea.setTcup(rs.getString("Tcup"));
                tea.setTmoney(rs.getString("Tmoney"));
                list.add(tea);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 成员方法4：按照字符串类型属性值查询条件，获取读者对象列表
    public static List<Tea> selectTeaList(String field, String value) {
        String sql = "select * from tea";
        if (value!= null && value.length() > 0 && field!= null) {
            // 修正SQL语句语法，给字段名加上反引号
            sql = "select * from tea where `" + field + "` like '%" + value + "%'";
        }
        return selectTeaList(sql);
    }

    // 成员方法2：通过sql查询语句，获取读者对象列表
    public static List<Tea> selectTeaList(String sql) {
        List<Tea> list = new ArrayList<>();
        if (sql!= null) {
            Tea tea = null;
            ResultSet rs = BaseDB.executeQuery(sql);
            try {
                while (rs.next()) {
                    tea = new Tea();
                    tea.setTid(rs.getInt("Tid"));
                    tea.setTname(rs.getString("Tname"));
                    tea.setTformula(rs.getString("Tformula"));
                    tea.setTcup(rs.getString("Tcup"));
                    tea.setTmoney(rs.getString("Tmoney"));
                    list.add(tea);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    // 成员方法7：修改指定奶茶价格（这里有两个updateTea方法，可根据实际需求考虑是否保留或合并等，目前先按原逻辑优化）
    public static int updateTea(String Tname, String Tformula, String Tcup, String Tmoney, String Tid) {
        if (Tname!= null && Tid!= null) {
            // 修正SQL语句语法，正确设置要更新的字段和对应的值，给字段名加反引号
            String sql = "update tea set `Tmoney`='" + Tmoney + "' where `Tid`='" + Tid + "'";
            return BaseDB.executeUpdate(sql);
        } else {
            return -1;
        }
    }

    public static int updateTea(int Tid, Tea tea, String Tname, String Tformula, String Tcup, String Tmoney) {
        if (Tid > 0) {
            // 修正SQL语句语法，正确设置要更新的字段和对应的值，给字段名加反引号
            String sql = "update tea set `Tname`='" + tea.getTname() + "', `Tformula`='" + tea.getTformula() + "', `Tcup`='" + tea.getTcup() + "', `Tmoney`='" + tea.getTmoney() + "' where `Tid`='" + Tid + "'";
            return BaseDB.executeUpdate(sql);
        } else {
            return -1;
        }
    }

    // 成员方法8：删除指定用户
    public static int deleteTeaById(int Tid) {
        // 修正SQL语句语法，给字段名加反引号
        String sql = "delete from tea where `Tid`=" + Tid;
        return BaseDB.executeUpdate(sql);
    }

    public static Tea getTeaById(int Tid) {
        Tea tea = null;
        String sql = "select * from tea where `Tid`=" + Tid;
        ResultSet rs = BaseDB.executeQuery(sql);
        try {
            // 处理查询结果
            if (rs.next()) {
                tea = new Tea();
                tea.setTid(rs.getInt("Tid"));
                tea.setTname(rs.getString("Tname"));
                tea.setTformula(rs.getString("Tformula"));
                tea.setTcup(rs.getString("Tcup"));
                tea.setTmoney(rs.getString("Tmoney"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tea;
    }
}