package Form;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import DB.UserDao;
import Entity.User;

// `UserSearch`类用于创建一个用户查询界面，用户可以通过不同条件进行用户信息查询，支持对查询结果中的用户进行修改、删除等操作，现在展示信息中包含新增的投票目标信息
public class UserSearch extends PublicJFrame {
    /** 成员变量 */
    JLabel lb_query; // 声明查询标签，用于提示用户输入查询条件
    JTextField tf_query; // 声明查询条件文本框，用户在此输入具体的查询内容
    JComboBox<String> cb_query; // 声明查询栏目组合框，用户可选择按不同字段进行查询
    JButton bt_query; // 声明查询按钮，点击执行查询操作

    private JTable table; // 声明表格，用于展示查询到的用户信息
    // 调用方法，获取所有用户列表，并保存（现在包含投票目标信息）
    private List<User> list = UserDao.selectUserList();
    // 用户表栏目名称，包含新增的投票目标相关列名，可根据实际展示需求调整格式等
    private String[] tb_heads = { "用户编号 ", "用户姓名 ", "用户密码", "投票目标编号" };
    // 用户表栏目名称对应的表字段，与数据库表中的字段名对应
    private String[] fields = { "id", "name", "password", "voted_for" };
    // 创建用户表格模型，定义表格的结构和列名
    private DefaultTableModel model = new DefaultTableModel(new Object[][] {}, tb_heads);
    private String field = "id"; // 设置默认当前查询字段
    String valueStr = ""; // 设置字符串类型查询字段的字段值
    int valueInt = 0; // 设置整型查询字段的字段值

    UserSearch() {
        // 设置界面基本属性，如标题、是否可见、大小以及在屏幕中的位置（居中显示）
        this.setTitle("--用户查询-- ");
        this.setVisible(true);
        this.setSize(1000, 500);
        this.setLocationRelativeTo(null);

        // 创建、设置“查询面板”，放置查询相关的组件（标签、文本框、组合框、按钮等）
        JPanel queryPanel = createQueryPanel();
        this.add(queryPanel, BorderLayout.NORTH);

        // 创建、设置“表格面板”，用于展示查询到的用户信息表格
        JPanel tablePanel = createTablePanel();
        this.add(tablePanel, BorderLayout.CENTER);

        // 添加菜单栏及相应功能选项
        createMenuBar();
    }

    /**
     * 创建菜单栏及添加颜色更改菜单项的方法
     */
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu settingsMenu = new JMenu("设置");

