package Entity;

import java.util.List;

public class Order {
    private int Oid; // 表示库存编号
    private String Oname;
    private String Oshop;
    private double Omoney;  // 单价，修改类型为更合适的数值类型（比如这里用double表示价格）
    private int quantity;  // 新增购买数量属性
    private double total_money;  // 新增总价属性

    public int getOid() {
        return Oid;
    }

    public void setOid(int Oid) {
        this.Oid = Oid;
    }

    public String getOname() {
        return Oname;
    }

    public void setOname(String Oname) {
        this.Oname = Oname;
    }

    public String getOshop() {
        return Oshop;
    }

    public void setOshop(String Oshop) {
        this.Oshop = Oshop;
    }

    public double getOmoney() {
        return Omoney;
    }

    public void setOmoney(double Omoney) {
        this.Omoney = Omoney;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        // 根据单价和数量实时计算总价
        this.total_money = Omoney * quantity;
    }

    public double getTotal_money() {
        return total_money;
    }

    public void setTotal_money(double total_money) {
        this.total_money = total_money;
    }

    // 添加一个静态方法用于计算所有订单的总金额
    public static double calculateTotalRevenue(List<Order> orderList) {
        double totalRevenue = 0;
        for (Order order : orderList) {
            totalRevenue += order.getTotal_money();
        }
        return totalRevenue;
    }
}