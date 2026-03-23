package Form;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import DB.OrderDao;

public class AddOrderForm extends PublicJFrame {
    // 成员变量
    private JTextField tf_order; // 定义订单名文本框（原饮品名文本框修改后对应的）
    private JTextField pf_Order_shop;
    private JTextField pf_Order_money;
    private JTextField pf_quantity;  // 新增购买数量文本框
    private JButton bt_save; // 定义保存按钮
    private JButton bt_close; // 定义关闭按钮

    AddOrderForm() {
        // 第1步：设置“新增订单”界面
        setTitle("--新增订单--");
        setSize(1520, 1040);
        setResizable(false);
        setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);

        // 第2步：在框架的内容面板上，创建、设置各个组件
        JLabel lb_order_name = new JLabel("请输入订单名:");
        lb_order_name.setBounds(new Rectangle(200, 100, 200, 50));
        add(lb_order_name);

        tf_order = new JTextField();
        tf_order.setBounds(new Rectangle(420, 100, 300, 50));
        add(tf_order);

        JLabel lb_Order_shop = new JLabel("请输入门店:");
        lb_Order_shop.setBounds(new Rectangle(200, 150, 150, 50));
        add(lb_Order_shop);

        pf_Order_shop = new JTextField();
        pf_Order_shop.setBounds(new Rectangle(360, 150, 360, 50));
        add(pf_Order_shop);


        JLabel lb_Order_money = new JLabel("请输入单价:");  // 修改标签为输入单价
        lb_Order_money.setBounds(new Rectangle(200, 200, 150, 50));  // 调整位置
        add(lb_Order_money);

        pf_Order_money = new JTextField();
        pf_Order_money.setBounds(new Rectangle(360, 200, 100, 50));  // 调整位置
        add(pf_Order_money);

        JLabel lb_quantity = new JLabel("请输入购买数量:");  // 新增数量标签
        lb_quantity.setBounds(new Rectangle(200, 250, 150, 50));
        add(lb_quantity);

        pf_quantity = new JTextField();
        pf_quantity.setBounds(new Rectangle(360, 250, 100, 50));
        add(pf_quantity);

        bt_save = new JButton("保存");
        bt_save.setBounds(new Rectangle(770, 350, 160, 50));
        // 为按钮组件添加单击事件监听器
        bt_save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                save_actionPerformed();
            }
        });
        add(bt_save);

        bt_close = new JButton("关闭");
        bt_close.setBounds(new Rectangle(980, 350, 160, 50));
        // 为“关闭”按钮添加单击事件监听器
        bt_close.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 释放“登录界面”占用的屏幕资源，即关闭“登录界面”
                dispose();
            }
        });
        add(bt_close);
    }

    // 提取验证输入框是否为空的方法，修改以验证数量输入框
    private boolean validateInputFields() {
        String in_order_name = tf_order.getText().trim();
        String in_Order_shop = pf_Order_shop.getText().trim();
        String in_Order_money = pf_Order_money.getText().trim();
        String in_quantity = pf_quantity.getText().trim();

        if (in_order_name.isEmpty() || in_Order_shop.isEmpty() || in_Order_money.isEmpty() || in_quantity.isEmpty()) {
            JOptionPane.showMessageDialog(this, "信息不允许为空！");
            if (in_order_name.isEmpty()) {
                tf_order.requestFocus();
            } else if (in_Order_shop.isEmpty()) {
                pf_Order_shop.requestFocus();
            } else if (in_Order_money.isEmpty()) {
                pf_Order_money.requestFocus();
            } else {
                pf_quantity.requestFocus();
            }
            return false;
        }
        return true;
    }

    // “保存”按钮的事件响应方法，修改以传递数量参数进行订单插入
    void save_actionPerformed() {
        if (!validateInputFields()) {
            return;
        }
        String in_order_name = tf_order.getText().trim();
        String in_Order_shop = pf_Order_shop.getText().trim();
        double in_Order_money = Double.parseDouble(pf_Order_money.getText().trim());  // 解析为数值类型
        int in_quantity = Integer.parseInt(pf_quantity.getText().trim());  // 解析数量为整数

        int i = OrderDao.insertOrder(in_order_name, in_Order_shop, in_Order_money, in_quantity);
        // 判断修改操作是否成功？成功：显示成功消息，并关闭界面
        if (i == 1) {
            JOptionPane.showMessageDialog(null, "添加订单成功!");
            // dispose();//关闭界面
        } else {
            // 不存在，显示修改密码失败消息
            JOptionPane.showMessageDialog(null, "添加订单失败!");
        }
    }
}