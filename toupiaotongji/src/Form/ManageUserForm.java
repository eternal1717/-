import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import DB.UserDao;
import Entity.User;
import Form.PublicJFrame;

// `ManageUserForm`类用于创建一个管理用户的界面，目前可展示用户列表信息（包含新增的投票目标信息），后续可进一步完善用户管理相关功能，如修改、删除用户等操作的具体实现
// 该类继承自 `PublicJFrame`（虽然不清楚其具体实现细节，但可推测是对标准 `JFrame` 做了一些通用设置或扩展），主要负责构建用于管理用户信息的交互界面，当前重点在于将从数据库获取的用户信息展示在表格中，为后续进一步完善用户管理功能（如对表格中的用户数据进行修改、删除等操作）提供基础界面框架。

public class ManageUserForm extends PublicJFrame {

    private JTable table; // 声明表格，用于展示用户信息
    // 定义一个 `JTable` 类型的变量，用于在界面中以表格形式展示用户的各项信息，方便用户直观地查看和了解已存在用户的详细情况，后续会对其进行设置并填充数据。

    // 创建用户表格模型，定义表格列名，包含新增的投票目标相关列名（这里简单示例，可根据实际展示需求调整格式等）
    private DefaultTableModel model = new DefaultTableModel(new Object[][] {},
            new String[] { "编号", "姓名", "密码", "投票目标编号"});
    // 创建一个 `DefaultTableModel` 对象，它是 `JTable` 用于管理表格数据和结构的模型类。这里通过传入空的二维数组（表示初始数据为空）和包含列名的字符串数组来初始化模型，定义了表格的列结构，其中包含了用户编号、姓名、密码以及新增的投票目标编号这些列，后续会根据从数据库获取到的用户信息来向这个模型中添加具体的数据行。

    // 创建用户列表，并保存所有用户对象（包含投票目标信息）
    private List<User> list = UserDao.selectUserList();
    // 通过调用 `UserDao` 类的 `selectUserList` 方法（推测是数据访问层用于从数据库中查询获取所有用户信息的方法），获取到包含所有用户对象的列表，每个 `User` 对象中包含了用户的各项属性信息（如编号、姓名、密码以及新增的投票目标编号等），并将这个列表保存下来，以便后续将其中的用户信息填充到表格模型中进行展示。

    ManageUserForm() {
        // 第1步： 设置界面
        // 设置管理用户界面的标题为“--用户信息维护--”，清晰地告知用户此界面的主要功能是对用户信息进行维护管理，便于用户识别。
        this.setTitle("--用户信息维护--");
        // 设置界面在屏幕上显示的位置和大小，通过 `setBounds` 方法指定界面左上角的横坐标、纵坐标以及界面的宽度和高度，这里将界面定位在横坐标为 220 像素、纵坐标为 100 像素的位置，宽度设置为 800 像素，高度设置为 400 像素，具体位置和尺寸可根据实际需求和整体界面布局美观性进行调整。
        setBounds(220, 100, 800, 400);
        // 设置界面不可调整大小，确保界面布局的稳定性，避免用户随意改变窗口大小导致界面上的表格等组件显示混乱等问题，不过也可根据实际情况决定是否允许用户调整界面大小。
        this.setResizable(false);

        // 第1步：创建、设置“表格面板”
        // 创建一个 `JPanel` 作为表格的容器面板，并为其设置边界布局（`BorderLayout`），边界布局可以将组件放置在容器的北、南、东、西、中五个区域，通过指定水平和垂直间距为 5 像素来调整组件之间的间隔，方便后续在这个面板中合理布局与表格相关的其他组件（如滚动条等）。
        JPanel tablePanel = new JPanel(new BorderLayout(5, 5)); // 创建表格面板，采用边界布局
        // 创建一个 `JScrollPane` 对象，它是用于为其他组件（通常是像表格这种可能内容较多、显示区域有限的组件）添加滚动功能的面板，当表格中的内容超出显示范围时，用户可以通过滚动条来查看全部内容。
        JScrollPane scrollPane = new JScrollPane(); // 创建“滚动面板”
        // 将“滚动面板”添加到“表格面板”上，按照边界布局的默认规则（如果未指定具体添加到哪个区域，一般添加到中间区域），使得滚动面板能够在表格面板中正确显示，后续会将表格添加到这个滚动面板中实现滚动查看功能。
        tablePanel.add(scrollPane); // 将'滚动面板"添加到上"表格面板"上

        // 第2步：创建、设置“表格”，并为表格添加鼠标单击事件监听器（目前鼠标单击事件相关逻辑暂未完善，可后续添加具体操作）
        // 创建一个 `JTable` 实例，使用前面定义好的 `DefaultTableModel` 对象作为其数据模型，这样表格的结构和初始数据就由这个模型来管理，后续通过向模型中添加数据行来实现向表格中填充用户信息的操作。
        table = new JTable(model);
        // 将 `user` 表中的用户信息添加到表格模型中，包含投票目标信息
        // 通过循环遍历从数据库获取到的用户列表，对于每个用户对象，提取其编号、姓名、密码以及投票目标编号等信息，并将这些信息组成一个对象数组，然后调用表格模型的 `addRow` 方法，将这个对象数组作为一行数据添加到表格模型中，从而实现将所有用户信息展示在表格中的效果。
        for (int i = 0, size = list.size(); i < size; i++) {
            User user = list.get(i);
            model.addRow(new Object[] { user.getId(), user.getName(), user.getPassword(), user.getVotedFor() });
        }
        // 将创建好的表格设置到滚动面板的视口中，使得表格能够在滚动面板内正确显示并且具备滚动查看功能，当表格内容超出滚动面板的显示范围时，用户可以通过滚动条来浏览全部的表格数据。
        scrollPane.setViewportView(table);
        // 将包含表格及滚动面板的“表格面板”设置为框架的内容面板，也就是让这个面板及其内部的组件在整个管理用户界面中显示出来，成为用户看到的主要内容展示区域。
        setContentPane(tablePanel); // 将“对话面板”设置为框架的内容模板
    }
}
