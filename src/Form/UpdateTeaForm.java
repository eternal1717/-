package Form;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import DB.TeaDao;
import Entity.Tea;

public class UpdateTeaForm extends PublicJFrame {
    // 成员变量，规范命名使其表意更清晰
    private JTextField textFieldTeaName; // 奶茶名文本框
    private JTextField textFieldFormula; // 奶茶配方文本框
    private JTextField textFieldCupSize; // 杯型文本框
    private JTextField textFieldPrice; // 价格文本框

    private JButton buttonSave; // 保存按钮
    private JButton buttonClose; // 关闭按钮

    UpdateTeaForm(int Tid) {
        setTitle("--修改奶茶信息--");
        setSize(760, 520);  //
        setResizable(false);
        setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);

        // 在框架的内容面板上，创建、设置各个组件

        // 奶茶名标签及文本框
        JLabel labelTeaName = new JLabel("修改奶茶名:");
        labelTeaName.setBounds(new Rectangle(100, 50, 70, 25));
        add(labelTeaName);

        textFieldTeaName = new JTextField();
        textFieldTeaName.setBounds(new Rectangle(180, 50, 110, 25));
        add(textFieldTeaName);

        // 奶茶配方标签及文本框
        JLabel labelFormula = new JLabel("修改奶茶配方:");
        labelFormula.setBounds(new Rectangle(100, 90, 90, 25));
        add(labelFormula);

        textFieldFormula = new JTextField();
        textFieldFormula.setBounds(new Rectangle(180, 90, 110, 25));
        add(textFieldFormula);

        // 杯型标签及文本框
        JLabel labelCupSize = new JLabel("修改杯型:");
        labelCupSize.setBounds(new Rectangle(100, 130, 70, 25));
        add(labelCupSize);

        textFieldCupSize = new JTextField();
        textFieldCupSize.setBounds(new Rectangle(180, 130, 110, 25));
        add(textFieldCupSize);

        // 价格标签及文本框
        JLabel labelPrice = new JLabel("修改价格:");
        labelPrice.setBounds(new Rectangle(100, 170, 70, 25));
        add(labelPrice);

        textFieldPrice = new JTextField();
        textFieldPrice.setBounds(new Rectangle(180, 170, 110, 25));
        add(textFieldPrice);

        // 保存按钮
        buttonSave = new JButton("保存");
        buttonSave.setBounds(new Rectangle(100, 210, 80, 25));
        buttonSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveActionPerformed(Tid);
            }
        });
        add(buttonSave);

        // 关闭按钮
        buttonClose = new JButton("关闭");
        buttonClose.setBounds(new Rectangle(200, 210, 80, 25));
        buttonClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 释放相关界面占用的屏幕资源等操作（假设这里的全局变量使用合理）
                GlobalVar.tempUpdateTeaForm.dispose();
                GlobalVar.tempTeaSearch.setVisible(true);
                GlobalVar.tempTeaSearch.setEnabled(true);
            }
        });
        add(buttonClose);

        // 从数据库获取对应奶茶信息并填充到文本框中（添加异常处理）
        Tea tea = TeaDao.getTeaById(Tid);
        if (tea!= null) {
            textFieldTeaName.setText(tea.getTname());
            textFieldFormula.setText(tea.getTformula());
            textFieldCupSize.setText(tea.getTcup());
            textFieldPrice.setText(tea.getTmoney());
        } else {
            JOptionPane.showMessageDialog(this, "无法获取要修改的奶茶信息，请检查输入或联系管理员！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }

    // “保存”按钮的事件响应方法（优化异常处理和逻辑判断）
    private void saveActionPerformed(int Tid) {
        try {
            Tea tea = new Tea();
            String Tname = textFieldTeaName.getText().trim();
            if (Tname.isEmpty()) {
                JOptionPane.showMessageDialog(this, "奶茶名不能为空，请检查输入！", "错误提示", JOptionPane.ERROR_MESSAGE);
                return;
            }
            tea.setTname(Tname);
            String Tformula = textFieldFormula.getText().trim();
            if (Tformula.isEmpty()) {
                JOptionPane.showMessageDialog(this, "奶茶配方不能为空，请检查输入！", "错误提示", JOptionPane.ERROR_MESSAGE);
                return;
            }
            tea.setTformula(Tformula);
            String Tcup = textFieldCupSize.getText().trim();
            if (Tcup.isEmpty()) {
                JOptionPane.showMessageDialog(this, "杯型不能为空，请检查输入！", "错误提示", JOptionPane.ERROR_MESSAGE);
                return;
            }
            tea.setTcup(Tcup);
            String Tmoney = textFieldPrice.getText().trim();
            if (Tmoney.isEmpty()) {
                JOptionPane.showMessageDialog(this, "价格不能为空，请检查输入！", "错误提示", JOptionPane.ERROR_MESSAGE);
                return;
            }
            tea.setTmoney(Tmoney);

            int updateResult = TeaDao.updateTea(Tid,tea,Tname,Tformula,Tcup,Tmoney);
            if (updateResult > 0) {
                JOptionPane.showMessageDialog(this, "修改奶茶信息成功！", "成功提示", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "修改奶茶信息失败，请检查输入内容是否符合要求或联系管理员！", "失败提示", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            System.err.println("保存修改信息时出现异常: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "保存修改时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }
}