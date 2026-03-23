package Form;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import DB.UserDao;

public class AddUserForm extends PublicJFrame {
    /** 成员变量 */
    private JTextField tf_user;// 定义用户名文本框
    private JPasswordField pf_pass;// 定义密码框
    private JButton bt_save;// 定义保存按钮
    private JButton bt_close;// 定义关闭按钮
    AddUserForm()
    {
        // 第1步：设置“新增用户”界面
        setTitle("--新增用户--");
        setSize(760, 520);
        setResizable(false);
        setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);
        // 第2步：在框架的内容面板上，创建、 设置各个组件
        JLabel lb_username = new JLabel("请输入至尊vip店员名:");
        lb_username.setBounds(new Rectangle(200, 100, 400, 50));
        add(lb_username);

        tf_user = new JTextField();
        tf_user.setBounds(new Rectangle(360, 100, 220, 50));
        add(tf_user);
        JLabel lb_password = new JLabel("请输入密码:");
        lb_password.setBounds(new Rectangle(200, 180, 140, 50));
        add(lb_password);

        pf_pass = new JPasswordField();
        pf_pass.setBounds(new Rectangle(360, 180, 220, 50));
        add(pf_pass);
        bt_save = new JButton("保存");
        bt_save.setBounds(new Rectangle(200, 320, 160, 50));
        // 第3步：为按钮组件添加单击事件监听器
        bt_save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                save_actionPerformed();// 调用“修改”按钮事件响应方法
            }
        });
        add(bt_save);

        bt_close = new JButton("关闭");
        bt_close.setBounds(new Rectangle(400, 320, 160, 50));
        //第4步： 为“关闭”按钮添加单击事件监听器
        // 为“关闭”按钮添加单击事件监听器
        bt_close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 释放“登录界面”占用的屏幕资源，即关闭“登录界面”
                dispose();
            }
        });
        add(bt_close);
    }
    /** 成员方法1： "保存"按钮的事件响应方法 */
    void save_actionPerformed() {
        // 第1步：
        String in_username = tf_user.getText().trim().toString();
        String pass = new String(pf_pass.getPassword());
        // 第2步：判断两次
        if (in_username.equals("") || pass.equals("")) {
            JOptionPane.showMessageDialog(this, "用户密码或者密码不允许为空！");
            tf_user.requestFocus();
            return;
        }
        int i = UserDao.InsertUser(in_username, pass);
        // 第6步：判断修改操作是否成功？成功：显示成功消息，并关闭界面
        if (i == 1) {
            JOptionPane.showMessageDialog(null,"添加用户成功!");
            //dispose();//关闭界面
        } else {
            //第7步：不存在，显示修改密码失败消息
            JOptionPane.showMessageDialog(null, "添加用户失败!");
        }
    }
}
