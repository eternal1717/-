package Form;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import DB.UserDao;
import Entity.User;

public class UpdateUserForm extends PublicJFrame {
    /** 成员变量 */
    private JTextField tf_user;// 定义用户名文本框
    private JPasswordField pf_pass;// 定义密码框
    private JButton bt_save;// 定义保存按钮
    private JButton bt_close;// 定义关闭按钮

    UpdateUserForm(int id)
    {

        setTitle("--修改用户信息--");
        setSize(380, 260);
        setResizable(false);
        setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);

        // 第2步：在框架的内容面板上，创建、 设置各个组件
        JLabel lb_username = new JLabel("修改用户名:");
        lb_username.setBounds(new Rectangle(100, 50, 70, 25));
        add(lb_username);

        tf_user = new JTextField();
        tf_user.setBounds(new Rectangle(180, 50, 110, 25));
        add(tf_user);

        JLabel lb_password = new JLabel("修改密码:");
        lb_password.setBounds(new Rectangle(100, 90, 70, 25));
        add(lb_password);

        pf_pass = new JPasswordField();
        pf_pass.setBounds(new Rectangle(180, 90, 110, 25));
        add(pf_pass);

        bt_save = new JButton("保存");
        bt_save.setBounds(new Rectangle(100, 160, 80, 25));
        // 第3步：为按钮组件添加单击事件监听器
        bt_save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                save_actionPerformed(id);// 调用“修改”按钮事件响应方法
            }
        });
        add(bt_save);

        bt_close = new JButton("关闭");
        bt_close.setBounds(new Rectangle(200, 160, 80, 25));
        //第4步： 为“关闭”按钮添加单击事件监听器
        // 为“关闭”按钮添加单击事件监听器
        bt_close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 释放“登录界面”占用的屏幕资源，即关闭“登录界面”
                GlobalVar.tempupdateUserForm.dispose();
                GlobalVar.tempUserSearch.setVisible(true);
                GlobalVar.tempUserSearch.setEnabled(true);
            }
        });
        add(bt_close);
        User user = null;
        user = UserDao.getUserById(id);
        tf_user.setText(user.getName().toString());
        tf_user.setEditable(false);
        pf_pass.setText(user.getPassword().toString());
    }

    void save_actionPerformed(int id)
    {
        User user = new User();
        user.setName(tf_user.getText());
        user.setPassword(new String(pf_pass.getPassword()));
        int i = UserDao.updateUser(id, user);
        // 第6步：判断修改操作是否成功？成功：显示成功消息，并关闭界面
        if (i == 1) {
            JOptionPane.showMessageDialog(null,"修改用户成功!");
            GlobalVar.tempUserSearch.setEnabled(true);
            dispose();//关闭界面
        } else {
            //第7步：不存在，显示修改密码失败消息
            JOptionPane.showMessageDialog(null, "修改用户失败!");
        }
    }
}
