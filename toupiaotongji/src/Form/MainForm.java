package Form;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;

import DB.BaseDB;
import DB.VotedPersonDao;
import Entity.VotedPerson;
import Form.AddUserForm;

// `MainForm`类代表系统主界面，包含菜单栏，通过菜单栏的不同菜单项可以进入相应的功能模块，移除了投票统计和查询可投票目标相关功能入口，保留被投票者管理、投票用户管理以及退出系统相关功能
// 该类继承自 `PublicJFrame`（虽然不清楚其具体实现细节，但推测是对标准 `JFrame` 做了一些通用设置或扩展），主要负责构建整个的主界面框架，创建并配置菜单栏，以及实现各个菜单项对应的功能逻辑，是用户操作整个系统的核心交互界面。

public class MainForm extends PublicJFrame {

    private JMenuItem mi_manage_user; // 声明管理用户菜单项
    // 用于在菜单栏中表示“管理查询用户”这一功能选项的菜单项，点击该菜单项后会触发相应的管理用户的业务逻辑（目前相关功能代码暂未完善，后续需补充具体的管理操作实现）。

    private JMenuItem mi_add_user; // 声明增加用户菜单项
    // 对应“新增投票用户”功能的菜单项，用户点击此菜单项时，会弹出添加用户的界面，方便用户向系统中添加新的投票用户信息。

    // 用于被投票者管理的菜单及相关菜单项
    private JMenu menu_voted_person_management; // 用于对被投票者管理功能进行分类展示的菜单
    private JMenu menu_vote_statistics; // 用于展示投票统计相关功能的菜单，这里重命名为投票统计，功能更明确

    private JMenuItem mi_add_voted_person;
    // 对应“新增被投票者”功能的菜单项，点击它会弹出新增被投票者的界面，供用户输入相关信息来向系统中添加新的被投票者记录。

    private JMenuItem mi_delete_voted_person;
    // 实现“删除被投票者”功能的菜单项，用户点击后可进入相应界面进行删除指定被投票者信息的操作，通过与数据库交互来删除对应记录。

    private JMenuItem mi_update_voted_person;
    // 用于“更新被投票者”功能的菜单项，点击它将打开更新被投票者信息的界面，以便用户对已存在的被投票者的相关信息（如姓名等）进行修改更新操作。

    private JMenuItem mi_query_vote_count;
    // 负责“查询票数”功能的菜单项，点击后会执行相应逻辑来查询数据库中所有被投票者的票数信息，并展示给用户（目前展示形式较简单，后续可优化为更友好、直观的展示方式）。

    /**
     * 构造方法：系统主界面初始化方法，用于设置主界面的基本属性以及创建和配置菜单栏
     * 此方法在创建 `MainForm` 类实例时被调用，主要完成对系统主界面的一些基本设置（如标题、窗口状态等），并通过调用 `createMenuBar` 方法来创建和配置菜单栏，构建出完整的系统主界面框架。
     */
    public MainForm() {
        // 第1步：系统主界面设置
        // 设置系统主界面的标题为“投票统计中枢”，使其明确地展示系统的名称和功能定位，方便用户识别。
        this.setTitle("投票统计中枢");
        // 将主界面窗口设置为最大化显示，铺满整个屏幕（在水平和垂直方向都最大化），提供更宽广的操作空间和更好的用户视觉体验，不过具体窗口状态可根据实际需求进行调整。
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        // 设置当用户点击窗口的关闭按钮（通常在窗口标题栏右上角）时，整个程序正常退出，这是一种常见的关闭程序的设置方式，确保系统能正确结束运行。
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 第2步：创建、设置菜单栏。先调用创建系统菜单栏方法，创建系统菜单栏, 再在主界面设置菜单栏
        // 通过调用 `createMenuBar` 方法创建包含各个功能菜单项的菜单栏对象，然后将其设置到当前主界面上，使得菜单栏在主界面中显示出来，供用户进行功能选择操作。
        this.setJMenuBar(createMenuBar());
    }

