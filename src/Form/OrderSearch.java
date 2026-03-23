package Form;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import DB.OrderDao;
import Entity.Order;

// OrderSearch类继承自PublicJFrame（假设PublicJFrame是已定义好的合适父类，用于界面相关基础设置等）
public class OrderSearch extends PublicJFrame {

    // 成员变量
    private JLabel labelQuery; // 查询标签，优化命名使其表意更清晰
    private JTextField textFieldQuery; // 查询条件文本框
    private JComboBox<String> comboBoxQuery; // 查询栏目组合框，明确泛型类型
    private JButton buttonQuery; // 查询按钮
    private JButton buttonDelete; // 删除按钮
    private JButton buttonUpdate; // 修改按钮
    private JButton buttonClose; // 关闭按钮
    private JButton buttonTotalRevenue; // 新增一个按钮用于查看总金额
    private JTable table; // 声明表格

    // 调用方法，获取所有订单列表，并保存
    private List<Order> orderList = OrderDao.selectOrderList();

    // 订单表栏目名称，添加了数量和总价列标题
    private String[] tableHeaders = { "订单号", "订单名", "订单门店", "单价", "数量", "总价" };
    // 订单表栏目名称对应的表字段，确保这里字段名与数据库及相关方法中的一致，去除多余空格等问题
    private String[] fields = { "Oid", "Oname", "Oshop", "Omoney", "quantity", "total_money" };

    // 创建订单表格模型
    private DefaultTableModel model = new DefaultTableModel(new Object[][]{}, tableHeaders);
    private String currentQueryField = "Oid"; // 设置默认当前查询字段
    private String queryValue = ""; // 设置字符串类型查询字段的字段值，优化命名

