package DB;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Entity.Order;

public class OrderDao {
    // 成员方法5：添加新订单，修改此处以处理数量和总价
    public static int insertOrder(String Order_name, String Order_shop, double Order_money, int quantity) {
        int rtn = 0;
        double total_money = Order_money * quantity;
        String sql = "insert into orders (Oname, Oshop, Omoney, quantity, total_money) values ('" + Order_name + "','" + Order_shop + "','" + Order_money + "','" + quantity + "','" + total_money + "')";
        rtn = BaseDB.executeUpdate(sql);
        return rtn;
    }

    // 成员方法4：查询所有订单对象，并返回订单对象列表，修改以获取新字段数据
    public static List<Order> selectOrderList() {
        Order order = null;
        List<Order> list = new ArrayList<>();
        String sql = "select * from orders";
        ResultSet rs = BaseDB.executeQuery(sql);
        try {
            while (rs.next()) {
                order = new Order();
                order.setOid(rs.getInt("Oid"));
                order.setOname(rs.getString("Oname"));
                order.setOshop(rs.getString("Oshop"));
                order.setOmoney(rs.getDouble("Omoney"));
                order.setQuantity(rs.getInt("quantity"));
                order.setTotal_money(rs.getDouble("total_money"));
                list.add(order);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 成员方法4：按照字符串类型属性值查询条件，获取订单对象列表，修改以适配新字段（如果查询涉及新字段时）
    public static List<Order> selectOrderList(String field, String value) {
        String sql = "select * from orders";
        if (value!= null && value.length() > 0 && field!= null) {
            sql = "select * from orders where " + field + " like '%" + value + "%'";
        }
        return selectOrderList(sql);
    }

    // 成员方法2：通过sql查询语句，获取订单对象列表，修改以处理新字段数据
    public static List<Order> selectOrderList(String sql) {
        List<Order> list = new ArrayList<>();
        if (sql!= null) {
            Order order = null;
            ResultSet rs = BaseDB.executeQuery(sql);
            try {
                while (rs.next()) {
                    order = new Order();
                    order.setOid(rs.getInt("Oid"));
                    order.setOname(rs.getString("Oname"));
                    order.setOshop(rs.getString("Oshop"));
                    order.setOmoney(rs.getDouble("Omoney"));
                    order.setQuantity(rs.getInt("quantity"));
                    order.setTotal_money(rs.getDouble("total_money"));
                    list.add(order);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    // 成员方法7：修改指定订单相关信息，修改以更新数量和总价相关字段
    public static int updateOrder(int Order_id, Order order, String Order_name, String Order_shop, double Order_money, int quantity) {
        if (Order_id > 0) {
            double total_money = Order_money * quantity;
            String sql = "update orders set Oname = '" + order.getOname() + "', Oshop = '" + order.getOshop() + "', Omoney = '" + Order_money + "', quantity = '" + quantity + "', total_money = '" + total_money + "' where Oid = '" + Order_id + "'";
            return BaseDB.executeUpdate(sql);
        } else {
            return -1;
        }
    }

    // 成员方法8：删除指定订单，无需修改此方法逻辑，除非有额外关联逻辑涉及新字段
    public static int deleteOrderById(int Order_id) {
        String sql = "delete from orders where Oid = " + Order_id;
        return BaseDB.executeUpdate(sql);
    }

    public static Order getOrderById(int Oid) {
        Order order = null;
        String sql = "select * from orders where Oid = " + Oid;
        ResultSet rs = BaseDB.executeQuery(sql);
        try {
            if (rs.next()) {
                order = new Order();
                order.setOid(rs.getInt("Oid"));
                order.setOname(rs.getString("Oname"));
                order.setOshop(rs.getString("Oshop"));
                order.setOmoney(rs.getDouble("Omoney"));
                order.setQuantity(rs.getInt("quantity"));
                order.setTotal_money(rs.getDouble("total_money"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return order;
    }
}