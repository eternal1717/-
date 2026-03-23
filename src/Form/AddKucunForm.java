package Form;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import DB.KucunDao;
public class AddKucunForm extends PublicJFrame {
    // 成员变量
    private JTextField tf_kucun; // 定义库存名文本框（原饮品名文本框修改后对应的）
    private JTextField pf_Kucun_count;
    private JTextField pf_Kucun_money;
    private JButton bt_save; // 定义保存按钮
    private JButton bt_close; // 定义关闭按钮

    AddKucunForm() {


        // 第1步：设置“新增库存”界面
        setTitle("--新增库存--");
        setSize(1520, 1040);
        setResizable(false);
        setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);

        // 第2步：在框架的内容面板上，创建、设置各个组件
        JLabel lb_kucun_name = new JLabel("请输入库存小料名:");
        lb_kucun_name.setBounds(new Rectangle(200, 100, 200, 50));
        add(lb_kucun_name);

        tf_kucun = new JTextField();
        tf_kucun.setBounds(new Rectangle(420, 100, 300, 50));
        add(tf_kucun);

        JLabel lb_Kucun_formula = new JLabel("请输入数量:");
        lb_Kucun_formula.setBounds(new Rectangle(200, 150, 150, 50));
        add(lb_Kucun_formula);

        pf_Kucun_count = new JTextField();
        pf_Kucun_count.setBounds(new Rectangle(360, 150, 360, 50));
        add(pf_Kucun_count);


        JLabel lb_Kucun_money = new JLabel("请输入价格:");
        lb_Kucun_money.setBounds(new Rectangle(200, 250, 150, 50));
        add(lb_Kucun_money);

        pf_Kucun_money = new JTextField();
        pf_Kucun_money.setBounds(new Rectangle(360, 250, 100, 50));
        add(pf_Kucun_money);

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
        String in_kucun_name = tf_kucun.getText().trim().toString();
        String in_Kucun_count = pf_Kucun_count.getText();
        String in_Kucun_money = pf_Kucun_money.getText();

        // 第2步：判断两次
        if (in_kucun_name.equals("") || in_Kucun_count.equals("") || in_Kucun_money.equals("")) {
            JOptionPane.showMessageDialog(this, "信息不允许为空！");
            tf_kucun.requestFocus();
            return;
        }
        int i = KucunDao.insertKucun(in_kucun_name, in_Kucun_count, in_Kucun_money);
        // 第6步：判断修改操作是否成功？成功：显示成功消息，并关闭界面
        if (i == 1) {
            JOptionPane.showMessageDialog(null, "添加库存成功!");
            // dispose();//关闭界面
        } else {
            // 第7步：不存在，显示修改密码失败消息
            JOptionPane.showMessageDialog(null, "添加库存失败!");
        }
    }
}