    // 构造函数，用于初始化订单查询界面
    OrderSearch() {
        // 设置界面标题
        setTitle("--订单查询--");
        // 设置界面可见
        setVisible(true);
        // 设置界面大小
        setSize(1000, 500);
        // 设置界面在屏幕居中显示
        setLocationRelativeTo(null);

        // 创建、设置“查询面板”并添加到界面的北部区域
        JPanel queryPanel = createQueryPanel();
        add(queryPanel, BorderLayout.NORTH);

        // 创建、设置“表格面板”并添加到界面的中部区域
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);
    }

    // 成员方法1：创建“查询面板”方法，该面板包含了各种查询相关的组件及操作按钮等
    private JPanel createQueryPanel() {
        JPanel queryPanel = new JPanel();
        queryPanel.setOpaque(false);
        queryPanel.setLayout(new GridBagLayout());

        // 设置网格布局的列宽，这里定义了各列的宽度权重等信息
        ((GridBagLayout) queryPanel.getLayout()).columnWidths = new int[]{0, 100, 200, 120, 80, 80, 80, 0, 120};
        ((GridBagLayout) queryPanel.getLayout()).columnWeights = new double[]{0.5, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.5, 0.0};

        // 创建并添加查询标签到查询面板，设置其在网格布局中的位置和约束等
        labelQuery = new JLabel("请输入订单编号");
        queryPanel.add(labelQuery, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, GridBagConstraints.EAST, GridBagConstraints.BOTH, new Insets(10, 10, 10, 10), 0, 0));

        // 创建查询条件文本框，设置其可获取焦点，并添加回车事件监听器
        textFieldQuery = new JTextField();
        textFieldQuery.requestFocus();
        textFieldQuery.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (e.getKeyChar() == '\n') {
                    queryActionPerformed(); // 按下回车键时调用查询按钮的事件响应方法
                }
            }
        });
        queryPanel.add(textFieldQuery, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        // 创建查询栏目组合框，添加栏目选择改变的事件监听器，并添加到查询面板
        comboBoxQuery = new JComboBox<>(tableHeaders);
        comboBoxQuery.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                comboBoxQueryItemStateChanged(e);
            }
        });
        queryPanel.add(comboBoxQuery, new GridBagConstraints(3, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        // 创建查询按钮，添加单击事件监听器，点击时执行查询操作，然后添加到查询面板
        buttonQuery = new JButton("查询");
        buttonQuery.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                queryActionPerformed();
            }
        });
        queryPanel.add(buttonQuery, new GridBagConstraints(4, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        // 创建删除按钮，添加单击事件监听器，用于删除选中的订单记录，添加到查询面板
        buttonDelete = new JButton("删除");
        buttonDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = table.getSelectedRow();
                if (selectedIndex < 0) {
                    JOptionPane.showMessageDialog(null, "请先在表格中选择一条要删除的记录！", "删除提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = (int) table.getValueAt(selectedIndex, 0);
                deleteActionPerformed(id);
            }
        });
        queryPanel.add(buttonDelete, new GridBagConstraints(5, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        // 创建修改按钮，添加单击事件监听器，用于打开修改订单信息的界面，添加到查询面板
        buttonUpdate = new JButton("修改");
        buttonUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = table.getSelectedRow();
                if (selectedIndex < 0) {
                    JOptionPane.showMessageDialog(null, "请先在表格中选择一条要修改的记录！", "修改提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int orderId = (int) table.getValueAt(selectedIndex, 0);
                // 此处假设UpdateOrderForm类正确实现了修改订单信息的界面及相关逻辑
                GlobalVar.tempOrderSearch.setEnabled(false);
                GlobalVar.tempUpdateOrderForm = new UpdateOrderForm(orderId);
            }
        });
        queryPanel.add(buttonUpdate, new GridBagConstraints(6, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        // 创建关闭按钮，添加单击事件监听器，点击时关闭当前界面，添加到查询面板
        buttonClose = new JButton("关闭");
        buttonClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        queryPanel.add(buttonClose, new GridBagConstraints(7, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        // 创建查看总金额按钮
        buttonTotalRevenue = new JButton("查看总金额");
        buttonTotalRevenue.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showTotalRevenue();
            }
        });
        queryPanel.add(buttonTotalRevenue, new GridBagConstraints(8, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        return queryPanel;
    }

    // 成员方法2：创建“表格面板”方法，该面板用于展示订单信息表格
    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        JScrollPane scrollPane = new JScrollPane();
        tablePanel.add(scrollPane);

        table = new JTable(model);
        addRowsToModel(orderList);
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tableMouseClicked();
            }
        });
        scrollPane.setViewportView(table);
        return tablePanel;
    }

    // 成员方法3：向表格模型添加订单列表（优化方法名使其更符合语义），将订单数据填充到表格模型中，以便展示在表格里
    private void addRowsToModel(List<Order> orderList) {
        model.setRowCount(0);
        for (Order order : orderList) {
            model.addRow(new Object[]{order.getOid(), order.getOname(), order.getOshop(), order.getOmoney(), order.getQuantity(), order.getTotal_money()});
        }
    }

    // 成员方法4：“查询组合框”状态被改变的事件响应方法，根据选择的查询栏目更新相关提示信息、查询字段以及重新加载表格数据等
    private void comboBoxQueryItemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            String selectedItem = ((String) e.getItem()).trim();
            labelQuery.setText("请输入" + selectedItem + ":");
            textFieldQuery.setText("");
            for (int i = 0, len = tableHeaders.length; i < len; i++) {
                if (selectedItem.equalsIgnoreCase(tableHeaders[i].trim())) {
                    currentQueryField = fields[i];
                    break;
                }
            }
            try {
                orderList = OrderDao.selectOrderList();
                addRowsToModel(orderList);
            } catch (Exception ex) {
                System.err.println("重新加载列表数据出现异常: " + ex.getMessage());
                JOptionPane.showMessageDialog(null, "加载数据时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
            }
            textFieldQuery.requestFocus();
        }
    }

    // 成员方法5：“查询”按钮单击事件响应方法，根据当前选择的查询字段和输入的查询值来执行相应的查询操作，并更新表格显示内容
    private void queryActionPerformed() {
        queryValue = textFieldQuery.getText().trim();
        if (queryValue.isEmpty()) {
            JOptionPane.showMessageDialog(null, "请输入有效的查询内容！", "查询提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<Order> resultList = new ArrayList<>();
        try {
            switch (currentQueryField) {
                case "Oid":
                    try {
                        int orderId = Integer.parseInt(queryValue);
                        Order order = OrderDao.getOrderById(orderId);
                        if (order!= null) {
                            resultList.add(order);
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "订单号必须为整数，请检查输入！", "查询提示", JOptionPane.WARNING_MESSAGE);
                        return; // 添加返回语句，避免后续无效查询操作
                    }
                    break;
                case "Oname":
                case "Oshop":
                case "Omoney":
                case "quantity":
                case "total_money":
                    resultList = OrderDao.selectOrderList(currentQueryField, queryValue);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "不支持的查询字段！", "查询提示", JOptionPane.WARNING_MESSAGE);
            }
            addRowsToModel(resultList);
        } catch (Exception ex) {
            System.err.println("查询操作出现异常: " + ex.getMessage());
            JOptionPane.showMessageDialog(null, "查询时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 成员方法6：删除操作执行方法（优化异常处理和提示信息），用于执行删除订单记录的操作，包括确认提示、数据库操作以及界面刷新等逻辑
    private void deleteActionPerformed(int id) {
        try {
            int confirm = JOptionPane.showConfirmDialog(null, "你确认要删除这条订单信息吗?", "删除确认", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int result = OrderDao.deleteOrderById(id);
                if (result > 0) {
                    refresh();
                    JOptionPane.showMessageDialog(null, "信息删除成功！", "成功提示", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    // 给出更详细的失败提示信息，帮助排查问题
                    JOptionPane.showMessageDialog(null, "删除信息失败，可能是数据库连接问题或权限不足等原因，请检查相关设置后再试！", "失败提示", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            System.err.println("删除操作出现异常: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "删除时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 成员方法7：表格鼠标单击事件响应方法（可根据实际需求进一步扩展此处逻辑），目前只是简单获取选中行对应的订单对象，可后续添加更多针对选中对象的操作逻辑
    public void tableMouseClicked() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            Order selectedOrder = orderList.get(selectedRow);
            // 这里可以添加后续针对选中订单对象的操作逻辑，比如在界面其他地方展示详细信息等
        }
    }

    // 成员方法8：用于刷新表格数据（优化异常处理），重新从数据库获取订单列表数据并更新表格展示内容
    private void refresh() {
        try {
            model.setRowCount(0);
            orderList = OrderDao.selectOrderList();
            addRowsToModel(orderList);
        } catch (Exception e) {
            System.err.println("刷新表格数据出现异常: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "刷新数据时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 新增方法用于获取并展示所有订单的总金额
    private void showTotalRevenue() {
        List<Order> orderList = OrderDao.selectOrderList();
        double totalRevenue = Order.calculateTotalRevenue(orderList);
        JOptionPane.showMessageDialog(null, "所有订单一共赚了：" + totalRevenue + " 元", "总金额提示", JOptionPane.INFORMATION_MESSAGE);
    }
}