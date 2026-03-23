package Form;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import DB.BaseDB;

public class MainForm extends PublicJFrame {
    private JMenuItem mi_manage_user; // 声明管理用户菜单项
    private JMenuItem mi_add_user; // 声明增加用户菜单项
    private JMenuItem mi_update_pass;
    private JMenuItem mi_add_pass;// 声明修改密码菜单项mi_add_pass
    private JMenuItem mi_tea_manage; // 声明管理用户菜单项
    private JMenuItem mi_tea_add; // 声明增加用户菜单项
    private JMenuItem mi_tea_money; // 声明修改密码菜单项
    private JMenuItem mi_exit; // 声明退出系统菜单项
    private JMenuItem mi_order_add; // 声明管理用户菜单项
    private JMenuItem mi_order_shop; // 声明增加用户菜单项
    private JMenuItem mi_order_sellect;
    private JMenuItem mi_kucun_add; // 声明管理用户菜单项
    private JMenuItem mi_kucun_sellect; // 声明增加用户菜单项
    private JMenuItem mi_kucun_duiying;



    /**
     * 构造方法：系统主界面初始化方法
     */
    public MainForm() {
        // 第1步：系统主界面设置
        this.setTitle("超级至尊vip奶茶店管理系统");// 设置主界面标题
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);// 设置主界面窗口最大化
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 第2步：创建、设置菜单栏。先调用创建系统菜单栏方法，创建系统菜单栏,再在主界面设置菜单栏
        this.setJMenuBar(createMenuBar());
    }

    /**
     * 成员方法1：创建系统菜单栏方法
     */
    private JMenuBar createMenuBar() {
        // 第1步：创建菜单栏对象
        JMenuBar menuBar = new JMenuBar();

        // 第2步：创建菜单。
        JMenu menu_management = new JMenu("用户管理");// 创建"系统管理"菜单
        mi_manage_user = new JMenuItem("用户注册"); // 创建"管理用户"菜单项
        mi_manage_user.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                add_user_actionPerformed();// 调用"修改密码"响应方法
            }
        });
        menu_management.add(mi_manage_user);
        mi_add_user = new JMenuItem("信息管理查询");//新增用户"菜单项
        mi_add_user.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                manage_user_actionPerformed();// 调用"管理"响应方法
            }
        });
        menu_management.add(mi_add_user);
        mi_add_pass = new JMenuItem("信息一键添加");
        mi_add_pass.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                add_pass_actionPerformed();//
            }
        });
        menu_management.add(mi_add_pass);
        mi_update_pass = new JMenuItem("信息一键管理");
        mi_update_pass.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                see_pass_actionPerformed();//
            }
        });
        menu_management.add(mi_update_pass);
        mi_exit = new JMenuItem("退出系统"); // 创建"退出系统"菜单项
        mi_exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                exit_actionPerformed();// 调用"退出系统"响应方法
            }
        });
        menu_management.add(mi_exit);
        menuBar.add(menu_management);











        JMenu menu_naicha = new JMenu("奶茶管理");// 创建"奶茶管理"菜单
        mi_tea_manage = new JMenuItem("奶茶添加"); // 创建"管理用户"菜单项
        mi_tea_manage.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                add_naicha_actionPerformed();// 调用"管理"响应方法
            }
        });
        menu_naicha.add(mi_tea_manage);
        mi_tea_add = new JMenuItem("奶茶管理"); // 创建"新增用户"菜单项
        mi_tea_add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                message_naicha_actionPerformed();// 调用"修改密码"响应方法
            }
        });
        menu_naicha.add(mi_tea_add);
        mi_tea_money = new JMenuItem("总览"); // 创建"修改密码"菜单项
        mi_tea_money.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // update_pass_actionPerformed();// 调用"修改密码"响应方法
            }
        });
        menu_naicha.add(mi_tea_money);
        menuBar.add(menu_naicha);












        JMenu menu_order = new JMenu("订单管理");
        mi_order_add = new JMenuItem("订单添加");
        mi_order_add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                add_order_actionPerformed();// 调用相关响应方法
            }
        });
        menu_order.add(mi_order_add);

        mi_order_shop = new JMenuItem("订单修改");
        mi_order_shop.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manage_order_actionPerformed();// 调用相关响应方法
            }
        });
        menu_order.add(mi_order_shop);

        mi_order_sellect = new JMenuItem("总览");
        mi_order_sellect.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 根据需要调用相关响应方法
            }
        });
        menu_order.add(mi_order_sellect);
        menuBar.add(menu_order);




        JMenu menu_kucun = new JMenu("库存管理");
        mi_kucun_add = new JMenuItem("库存添加");
        mi_kucun_add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                add_kucun_actionPerformed();// 调用相关响应方法
            }
        });
        menu_kucun.add(mi_kucun_add);

        mi_kucun_sellect = new JMenuItem("库存查询");
        mi_kucun_sellect.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manage_kucun_actionPerformed();// 调用相关响应方法
            }
        });
        menu_kucun.add(mi_kucun_sellect);

       mi_kucun_duiying = new JMenuItem("库存对照补货");
        mi_kucun_duiying.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 根据需要调用相关响应方法
            }
        });
        menu_kucun.add(mi_kucun_duiying);
        menuBar.add(menu_kucun);




        JMenu exit_xitong = new JMenu("退出系统");
        mi_exit = new JMenuItem("退出系统"); // 创建"退出系统"菜单项
        mi_exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                exit_actionPerformed();// 调用"退出系统"响应方法
            }
        });
        exit_xitong.add(mi_exit);
        menuBar.add(exit_xitong);


















        // 第6步：返回菜单栏。
        return menuBar;
    }
    /** 成员方法13：管理用户响应方法 */
    private void manage_user_actionPerformed() {
        //new ManageUserForm();//// 创建“新增用户窗体”界面
        //new UserSearch();//// 查询窗体界面
        GlobalVar.tempUserSearch = new UserSearch();//// 查询窗体界面
    }

    /** 成员方法13：增加用户响应方法 */
    private void add_user_actionPerformed() {

        new AddUserForm();//// 创建“新增用户窗体”界面
    }
    /**
     * 成员方法14：退出系统响应方法
     */
    private void exit_actionPerformed() {
        BaseDB.close();// 关闭与数据库的连接
        System.exit(0);// 退出系统
    }
    private void add_naicha_actionPerformed() {

        new AddTeaForm();//// 创建“新增用户窗体”界面
    }
    private void message_naicha_actionPerformed() {

        GlobalVar.tempTeaSearch = new TeaSearch();//// 创建“新增用户窗体”界面
    }

    private void add_kucun_actionPerformed() {

        new AddKucunForm();//// 创建“新增用户窗体”界面
    }
    private void manage_kucun_actionPerformed() {

        GlobalVar.tempKucunSearch = new KucunSearch();//// 创建“新增用户窗体”界面
    }
    private void update_pass_actionPerformed() {

       //;创建“新增用户窗体”界面
    }



    private void add_order_actionPerformed() {

        new AddOrderForm();//// 创建“新增用户窗体”界面
    }
    private void manage_order_actionPerformed() {

        GlobalVar.tempOrderSearch = new OrderSearch();//// 创建“新增用户窗体”界面
    }


    private void see_pass_actionPerformed() {
        GlobalVar.tempTeaSearch = new TeaSearch();
        GlobalVar.tempKucunSearch = new KucunSearch();
        GlobalVar.tempOrderSearch = new OrderSearch();//// 创建“新增用户窗体”界面add_pass_actionPerformed
    }






    private void add_pass_actionPerformed() {
        new AddOrderForm();
        new AddTeaForm();
        new AddKucunForm();
    }
}





