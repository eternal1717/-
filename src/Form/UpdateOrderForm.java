package Form;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import DB.OrderDao;
import Entity.Order;

public class UpdateOrderForm extends PublicJFrame {
    // 成员变量，规范命名使其表意更清晰
    private JTextField textFieldOrderName; // 订单名文本框
    private JTextField textFieldOrderOshop; // 订单门店文本框
    private JTextField textFieldMoney; // 单价文本框
    private JTextField textFieldQuantity; // 购买数量文本框
    private JButton buttonSave; // 保存按钮
    private JButton buttonClose; // 关闭按钮

    UpdateOrderForm(int orderId) {
        setTitle("--修改订单信息--");
        setSize(760, 520);
        setResizable(false);
        setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);

        // 在框架的内容面板上，创建、设置各个组件

        // 订单名标签及文本框
        JLabel labelOrderName = new JLabel("修改订单名:");
        labelOrderName.setBounds(new Rectangle(100, 50, 100, 25));
        add(labelOrderName);

        textFieldOrderName = new JTextField();
        textFieldOrderName.setBounds(new Rectangle(200, 50, 200, 25));
        add(textFieldOrderName);

        // 订单门店标签及文本框
        JLabel labelOshop = new JLabel("订单门店:");
        labelOshop.setBounds(new Rectangle(100, 90, 100, 25));
        add(labelOshop);

        textFieldOrderOshop = new JTextField();
        textFieldOrderOshop.setBounds(new Rectangle(200, 90, 200, 25));
        add(textFieldOrderOshop);

        // 单价标签及文本框
        JLabel labelPrice = new JLabel("单价:");
        labelPrice.setBounds(new Rectangle(100, 130, 100, 25));
        add(labelPrice);

        textFieldMoney = new JTextField();
        textFieldMoney.setBounds(new Rectangle(200, 130, 200, 25));
        add(textFieldMoney);

        // 购买数量标签及文本框
        JLabel labelQuantity = new JLabel("购买数量:");
        labelQuantity.setBounds(new Rectangle(100, 170, 100, 25));
        add(labelQuantity);

        textFieldQuantity = new JTextField();
        textFieldQuantity.setBounds(new Rectangle(200, 170, 200, 25));
        add(textFieldQuantity);

        // 保存按钮
        buttonSave = new JButton("保存");
        buttonSave.setBounds(new Rectangle(150, 210, 100, 25));
        buttonSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveActionPerformed(orderId);
            }
        });
        add(buttonSave);

        // 关闭按钮
        buttonClose = new JButton("关闭");
        buttonClose.setBounds(new Rectangle(300, 210, 100, 25));
        buttonClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 释放相关界面占用的屏幕资源等操作（假设这里的全局变量使用合理）
                dispose();
                // 恢复其他相关界面的可用状态等操作（假设这里有对应的全局变量来控制相关界面的显示和可用状态）
                if (GlobalVar.tempOrderSearch!= null) {
                    GlobalVar.tempOrderSearch.setEnabled(true);
                    GlobalVar.tempOrderSearch.setVisible(true);
                }
            }
        });
        add(buttonClose);

        // 从数据库获取对应订单信息并填充到文本框中（添加异常处理）
        Order order = OrderDao.getOrderById(orderId);
        if (order!= null) {
            textFieldOrderName.setText(order.getOname());
            textFieldOrderOshop.setText(order.getOshop());
            textFieldMoney.setText(String.valueOf(order.getOmoney()));
            textFieldQuantity.setText(String.valueOf(order.getQuantity()));
        } else {
            JOptionPane.showMessageDialog(this, "无法获取要修改的订单信息，请检查输入或联系管理员！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }

    // “保存”按钮的事件响应方法（优化异常处理和逻辑判断）
    private void saveActionPerformed(int orderId) {
        try {
            Order order = new Order();
            String orderName = textFieldOrderName.getText().trim();
            if (orderName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "订单名不能为空，请检查输入！", "错误提示", JOptionPane.ERROR_MESSAGE);
                return;
            }
            order.setOname(orderName);

            String orderOshop = textFieldOrderOshop.getText().trim();
            if (orderOshop.isEmpty()) {
                JOptionPane.showMessageDialog(this, "订单门店不能为空，请检查输入！", "错误提示", JOptionPane.ERROR_MESSAGE);
                return;
            }
            order.setOshop(orderOshop);

            double orderMoney;
            try {
                orderMoney = Double.parseDouble(textFieldMoney.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "单价必须为数字，请检查输入！", "错误提示", JOptionPane.ERROR_MESSAGE);
                return;
            }
            order.setOmoney(orderMoney);

            int orderQuantity;
            try {
                orderQuantity = Integer.parseInt(textFieldQuantity.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "购买数量必须为整数，请检查输入！", "错误提示", JOptionPane.ERROR_MESSAGE);
                return;
            }
            order.setQuantity(orderQuantity);

            int updateResult = OrderDao.updateOrder(orderId, order, orderName, orderOshop, orderMoney, orderQuantity);
            if (updateResult > 0) {
                JOptionPane.showMessageDialog(this, "修改订单信息成功！", "成功提示", JOptionPane.INFORMATION_MESSAGE);
                dispose();
                if (GlobalVar.tempOrderSearch!= null) {
                    GlobalVar.tempOrderSearch.setEnabled(true);
                    GlobalVar.tempOrderSearch.setVisible(true);
                }
            } else {
                JOptionPane.showMessageDialog(this, "修改订单信息失败，请检查输入内容是否符合要求或联系管理员！", "失败提示", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            System.err.println("保存修改信息时出现异常: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "保存修改时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }
}