        JMenuItem colorChangeMenuItem = new JMenuItem("改变颜色");
        colorChangeMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                changeBackgroundColorWithChooser();
            }
        });

        settingsMenu.add(colorChangeMenuItem);
        menuBar.add(settingsMenu);

        this.setJMenuBar(menuBar);
    }

    /**
     * 通过颜色选择器更改界面背景颜色的方法
     */
    private void changeBackgroundColorWithChooser() {
        Color selectedColor = JColorChooser.showDialog(this, "选择背景颜色", getContentPane().getBackground());
        if (selectedColor!= null) {
            getContentPane().setBackground(selectedColor);
            // 将选择的颜色保存到全局变量（如果需要全局管理背景色的话）
            GlobalVar.currentBgColor = selectedColor;
        }
    }

    /**
     * 成员方法1：创建“查询面板”方法，用于构建包含查询组件的面板并返回
     */
    private JPanel createQueryPanel() {
        JPanel queryPanel = new JPanel();
        queryPanel.setLayout(new java.awt.GridBagLayout());
        java.awt.GridBagConstraints gridBagConstraints;

        // 创建显示“请输入用户编号”的查询标签，并添加到查询面板中，设置其布局约束
        lb_query = new JLabel("请输入用户编号");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(10, 10, 10, 10);
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        queryPanel.add(lb_query, gridBagConstraints);

        // 创建查询条件文本框，设置其布局约束，并添加回车事件监听器，回车时执行查询操作
        tf_query = new JTextField();
        tf_query.requestFocus();
        tf_query.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent arg0) {
                if (arg0.getKeyChar() == '\n') {
                    query_actionPerformed();
                }
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 10);
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        queryPanel.add(tf_query, gridBagConstraints);

        // 创建查询栏目组合框，添加栏目事件监听器，根据选择的栏目改变查询条件相关设置，然后添加到查询面板中，设置其布局约束
        cb_query = new JComboBox<String>(tb_heads);
        cb_query.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent arg0) {
                cb_query_itemStateChanged(arg0);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 10);
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        queryPanel.add(cb_query, gridBagConstraints);

        // 创建查询按钮，添加单击事件监听器，点击时执行查询操作，然后添加到查询面板中，设置其布局约束
        bt_query = new JButton("查询 ");
        bt_query.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                query_actionPerformed();
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 10);
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        queryPanel.add(bt_query, gridBagConstraints);

        // 创建删除按钮，添加单击事件监听器，点击时执行删除所选用户的操作，然后添加到查询面板中，设置其布局约束
        JButton bn_delete = new JButton("删除");
        bn_delete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                int selectedindex = table.getSelectedRow();
                if (selectedindex < 0) {
                    JOptionPane.showMessageDialog(null, "请选择一条记录！", "提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(table.getValueAt(selectedindex, 0).toString());
                delete_actionPerformed(id);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 10);
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        queryPanel.add(bn_delete, gridBagConstraints);

        // 创建修改按钮，添加单击事件监听器，点击时进入修改所选用户信息的界面，然后添加到查询面板中，设置其布局约束
        JButton bn_update = new JButton("修改");
        bn_update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                int selectedindex = table.getSelectedRow();
                if (selectedindex < 0) {
                    JOptionPane.showMessageDialog(null, "请选择一条记录！", "提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(table.getValueAt(selectedindex, 0).toString());

                GlobalVar.tempUserSearch.setEnabled(false);
                GlobalVar.tempupdateUserForm = new UpdateUserForm(id);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 10);
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        queryPanel.add(bn_update, gridBagConstraints);

        return queryPanel;
    }

    /**
     * 成员方法2：创建“表格面板”方法，用于构建包含用户信息表格的面板并返回
     */
    private JPanel createTablePanel() {
        // 创建表格面板，采用边界布局
        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        JScrollPane scrollPane = new JScrollPane(); // 创建滚动面板
        tablePanel.add(scrollPane); // 将滚动面板添加到表格面板上

        // 创建表格，并采用指定的表格模型，包含投票目标信息列
        table = new JTable(model);
        addRowToModel(list); // 将用户列表中的数据添加到表格模型中
        table.addMouseListener(new MouseAdapter() { // 为表格添加鼠标事件监听器，目前鼠标单击事件相关逻辑暂未完善，可后续添加具体操作
            public void mouseClicked(MouseEvent e) {
                table_mouseClicked();
            }
        });
        scrollPane.setViewportView(table);

        return tablePanel;
    }

    /**
     * 成员方法3：向表格模型，添加用户列表，将用户对象的各个属性添加到表格模型对应的行中，现在包含投票目标信息
     */
    private void addRowToModel(List<User> list) {
        model.setRowCount(0); // 清除表格模型中的原有数据
        for (User user : list) {
            model.addRow(new Object[] { user.getId(), user.getName(), user.getPassword(), user.getVotedFor() });
        }
    }

    /**
     * 成员方法5：“查询”按钮单击事件响应方法，根据选择的查询字段和输入的查询条件执行相应的查询操作，更新表格展示的数据
     */
    private void query_actionPerformed() {
        try {
            // 查询字段数据类型不同，执行的查询语句不同，根据选择的字段进行相应处理
            switch (field) {
                case "id":
                case "name":
                case "password":
                case "voted_for":
                    valueStr = tf_query.getText(); // 获取字符串类型的查询条件
                    // 调用按照（字段名、字符串字段值）查询用户列表的方法，查询符合条件的用户信息，现在包含投票目标信息
                    list = UserDao.selectUserList(field, valueStr);
                    break;
            }
            addRowToModel(list); // 将查询获取的用户列表，添加到表格模型中，更新表格展示内容
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "查询用户信息时出现异常，请检查输入内容或数据库连接情况！", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * 成员方法4：“查询组合框”状态被改变的事件响应方法，根据选择的查询栏目更新相关界面显示和查询条件设置，重新加载表格数据
     */
    private void cb_query_itemStateChanged(ItemEvent arg0) {
        if (arg0.getStateChange() == ItemEvent.SELECTED) {
            // 根据选择字段，改变标签显示内容，提示用户输入对应字段的查询条件
            String selectedColumn = (String) arg0.getItem();
            lb_query.setText("请输入" + selectedColumn + ":");
            tf_query.setText("");

            // 查找对应的字段名，用于后续查询操作（优化了原有的循环查找逻辑，提高效率）
            int index = -1;
            for (int i = 0; i < tb_heads.length; i++) {
                if (selectedColumn.equals(tb_heads[i])) {
                    index = i;
                    break;
                }
            }
            if (index!= -1) {
                field = fields[index];
            } else {
                // 如果没有找到对应的字段名，给出提示信息并记录错误日志（这里简单打印到控制台，实际可记录到文件等更完善的日志系统中）
                System.err.println("无法匹配选择的查询栏目对应的字段名，请检查配置是否正确。");
                JOptionPane.showMessageDialog(null, "查询栏目配置出现问题，请联系管理员！", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                // 获取所有用户列表（包含投票目标信息），这里添加异常处理，避免因数据库查询异常导致程序崩溃
                list = UserDao.selectUserList();
                addRowToModel(list); // 将用户列表，添加到表格模型中，更新表格展示内容
                tf_query.requestFocus(); // 设置查询条件文本框获得焦点，方便用户输入
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "获取用户列表时出现异常，请检查数据库连接或相关配置！", "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * 成员方法8：表格鼠标单击事件响应方法，目前简单获取列表中选中用户对象，可后续添加具体操作逻辑（如在界面其他地方展示详细信息等）
     */
    public void table_mouseClicked() {
        // 获取列表中选中用户对象（可根据实际需求进一步利用此对象做相关操作）
        User user = list.get(table.getSelectedRow());
    }

    private void delete_actionPerformed(int id) {
        int m = JOptionPane.showConfirmDialog(null, "你确认要删除这条用户信息吗?", "删除用户信息",
                JOptionPane.YES_NO_OPTION); // 调用确认对话框，询问是否删除用户
        if (m == JOptionPane.YES_OPTION) { // 如果确定，则执行删除操作
            try {
                if (UserDao.deleteUserById(id) == 1) { // 执行用户删除操作，从数据库中删除指定用户
                    refresh(); // 刷新“表格面板”内容，更新界面展示的用户列表
                    JOptionPane.showMessageDialog(null, "用户信息删除成功！");
                } else {
                    JOptionPane.showMessageDialog(null, "删除用户信息失败，请检查相关情况！", "提示", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "删除用户信息时出现异常，请检查数据库连接或权限等情况！", "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * 成员方法7：用于刷新表格数据，重新从数据库获取用户列表并更新表格模型展示内容，确保界面数据的准确性和及时性
     */
    public void refresh() {
        model.setRowCount(0); // 清除表格模型中的原有数据
        try {
            list = UserDao.selectUserList(); // 获取最新的用户对象列表（包含投票目标信息）
            // 重新向表格模型中添加数据
            for (User user : list) {
                model.addRow(new Object[] { user.getId(), user.getName(), user.getPassword(), user.getVotedFor() });
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "刷新用户列表数据时出现异常，请检查数据库连接情况！", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
}