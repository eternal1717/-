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

import DB.KucunDao;
import Entity.Kucun;

// KucunSearch类继承自PublicJFrame（假设PublicJFrame是已定义好的合适父类，用于界面相关基础设置等）
public class KucunSearch extends PublicJFrame {

    // 成员变量
    private JLabel labelQuery; // 查询标签，优化命名使其表意更清晰
    private JTextField textFieldQuery; // 查询条件文本框
    private JComboBox<String> comboBoxQuery; // 查询栏目组合框，明确泛型类型
    private JButton buttonQuery; // 查询按钮
    private JButton buttonDelete; // 删除按钮
    private JButton buttonUpdate; // 修改按钮
    private JButton buttonClose; // 关闭按钮
    private JTable table; // 声明表格

    // 调用方法，获取所有库存列表，并保存
    private List<Kucun> kucunList = KucunDao.selectKucunList();

    // 库存表栏目名称
    private String[] tableHeaders = { "库存号", "库存名 ", "库存数量", "价格" };
    // 库存表栏目名称对应的表字段，确保这里字段名与数据库及相关方法中的一致，去除多余空格等问题
    private String[] fields = { "Kid", "Kname", "Kcount", "Kmoney" };

    // 创建库存表格模型
    private DefaultTableModel model = new DefaultTableModel(new Object[][]{}, tableHeaders);
    private String currentQueryField = "Kid"; // 设置默认当前查询字段
    private String queryValueStr = ""; // 设置字符串类型查询字段的字段值

    // 构造函数，用于初始化库存查询界面
    KucunSearch() {
        // 设置界面标题
        setTitle("--库存查询-");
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
        ((GridBagLayout) queryPanel.getLayout()).columnWidths = new int[]{0, 100, 200, 120, 80, 80, 0};
        ((GridBagLayout) queryPanel.getLayout()).columnWeights = new double[]{0.5, 0.0, 0.0, 0.0, 0.0, 0.0, 0.5};

        // 创建并添加查询标签到查询面板，设置其在网格布局中的位置和约束等
        labelQuery = new JLabel("请输入库存编号");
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
        buttonQuery = new JButton("查询 ");
        buttonQuery.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                queryActionPerformed();
            }
        });
        queryPanel.add(buttonQuery, new GridBagConstraints(4, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 0, 10, 10), 0, 0));

        // 创建删除按钮，添加单击事件监听器，用于删除选中的库存记录，添加到查询面板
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

        // 创建修改按钮，添加单击事件监听器，用于打开修改库存信息的界面，添加到查询面板
        buttonUpdate = new JButton("修改");
        buttonUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = table.getSelectedRow();
                if (selectedIndex < 0) {
                    JOptionPane.showMessageDialog(null, "请先在表格中选择一条要修改的记录！", "修改提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int KucunId = (int) table.getValueAt(selectedIndex, 0);
                // 此处假设UpdateKucunForm类正确实现了修改库存信息的界面及相关逻辑
                GlobalVar.tempKucunSearch.setEnabled(false);
                GlobalVar.tempUpdateKucunForm = new UpdateKucunForm(KucunId);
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

        return queryPanel;
    }

    // 成员方法2：创建“表格面板”方法，该面板用于展示库存信息表格
    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        JScrollPane scrollPane = new JScrollPane();
        tablePanel.add(scrollPane);

        table = new JTable(model);
        addRowsToModel(kucunList);
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tableMouseClicked();
            }
        });
        scrollPane.setViewportView(table);
        return tablePanel;
    }

    // 成员方法3：向表格模型添加库存列表（优化方法名使其更符合语义），将库存数据填充到表格模型中，以便展示在表格里
    private void addRowsToModel(List<Kucun> kucunList) {
        model.setRowCount(0);
        for (Kucun kucun : kucunList) {
            model.addRow(new Object[]{kucun.getKid(), kucun.getKname(), kucun.getKcount(), kucun.getKmoney()});
        }
    }

    // 成员方法5：“查询”按钮单击事件响应方法，根据当前选择的查询字段和输入的查询值来执行相应的查询操作，并更新表格显示内容
    private void queryActionPerformed() {
        try {
            String trimmedField = currentQueryField.trim();
            switch (trimmedField) {
                case "Kid":
                case "Kname":
                case "Kcount":
                case "Kmoney":
                    queryValueStr = textFieldQuery.getText().trim();
                    if (!queryValueStr.isEmpty()) {
                        // 调用按照（字段名、字符串字段值）查询库存列表的方法，查询库存信息
                        kucunList = KucunDao.selectKucunList(trimmedField, queryValueStr);
                        addRowsToModel(kucunList);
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
                kucunList = KucunDao.selectKucunList();
                addRowsToModel(kucunList);
            } catch (Exception ex) {
                System.err.println("重新加载列表数据出现异常: " + ex.getMessage());
                JOptionPane.showMessageDialog(null, "加载数据时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
            }
            textFieldQuery.requestFocus();
        }
    }

    // 成员方法8：表格鼠标单击事件响应方法（可根据实际需求进一步扩展此处逻辑），目前只是简单获取选中行对应的库存对象，可后续添加更多针对选中对象的操作逻辑
    public void tableMouseClicked() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            Kucun selectedKucun = kucunList.get(selectedRow);
            // 这里可以添加后续针对选中库存对象的操作逻辑，比如在界面其他地方展示详细信息等
        }
    }

    // 成员方法：删除操作执行方法（优化异常处理和提示信息），用于执行删除库存记录的操作，包括确认提示、数据库操作以及界面刷新等逻辑
    private void deleteActionPerformed(int id) {
        try {
            int confirm = JOptionPane.showConfirmDialog(null, "你确认要删除这条库存信息吗?", "删除确认", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int result = KucunDao.deleteKucunById(id);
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

    // 成员方法7：用于刷新表格数据（优化异常处理），重新从数据库获取库存列表数据并更新表格展示内容
    public void refresh() {
        try {
            model.setRowCount(0);
            kucunList = KucunDao.selectKucunList();
            addRowsToModel(kucunList);
        } catch (Exception e) {
            System.err.println("刷新表格数据出现异常: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "刷新数据时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }
}