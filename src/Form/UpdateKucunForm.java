package Form;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import DB.KucunDao;
import Entity.Kucun;

public class UpdateKucunForm extends PublicJFrame {
    // 成员变量，规范命名使其表意更清晰
    private JTextField textFieldKucunName; // 库存名文本框
    private JTextField textFieldKucncount; // 库存配方文本框
    private JTextField textFieldMoney; // 价格文本框

    private JButton buttonSave; // 保存按钮
    private JButton buttonClose; // 关闭按钮

    UpdateKucunForm(int kucunId) {
        setTitle("--修改库存信息--");
        setSize(760, 520);
        setResizable(false);
        setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);

        // 在框架的内容面板上，创建、设置各个组件

        // 库存名标签及文本框
        JLabel labelKucunName = new JLabel("修改库存名:");
        labelKucunName.setBounds(new Rectangle(100, 50, 70, 25));
        add(labelKucunName);

        textFieldKucunName = new JTextField();
        textFieldKucunName.setBounds(new Rectangle(180, 50, 110, 25));
        add(textFieldKucunName);

        // 库存配方标签及文本框
        JLabel labelFormula = new JLabel("库存数量:");
        labelFormula.setBounds(new Rectangle(100, 90, 90, 25));
        add(labelFormula);

        textFieldKucncount = new JTextField();
        textFieldKucncount.setBounds(new Rectangle(180, 90, 110, 25));
        add(textFieldKucncount);


        // 价格标签及文本框
        JLabel labelPrice = new JLabel("收购价格:");
        labelPrice.setBounds(new Rectangle(100, 170, 70, 25));
        add(labelPrice);

        textFieldMoney = new JTextField();
        textFieldMoney.setBounds(new Rectangle(180, 170, 110, 25));
        add(textFieldMoney);

        // 保存按钮
        buttonSave = new JButton("保存");
        buttonSave.setBounds(new Rectangle(100, 210, 80, 25));
        buttonSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveActionPerformed(kucunId);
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
                GlobalVar.tempUpdateKucunForm.dispose();
                GlobalVar.tempKucunSearch.setVisible(true);
                GlobalVar.tempKucunSearch.setEnabled(true);
            }
        });
        add(buttonClose);

        // 从数据库获取对应库存信息并填充到文本框中（添加异常处理）
        Kucun kucun = KucunDao.getKucunById(kucunId);
        if (kucun!= null) {
            textFieldKucunName.setText(kucun.getKname());
            textFieldKucncount.setText(kucun.getKcount());
            textFieldMoney.setText(kucun.getKmoney());
        } else {
            JOptionPane.showMessageDialog(this, "无法获取要修改的库存信息，请检查输入或联系管理员！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }

    // “保存”按钮的事件响应方法（优化异常处理和逻辑判断）
    private void saveActionPerformed(int kucunid) {
        try {
            Kucun kucun = new Kucun();
            String KucunName = textFieldKucunName.getText().trim();
            if (KucunName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "库存名不能为空，请检查输入！", "错误提示", JOptionPane.ERROR_MESSAGE);
                return;
            }
            kucun.setKname(KucunName);
            String Kucuncount = textFieldKucncount.getText().trim();
            if (Kucuncount.isEmpty()) {
                JOptionPane.showMessageDialog(this, "库存配方不能为空，请检查输入！", "错误提示", JOptionPane.ERROR_MESSAGE);
                return;
            }
            kucun.setKcount(Kucuncount);

            String KucunMoney = textFieldMoney.getText().trim();
            if (KucunMoney.isEmpty()) {
                JOptionPane.showMessageDialog(this, "价格不能为空，请检查输入！", "错误提示", JOptionPane.ERROR_MESSAGE);
                return;
            }
            kucun.setKmoney(KucunMoney);

            int updateResult = KucunDao.updateKucun(kucunid, kucun, KucunName, Kucuncount, KucunMoney);
            if (updateResult > 0) {
                JOptionPane.showMessageDialog(this, "修改库存信息成功！", "成功提示", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "修改库存信息失败，请检查输入内容是否符合要求或联系管理员！", "失败提示", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            System.err.println("保存修改信息时出现异常: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "保存修改时出现错误，请稍后重试！", "错误提示", JOptionPane.ERROR_MESSAGE);
        }
    }
}