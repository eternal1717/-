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

import DB.TeaDao;
import Entity.Tea;

public class TeaSearch extends PublicJFrame {

    // 成员变量
    private JLabel labelQuery; // 查询标签，优化命名使其表意更清晰
    private JTextField textFieldQuery; // 查询条件文本框
    private JComboBox<String> comboBoxQuery; // 查询栏目组合框，明确泛型类型
    private JButton buttonQuery; // 查询按钮
    private JButton buttonDelete; // 删除按钮
    private JButton buttonUpdate; // 修改按钮
    private JButton buttonClose; // 关闭按钮
    private JTable table; // 声明表格

    // 调用方法，获取所有奶茶列表，并保存
    private List<Tea> teaList = TeaDao.selectTeaList();

    // 奶茶表栏目名称
    private String[] tableHeaders = { "奶茶号", "奶茶名 ", "奶茶配料", "杯号 ", "价格" };
    // 奶茶表栏目名称对应的表字段
    private String[] fields = { "Tid", "Tname ", "Tformula", "Tcup ", "Tmoney" };

    // 创建用户表格模型
    private DefaultTableModel model = new DefaultTableModel(new Object[][]{}, tableHeaders);
    private String currentQueryField = "Tid"; // 设置默认当前查询字段
    private String queryValueStr = ""; // 设置字符串类型查询字段的字段值

