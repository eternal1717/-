package DB;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Entity.Kucun;

public class KucunDao {
    // 成员方法5：添加新库存
    public static int insertKucun(String Kucun_name, String Kucun_count, String Kucun_money) {
        int rtn = 0;
        // 构造添加库存的sql更新语句，注意这里表字段名要和数据库实际一致，修正了一些可能的错误（原代码字段名有不一致情况）
        String sql = "insert into kucun (Kname, Kcount, Kmoney) values ('" + Kucun_name + "','" + Kucun_count + "','" + Kucun_money + "')";
        rtn = BaseDB.executeUpdate(sql);
        return rtn;
    }

    // 成员方法4：查询所有库存对象，并返回库存对象列表
    public static List<Kucun> selectKucunList() {
        Kucun kucun = null;
        List<Kucun> list = new ArrayList<>();
        // 构造查询所有库存的sql查询语句
        String sql = "select * from kucun";
        ResultSet rs = BaseDB.executeQuery(sql);
        try {
            while (rs.next()) {
                kucun = new Kucun();
                kucun.setKid(rs.getInt("Kid"));
                kucun.setKname(rs.getString("Kname"));
                kucun.setKcount(rs.getString("Kcount"));
                kucun.setKmoney(rs.getString("Kmoney"));
                list.add(kucun);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 成员方法4：按照字符串类型属性值查询条件，获取库存对象列表
    public static List<Kucun> selectKucunList(String field, String value) {
        String sql = "select * from kucun";
        if (value!= null && value.length() > 0 && field!= null) {
            sql = "select * from kucun where " + field + " like '%" + value + "%'";
        }
        return selectKucunList(sql);
    }

    // 成员方法2：通过sql查询语句，获取库存对象列表
    public static List<Kucun> selectKucunList(String sql) {
        List<Kucun> list = new ArrayList<>();
        if (sql!= null) {
            Kucun kucun = null;
            ResultSet rs = BaseDB.executeQuery(sql);
            try {
                while (rs.next()) {
                    kucun = new Kucun();
                    kucun.setKid(rs.getInt("Kid"));
                    kucun.setKname(rs.getString("Kname"));
                    kucun.setKcount(rs.getString("Kcount"));
                    kucun.setKmoney(rs.getString("Kmoney"));
                    list.add(kucun);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    // 成员方法7：修改指定库存相关信息（这里假设主要修改价格为例，可按需调整）
    public static int updateKucun(int Kucun_id, Kucun kucun, String Kucun_name, String Kucun_count, String Kucun_money) {
        if (Kucun_id > 0) {
            // 构造按照编号修改库存信息的sql更新语句，修正了SQL语句语法错误（原语句有语法问题）
            String sql = "update kucun set Kname = '" + kucun.getKname() + "', Kcount = '" + kucun.getKcount() + "', Kmoney = '" + kucun.getKmoney() + "' where Kid = '" + Kucun_id + "'";
            return BaseDB.executeUpdate(sql);
        } else {
            return -1;
        }
    }

    // 成员方法8：删除指定库存
    public static int deleteKucunById(int Kucun_id) {
        // 构造按库存编号删除库存的SQL更新语句
        String sql = "delete from kucun where Kid = " + Kucun_id;
        return BaseDB.executeUpdate(sql);
    }

    public static Kucun getKucunById(int Kid) {
        Kucun kucun = null;
        // 构造按照编号查询库存的sql查询语句
        String sql = "select * from kucun where Kid = " + Kid;
        ResultSet rs = BaseDB.executeQuery(sql);
        try {
            // 处理查询结果
            if (rs.next()) {
                kucun = new Kucun();
                kucun.setKid(rs.getInt("Kid"));
                kucun.setKname(rs.getString("Kname"));
                kucun.setKcount(rs.getString("Kcount"));
                kucun.setKmoney(rs.getString("Kmoney"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kucun;
    }
}