    /**
     * 成员方法：创建系统菜单栏方法，用于构建包含各个功能菜单项的菜单栏并返回，按照新的菜单及菜单项命名和分类要求进行调整
     * 该方法主要负责创建菜单栏以及在菜单栏中添加各种功能对应的菜单项，并为每个菜单项添加相应的点击事件监听器，将菜单项的点击操作与具体的业务逻辑方法关联起来，从而构建出完整的具有交互功能的菜单栏结构。
     */
    private JMenuBar createMenuBar() {
        // 第1步：创建菜单栏对象
        // 创建一个新的菜单栏实例，它将作为整个菜单栏的容器，后续会在这个菜单栏上添加各种不同功能的菜单及菜单项。
        JMenuBar menuBar = new JMenuBar();

        // 创建"投票用户管理"菜单
        // 创建一个名为“投票用户管理”的菜单，用于对投票用户相关的功能菜单项进行分类管理，使得用户在菜单栏中能更清晰地找到与投票用户操作相关的功能选项。
        JMenu menu_management = new JMenu("投票用户管理");

        // 创建"管理查询用户"菜单项，点击可进入管理用户界面（此处相关功能代码暂未完善，需进一步实现具体管理逻辑）
        // 创建一个菜单项，其显示文本为“管理查询用户”，用于触发管理用户相关的业务逻辑（目前只是定义了点击事件监听器，具体的管理用户功能实现代码还未完善，后续需要补充，比如查询用户信息、修改用户权限等具体操作逻辑）。
        mi_manage_user = new JMenuItem("管理查询用户");
        mi_manage_user.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manage_user_actionPerformed();
            }
        });
        menu_management.add(mi_manage_user);

        // 创建"新增投票用户"菜单项，点击可弹出添加用户界面
        // 创建对应“新增投票用户”功能的菜单项，当用户点击此菜单项时，会通过执行 `add_user_actionPerformed` 方法来创建并显示添加用户的界面，方便用户进行添加新投票用户的操作。
        mi_add_user = new JMenuItem("新增投票用户");
        mi_add_user.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                add_user_actionPerformed();
            }
        });
        menu_management.add(mi_add_user);

        menuBar.add(menu_management);

        // 创建"被投票者管理"菜单及相关菜单项，调整了菜单名称和结构
        menu_voted_person_management = new JMenu("被投票者管理");

        // 创建"新增被投票者"菜单项及对应的点击事件监听器，点击可进入新增被投票者界面
        mi_add_voted_person = new JMenuItem("新增被投票者");
        mi_add_voted_person.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AddVotedPersonForm addVotedPersonForm = new AddVotedPersonForm();
            }
        });
        menu_voted_person_management.add(mi_add_voted_person);

        // 创建"删除被投票者"菜单项及对应的点击事件监听器，点击可进入删除被投票者界面
        mi_delete_voted_person = new JMenuItem("删除被投票者");
        mi_delete_voted_person.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DeleteVotedPersonForm deleteVotedPersonForm = new DeleteVotedPersonForm();
            }
        });
        menu_voted_person_management.add(mi_delete_voted_person);

        // 创建"更新被投票者"菜单项及对应的点击事件监听器，点击可进入更新被投票者界面
        mi_update_voted_person = new JMenuItem("更新被投票者");
        mi_update_voted_person.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UpdateVotedPersonForm updateVotedPersonForm = new UpdateVotedPersonForm();
            }
        });
        menu_voted_person_management.add(mi_update_voted_person);

        menuBar.add(menu_voted_person_management);

        // 创建"投票统计"菜单及相关菜单项，调整了菜单名称和功能对应关系
        menu_vote_statistics = new JMenu("投票统计");

        // 创建"查询票数"菜单项及对应的点击事件监听器，点击可查询并展示所有被投票者的票数信息
        mi_query_vote_count = new JMenuItem("查询票数");
        mi_query_vote_count.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showAllVotedPersons();
            }
        });
        menu_vote_statistics.add(mi_query_vote_count);

        menuBar.add(menu_vote_statistics);

        // 创建"设置"菜单，并在其中添加“改变颜色”和“退出系统”菜单项
        JMenu settingsMenu = new JMenu("设置");

        // 创建"改变颜色"菜单项及对应的点击事件监听器，点击可弹出颜色选择器改变界面背景颜色
        JMenuItem colorChangeMenuItem = new JMenuItem("改变颜色");
        colorChangeMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                changeBackgroundColorWithChooser();
            }
        });
        settingsMenu.add(colorChangeMenuItem);

        // 创建"退出系统"菜单项及对应的点击事件监听器，点击可执行退出程序的操作
        JMenuItem exitMenuItem = new JMenuItem("退出系统");
        exitMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                exit_actionPerformed();
            }
        });
        settingsMenu.add(exitMenuItem);

        menuBar.add(settingsMenu);

        return menuBar;
    }

    /**
     * 通过颜色选择器更改界面背景颜色的方法，获取选择的颜色并设置为主界面的背景颜色，同时更新全局变量存储的颜色（如果有全局管理背景色的需求）
     */
    private void changeBackgroundColorWithChooser() {
        Color selectedColor = JColorChooser.showDialog(this, "选择背景颜色", getContentPane().getBackground());
        if (selectedColor!= null) {
            getContentPane().setBackground(selectedColor);
            // 将选择的颜色保存到全局变量（如果需要全局管理背景色的话），假设 GlobalVar 类中有相应的变量来存储
            GlobalVar.currentBgColor = selectedColor;
        }
    }

    /**
     * 成员方法：增加用户响应方法，用于创建并显示添加用户界面
     * 当用户点击菜单栏中的“新增投票用户”菜单项时，会调用此方法，该方法的主要作用是创建 `AddUserForm` 类的实例，也就是弹出添加用户的界面，供用户输入新用户的相关信息，从而实现添加新投票用户到系统中的操作。
     */
    private void add_user_actionPerformed() {
        new AddUserForm();
    }

    /**
     * 成员方法：管理用户响应方法，用于创建并显示管理用户界面（此处相关代码暂未完善具体管理逻辑）
     * 此方法在用户点击“管理查询用户”菜单项时被调用，目前只是创建了 `UserSearch` 类的实例（推测是用于展示用户查询相关界面），并将其赋值给全局变量 `GlobalVar.tempUserSearch`（方便在其他地方对该查询界面进行操作或获取相关信息），但具体的管理用户的详细逻辑（如查询条件设置、查询结果处理等）还未完善，后续需要进一步补充实现。
     */
    private void manage_user_actionPerformed() {
        GlobalVar.tempUserSearch = new UserSearch();
    }

    /**
     * 成员方法：退出系统响应方法，用于关闭与数据库的连接并退出程序
     * 当用户点击“退出系统”菜单项时，会执行此方法，它先调用 `BaseDB.close` 方法关闭与数据库的连接（确保数据库资源能正确释放，避免资源泄漏等问题），然后通过 `System.exit(0)` 语句来正常退出整个程序，结束程序的运行。
     */
    private void exit_actionPerformed() {
        BaseDB.close();
        System.exit(0);
    }

    // 简单的查询并展示所有被投票者信息的方法示例（目前只是弹出对话框展示，可优化展示形式，如在新界面中以表格等形式呈现等）
    // 该方法用于实现“查询票数”菜单项对应的功能，即从数据库中获取所有被投票者的信息，并将这些信息整理成一个字符串，然后通过弹出对话框的方式展示给用户，不过这种展示形式比较简单，后续可以考虑优化为更美观、直观的展示形式，比如在新的界面中以表格形式呈现各个被投票者的详细信息等。
    private void showAllVotedPersons() {
        // 调用 VotedPersonDao 的 getAll 方法获取所有被投票者信息列表
        // 通过调用 `VotedPersonDao` 类中的 `getAll` 方法，从数据库中查询并获取所有被投票者的记录信息，这些信息会以 `VotedPerson` 对象的列表形式返回，每个 `VotedPerson` 对象包含了被投票者的编号、姓名、票数等详细信息。
        List<VotedPerson> votedPersonList = VotedPersonDao.getAll();
        StringBuilder info = new StringBuilder("当前所有被投票者信息如下：\n");
        for (VotedPerson votedPerson : votedPersonList) {
            info.append("编号: ").append(votedPerson.getId()).append(" - 姓名: ").append(votedPerson.getName()).append(" - 票数: ").append(votedPerson.getVoteCount()).append("\n");
        }
        JOptionPane.showMessageDialog(this, info.toString());
    }
}