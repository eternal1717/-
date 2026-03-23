package Form;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import DB.TeaDao;

//Tname,Tformula,Tcup,Tmoney
public class AddTeaForm extends PublicJFrame {
    // 成员变量
    private JTextField tf_tea; // 定义饮品名文本框
    private JTextField pf_Tformula;
    private JTextField pf_Tcup;
    private JTextField pf_Tmoney;
    private JButton bt_save; // 定义保存按钮
    private JButton bt_close; // 定义关闭按钮

    AddTeaForm() {
        // 第1步：设置“新增饮品”界面
        setTitle("--新增饮品--");
        setSize(1520, 1040);
        setResizable(false);
        setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);

        // 第2步：在框架的内容面板上，创建、设置各个组件
        JLabel lb_tea_name = new JLabel("请输入至尊vip饮品名:");
        lb_tea_name.setBounds(new Rectangle(200, 100, 200, 50));
        add(lb_tea_name);

        tf_tea = new JTextField();
        tf_tea.setBounds(new Rectangle(420, 100, 300, 50));
        add(tf_tea);

        JLabel lb_Tformula = new JLabel("请输入配方表:");
        lb_Tformula.setBounds(new Rectangle(200, 150, 150, 50));
        add(lb_Tformula);

        pf_Tformula = new JTextField();
        pf_Tformula.setBounds(new Rectangle(360, 150, 360, 50));
        add(pf_Tformula);

        JLabel lb_Tcup = new JLabel("请输入多大杯:");
        lb_Tcup.setBounds(new Rectangle(200, 200, 150, 50));
        add(lb_Tcup);

        pf_Tcup = new JTextField();
        pf_Tcup.setBounds(new Rectangle(360, 200, 100, 50));
        add(pf_Tcup);

        JLabel lb_Tmoney = new JLabel("请输入价格:");
        lb_Tmoney.setBounds(new Rectangle(200, 250, 150, 50));
        add(lb_Tmoney);

        pf_Tmoney = new JTextField();
        pf_Tmoney.setBounds(new Rectangle(360, 250, 100, 50));
        add(pf_Tmoney);

        bt_save = new JButton("保存");
        bt_save.setBounds(new Rectangle(770, 350, 160, 50));
        // 第3步：为按钮组件添加单击事件监听器
        bt_save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                save_actionPerformed(); // 调用“修改”按钮事件响应方法
            }
        });
        add(bt_save);

        bt_close = new JButton("关闭");
        bt_close.setBounds(new Rectangle(980, 350, 160, 50));
        // 第4步：为“关闭”按钮添加单击事件监听器
        bt_close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 释放“登录界面”占用的屏幕资源，即关闭“登录界面”
                dispose();
            }
        });
        add(bt_close);
    }

    // 成员方法1： "保存"按钮的事件响应方法
    void save_actionPerformed() {
        // 第1步：
        String in_tea_name = tf_tea.getText().trim();
        String in_Tformula = pf_Tformula.getText();
        String in_Tcup = pf_Tcup.getText();
        String in_Tmoney = pf_Tmoney.getText();
        // 假设Tid为0（需要根据实际情况确定正确的值）
        int Tid = 0;
        // 第2步：判断两次
        if (in_tea_name.equals("") || in_Tformula.equals("") || in_Tcup.equals("") || in_Tmoney.equals("")) {
            JOptionPane.showMessageDialog(this, "信息不允许为空！");
            tf_tea.requestFocus();
            return;
        }
        int i = TeaDao.insertTea(Tid, in_tea_name, in_Tformula, in_Tcup, in_Tmoney);
        // 第6步：判断修改操作是否成功？成功：显示成功消息，并关闭界面
        if (i == 1) {
            JOptionPane.showMessageDialog(null, "添加饮品成功!");
            // dispose();//关闭界面
        } else {
            // 第7步：不存在，显示修改密码失败消息
            JOptionPane.showMessageDialog(null, "添加饮品失败!");
        }
    }
}