    TeaSearch() {
        // 设置界面
        setTitle("--茶品查询-");
        setVisible(true);
        setSize(1000, 500);
        setLocationRelativeTo(null); // 设置界面居中

        // 创建、设置“查询面板”
        JPanel queryPanel = createQueryPanel();
        add(queryPanel, BorderLayout.NORTH);

        // 创建、设置“表格面板”
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);
    }

    // 成员方法1：创建“查询面板”方法
    private JPanel createQueryPanel() {
        JPanel queryPanel = new JPanel();
        queryPanel.setOpaque(false);
        queryPanel.setLayout(new GridBagLayout());
        ((GridBagLayout) queryPanel.getLayout()).columnWidths = new int[]{0, 100, 200, 120, 80, 80, 0};
        ((GridBagLayout) queryPanel.getLayout()).columnWeights = new double[]{0.5, 0.0, 0.0, 0.0, 0.0, 0.0, 0.5};

        labelQuery = new JLabel("请输入茶品编号");
        queryPanel.add(labelQuery, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, GridBagConstraints.EAST, GridBagConstraints.BOTH, new Insets(10, 10, 10, 10), 0, 0));

        textFieldQuery = new JTextField();
        textFieldQuery.requestFocus();
        // 为查询条件文本框，添加回车事件监听器
        textFieldQuery.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (e.getKeyChar() == '\n') {
                    queryActionPerformed(); // 调用“查询”按钮事件响应方法
                }
            }
        });
        queryPanel.add(textFieldQuery, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        comboBoxQuery = new JComboBox<>(tableHeaders);
        // 为查询栏目组合框，添加栏目事件监听器
        comboBoxQuery.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                comboBoxQueryItemStateChanged(e);
            }
        });
        queryPanel.add(comboBoxQuery, new GridBagConstraints(3, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        buttonQuery = new JButton("查询 ");
        // 为“查询”按钮，添加单击事件监听器
        buttonQuery.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                queryActionPerformed();
            }
        });
        queryPanel.add(buttonQuery, new GridBagConstraints(4, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        buttonDelete = new JButton("删除");
        // 为“删除”按钮，添加单击事件监听器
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

        buttonUpdate = new JButton("修改");
        // 为“修改”按钮，添加单击事件监听器
        buttonUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = table.getSelectedRow();
                if (selectedIndex < 0) {
                    JOptionPane.showMessageDialog(null, "请先在表格中选择一条要修改的记录！", "修改提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int Tid = (int) table.getValueAt(selectedIndex, 0);
                // 此处假设UpdateTeaForm类正确实现了修改奶茶信息的界面及相关逻辑
                GlobalVar.tempTeaSearch.setEnabled(false);
                GlobalVar.tempUpdateTeaForm = new UpdateTeaForm(Tid);
            }
        });
        queryPanel.add(buttonUpdate, new GridBagConstraints(6, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        buttonClose = new JButton("关闭");
        // 为“关闭”按钮，添加单击事件监听器
        buttonClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // 关闭界面
            }
        });
        queryPanel.add(buttonClose, new GridBagConstraints(7, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        return queryPanel;
    }

    // 成员方法2：创建“表格面板”方法
    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        JScrollPane scrollPane = new JScrollPane();
        tablePanel.add(scrollPane);

        table = new JTable(model);
        addRowsToModel(teaList);
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tableMouseClicked();
            }
        });
        scrollPane.setViewportView(table);
        return tablePanel;
    }

    // 成员方法3：向表格模型添加用户列表（优化方法名使其更符合语义）
    private void addRowsToModel(List<Tea> teaList) {
        model.setRowCount(0);
        for (Tea tea : teaList) {
            model.addRow(new Object[]{tea.getTid(), tea.getTname(), tea.getTformula(), tea.getTcup(), tea.getTmoney()});
        }
    }

    // 成员方法5：“查询”按钮单击事件响应方法
    private void queryActionPerformed() {
        try {
            switch (currentQueryField) {
                case "Tid":
                case "Tname":
                case "Tformula":
                case "Tcup":
                case "Tmoney":
                    queryValueStr = textFieldQuery.getText().trim();
                    if (!queryValueStr.isEmpty()) {
                        // 调用按照（字段名、字符串字段值）查询奶茶列表的方法，查询奶茶信息
                        teaList = TeaDao.selectTeaList(currentQueryField, queryValueStr);
                        addRowsToModel(teaList);
                    } else {
                        JOptionPane.showMessageDialog(null, "请输入有效的查询内容！", "查询提示", JOptionPane.WARNING_MESSAGE);
                    }
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "不支持的查询字段！", "查询提示", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception e) {
            System.err.println("查询操作出现异常: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "查询时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 成员方法4：“查询组合框”状态被改变的事件响应方法
    private void comboBoxQueryItemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            String selectedItem = (String) e.getItem();
            labelQuery.setText("请输入" + selectedItem + ":");
            textFieldQuery.setText("");
            for (int i = 0; i < tableHeaders.length; i++) {
                if (selectedItem.equals(tableHeaders[i])) {
                    currentQueryField = fields[i];
                }
            }
            try {
                teaList = TeaDao.selectTeaList();
                addRowsToModel(teaList);
            } catch (Exception ex) {
                System.err.println("重新加载列表数据出现异常: " + ex.getMessage());
                JOptionPane.showMessageDialog(null, "加载数据时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
            }
            textFieldQuery.requestFocus();
        }
    }

    // 成员方法8：表格鼠标单击事件响应方法（可根据实际需求进一步扩展此处逻辑）
    public void tableMouseClicked() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            Tea selectedTea = teaList.get(selectedRow);
            // 这里可以添加后续针对选中奶茶对象的操作逻辑，比如在界面其他地方展示详细信息等
        }
    }

    // 成员方法：删除操作执行方法（优化异常处理和提示信息）
    private void deleteActionPerformed(int id) {
        try {
            int confirm = JOptionPane.showConfirmDialog(null, "你确认要删除这条奶茶信息吗?", "删除确认", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int result = TeaDao.deleteTeaById(id);
                if (result > 0) {
                    refresh();
                    JOptionPane.showMessageDialog(null, "信息删除成功！", "成功提示", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "删除信息失败，请检查相关设置或联系管理员！", "失败提示", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            System.err.println("删除操作出现异常: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "删除时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 成员方法7：用于刷新表格数据（优化异常处理）
    public void refresh() {
        try {
            model.setRowCount(0);
            teaList = TeaDao.selectTeaList();
            addRowsToModel(teaList);
        } catch (Exception e) {
            System.err.println("刷新表格数据出现异常: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "刷新数据时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }
}