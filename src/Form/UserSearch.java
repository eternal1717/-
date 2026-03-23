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

import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import DB.UserDao;
import Entity.User;

public class UserSearch extends PublicJFrame{
    /** 成员变量 */
    JLabel lb_query;// 声明查询标签
    JTextField tf_query;// 声明查询条件文本框
    JComboBox<String> cb_query;// 声明查询栏目组合框
    JButton bt_query;// 声明查询按钮

    private JTable table;// 声明表格
    // 调用方法，获取所有用户列表，并保存
    private List<User> list = UserDao.selectUserList();
    // 用户表栏目名称
    private String[] tb_heads = { "成员编号 ", "成员姓名 ", "成员密码"," "};
    // 用户表栏目名称对应的表字段
    private String[] fields = { "id", "name", "password" };
    // 创建用户表格模型
    private DefaultTableModel model = new DefaultTableModel(new Object[][] {}, tb_heads);
    private String field = "id";// 设置默认当前查询字段
    String valueStr = "";// 设置字符串类型查询字段的字段值
    int valueInt = 0;// 设置整型查询字段的字段值

    UserSearch()
    {
        // 设置界面
        this.setTitle("--用户查询-- ");
        this.setVisible(true);
        this.setSize(1000, 500);
        this.setLocationRelativeTo(null);// 设置界面居中
        // 创建、设置“查询面板”
        JPanel queryPanel = createQueryPanel();
        this.add(queryPanel, BorderLayout.NORTH);
        // 创建、设置“表格面板”
        JPanel tablePanel = createTablePanel();
        this.add(tablePanel, BorderLayout.CENTER);
    }

    /** 成员方法1：创建“查询面板”方法 */
    private JPanel createQueryPanel() {
        JPanel queryPanel = new JPanel();
        queryPanel.setOpaque(false);
        queryPanel.setLayout(new GridBagLayout());
        ((GridBagLayout) queryPanel.getLayout()).columnWidths = new int[] { 0, 100, 200,
                120, 80, 80, 0 };
        ((GridBagLayout) queryPanel.getLayout()).columnWeights = new double[] { 0.5, 0.0,
                0.0, 0.0, 0.0, 0.0, 0.5 };

        lb_query = new JLabel("请输入用户编号");
        queryPanel.add(lb_query,
                new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0,
                        GridBagConstraints.EAST,
                        GridBagConstraints.BOTH,
                        new Insets(10, 10, 10, 10), 0, 0));

        tf_query = new JTextField();
        tf_query.requestFocus();
        // 为查询条件文本框，添加回车事件监听器
        tf_query.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent arg0) {
                if (arg0.getKeyChar() == '\n') {
                    query_actionPerformed();// 调用“查询”按钮事件响应方法
                }
            }
        });
        queryPanel.add(tf_query,
                new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0,
                        GridBagConstraints.CENTER,
                        GridBagConstraints.BOTH,
                        new Insets(10, 0, 10, 10), 0, 0));

        cb_query = new JComboBox<String>(tb_heads);
        // 为查询栏目组合框，添加栏目事件监听器
        cb_query.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent arg0) {
                // 调用“查询栏目”组合框栏目状态被改变事件响应方法
                cb_query_itemStateChanged(arg0);
            }
        });
        queryPanel.add(cb_query,
                new GridBagConstraints(3, 0, 1, 1, 0.0, 0.0,
                        GridBagConstraints.CENTER,
                        GridBagConstraints.BOTH,
                        new Insets(10, 0, 10, 10), 0, 0));

        bt_query = new JButton("查询 ");
        // 为“查询”按钮，添加单击事件监听器
        bt_query.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                // 调用“查询”按钮事件响应方法
                query_actionPerformed();
            }
        });
        queryPanel.add(bt_query,
                new GridBagConstraints(4, 0, 1, 1, 0.0, 0.0,
                        GridBagConstraints.CENTER,
                        GridBagConstraints.BOTH,
                        new Insets(10, 0, 10, 10), 0, 0));

        JButton bn_delete = new JButton("删除");
        // 为“删除”按钮，添加单击事件监听器
        bn_delete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                //dispose();// 删除界面
                int selectedindex  = table.getSelectedRow();
                if (selectedindex<0)
                {
                    JOptionPane.showMessageDialog(null, "请选择一条记录！", "提示",JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(table.getValueAt(selectedindex, 0).toString());
                delete_actionPerformed(id);
            }
        });
        queryPanel.add(bn_delete,
                new GridBagConstraints(5, 0, 1, 1, 0.0, 0.0,
                        GridBagConstraints.CENTER,
                        GridBagConstraints.BOTH,
                        new Insets(10, 0, 10, 10), 0, 0));

        JButton bn_update = new JButton("修改");
        // 为“修改”按钮，添加单击事件监听器
        bn_update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                //dispose();// 删除界面
                int selectedindex  = table.getSelectedRow();
                if (selectedindex<0)
                {
                    JOptionPane.showMessageDialog(null, "请选择一条记录！", "提示",JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(table.getValueAt(selectedindex, 0).toString());

                GlobalVar.tempUserSearch.setEnabled(false);
                GlobalVar.tempupdateUserForm = new UpdateUserForm(id);

                //delete_actionPerformed(id);
//				JOptionPane.showMessageDialog(null, "修改成功");
//				dispose();
            }
        });
        queryPanel.add(bn_update,
                new GridBagConstraints(6, 0, 1, 1, 0.0, 0.0,
                        GridBagConstraints.CENTER,
                        GridBagConstraints.BOTH,
                        new Insets(10, 0, 10, 10), 0, 0));

        JButton bn_close = new JButton("关闭");
        // 为“关闭”按钮，添加单击事件监听器
        bn_close.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                dispose();// 关闭界面
            }
        });
        queryPanel.add(bn_close,
                new GridBagConstraints(7, 0, 1, 1, 0.0, 0.0,
                        GridBagConstraints.CENTER,
                        GridBagConstraints.BOTH,
                        new Insets(10, 0, 10, 10), 0, 0));
        return queryPanel;// 返回“查询面板”
    }

    /** 成员方法2：创建“表格面板”方法 */
    private JPanel createTablePanel() {
        // 创建表格面板，采用边界布局
        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        JScrollPane scrollPane = new JScrollPane();// 创建滚动面板
        tablePanel.add(scrollPane);// 将表格面板添加到滚动面板上
        table = new JTable(model);// 创建表格，并采用指定的表格模型
        addRowToModel(list);// 将用户列表，添加到表格模型中
        table.addMouseListener(new MouseAdapter() {//为表格添加鼠标事件监听器
            public void mouseClicked(MouseEvent e) {
                table_mouseClicked();//调用表格鼠标单击事件响应方法，在左侧“数据面板”显示选中的用户信息
            }
        });
        scrollPane.setViewportView(table);
        return tablePanel;// 返回“表格面板”
    }

    /** 成员方法3：向表格模型，添加用户列表 */
    private void addRowToModel(List<User> list) {
        model.setRowCount(0);// 清除表格模型中的数据
        for (int i = 0; i < list.size(); i++) {
            User user = (User)list.get(i);// 从表格列表中获取一个用户对象
            // 将这个用户对象的属性，添加到用户表格模型中保存数据
            model.addRow(new Object[] { user.getId(),user.getName(), user.getPassword() });
        }
    }

    /** 成员方法5：“查询”按钮单击事件响应方法 */
    private void query_actionPerformed() {
        // 查询字段数据类型不同，执行的查询语句不同
        switch (field) {
            case "id":
            case "name":
            case "password":
                valueStr = tf_query.getText();// 获取字符串类型的查询条件
                // 调用按照（字段名、字符串字段值）查询读者列表的方法，查询读者信息
                list = UserDao.selectUserList(field, valueStr);
                break;

        }
        addRowToModel(list);// 将查询获取的读者列表，添加到表格模型中
    }

    /** 成员方法4：“查询组合框”状态被改变的事件响应方法 */
    private void cb_query_itemStateChanged(ItemEvent arg0) {
        if (arg0.getStateChange() == ItemEvent.SELECTED) {
            // 根据选择字段，改变标签显示内容
            lb_query.setText("请输入" + (String) arg0.getItem() + ":");
            tf_query.setText("");
            // 获取组合框中选定的栏目名称
            for (int i = 0; i < tb_heads.length; i++) {
                if (arg0.getItem().equals(tb_heads[i])) {
                    field = fields[i];// 保存对应的字段，作为当前被选定的字段
                }
            }
            list = UserDao.selectUserList();;// 获取所有读者列表
            addRowToModel(list);// 将读者列表，添加到表格模型中
            tf_query.requestFocus();// 设置查询条件文本框，获得焦点
        }
    }
    /** 成员方法8：表格鼠标单击事件响应方法 */
    public void table_mouseClicked() {
        // 获取列表中选中用户对象
        User user = (User)list.get(table.getSelectedRow());

    }

    private void delete_actionPerformed(int id)
    {
        int m = JOptionPane.showConfirmDialog(null, "你确认要删除这条用户信息吗?", "删除用户信息",
                JOptionPane.YES_NO_OPTION); // 调用确认对话框，询问是否删除用户？
        if (m == JOptionPane.YES_OPTION) {// 如果确定，则执行删除操作
            if (UserDao.deleteUserById(id) == 1) {// 执行用户删除操作
                refresh();// 刷新“表格面板”内容
                JOptionPane.showMessageDialog(null, "用户信息删除成功！");
            }
        }
    }

    /** 成员方法7：用于刷新表格数据 */
    public void refresh() {
        model.setRowCount(0);// 清除表格模型中的数据
        list = UserDao.selectUserList();// 获取用户对象列表
        // 重新向表格模型中添加数据
        for (int i = 0; i < list.size(); i++) {
            User user = (User) list.get(i);
            model.addRow(new Object[] { user.getId(), user.getName(), user.getPassword()});
        }

    }
}
