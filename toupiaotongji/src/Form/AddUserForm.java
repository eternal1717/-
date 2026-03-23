package Form;

import DB.UserDao;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

// `AddUserForm`类用于创建一个添加新用户的图形界面，用户可以在界面中输入用户名、密码以及投票目标，然后点击保存按钮将新用户信息插入到数据库中
// 该类继承自 `PublicJFrame`（虽然这里不清楚 `PublicJFrame` 的具体实现，但推测是对基础 `JFrame` 进行了一些通用设置或扩展），主要负责构建用户交互界面以及处理添加用户的相关业务逻辑。
public class AddUserForm extends PublicJFrame {

    // 定义用于输入用户名的文本框
    // 通过这个文本框，用户可以输入想要创建的新用户的用户名，后续会获取该文本框中的内容并进行合法性验证及插入数据库等操作。
    private JTextField tf_user;

    // 定义用于输入密码的密码框
    // 用于用户输入新用户的密码信息，出于安全考虑，密码框会对输入内容进行特殊处理（如显示为星号等），并且在获取密码内容后，可能还需要进一步加密等安全处理操作（目前代码中只是简单获取）。
    private JPasswordField pf_pass;

    // 定义保存按钮，点击可执行添加用户操作
    // 当用户在界面中填写好用户名、密码和投票目标等信息后，点击此按钮触发添加用户的业务逻辑，将输入的信息保存到数据库中。
    private JButton bt_save;

    // 定义关闭按钮，点击可关闭当前添加用户界面
    // 提供给用户一个便捷的方式来关闭当前添加用户的窗口，释放相关资源，避免不必要的资源占用，提升用户体验和系统性能。
    private JButton bt_close;

    // 新增组件，用于输入投票目标（这里简单以文本框为例，实际可优化为更友好交互方式）
    // 用户通过此文本框输入要投票的目标用户的编号（假设是基于用户编号来标识投票目标的情况），后续会对输入内容进行格式验证等处理，确保其符合业务要求后用于数据库插入操作。
    private JTextField tf_votedFor;

    AddUserForm() {
        // 第1步：设置“新增用户”界面的基本属性，如标题、大小、是否可调整大小以及在屏幕中的位置
        // 设置界面的标题为“--新增用户--”，使其在视觉上明确该界面的功能，方便用户识别。
        setTitle("--新增用户--");
        // 设置界面的大小为宽 380 像素，高 260 像素，确定了界面在屏幕上显示的初始尺寸。
        setSize(380, 260);
        // 设置界面不可调整大小，防止用户随意改变界面布局导致显示异常等情况，保持界面的规范性（可根据实际需求决定是否允许调整大小）。
        setResizable(false);
        // 设置界面在屏幕中居中显示，通过传入 `null` 参数让系统自动计算合适的位置，提升界面显示的美观性和用户体验。
        setLocationRelativeTo(null);
        // 获取当前框架的内容面板，并设置其布局管理器为 `null`，表示采用绝对布局方式，后续可以精确地指定每个组件在界面中的位置和大小（绝对布局灵活性高，但相对较复杂，需精确控制坐标等参数）。
        this.getContentPane().setLayout(null);

        // 第2步：在框架的内容面板上，创建、设置各个组件

        // 创建显示“请输入用户名:”的标签，并设置其在界面中的位置和大小
        // 该标签用于提示用户在对应的文本框中输入用户名，通过设置 `Rectangle` 参数来指定其在界面中的坐标位置（横坐标、纵坐标、宽度、高度），使得标签能准确显示在期望的位置上。
        JLabel lb_username = new JLabel("请输入用户名:");
        lb_username.setBounds(new Rectangle(100, 50, 200, 25));
        add(lb_username);

        // 创建用户名文本框，并设置其在界面中的位置和大小
        // 创建一个文本框供用户输入用户名，同样通过 `Rectangle` 参数来确定其在界面中的布局位置和大小，方便用户在看到提示标签后准确输入用户名信息。
        tf_user = new JTextField();
        tf_user.setBounds(new Rectangle(180, 50, 110, 25));
        add(tf_user);

        // 创建显示“请输入密码:”的标签，并设置其在界面中的位置和大小
        // 用于提示用户在对应的密码框中输入密码信息，明确告知用户此处需要输入的内容类型，按照设定的坐标位置在界面中展示出来。
        JLabel lb_password = new JLabel("请输入密码:");
        lb_password.setBounds(new Rectangle(100, 90, 70, 25));
        add(lb_password);

        // 创建密码框，并设置其在位置和大小
        // 创建用于输入密码的文本框，密码框会对用户输入的字符进行隐藏处理（通常显示为星号等形式），保障密码输入的隐私性，按照指定位置和大小显示在界面上。
        pf_pass = new JPasswordField();
        pf_pass.setBounds(new Rectangle(180, 90, 110, 25));
        add(pf_pass);

        // 创建显示“请输入投票目标（用户编号）:”的标签，并设置其在界面中的位置和大小
        // 提示用户在对应的文本框中输入投票目标的用户编号信息，让用户明确此处需要填写的内容含义以及与投票功能的关联，按照设定的坐标布局在界面中显示出来。
        JLabel lb_votedFor = new JLabel("请输入投票目标（用户编号）:");
        lb_votedFor.setBounds(new Rectangle(100, 130, 200, 25));
        add(lb_votedFor);

        // 创建投票目标文本框（用于输入要投票的用户编号），并设置其在界面中的位置和大小
        // 创建文本框用于接收用户输入的投票目标用户编号，通过设置合适的位置和大小，使其与前面的提示标签相对应，方便用户操作输入相关信息。
        tf_votedFor = new JTextField();
        tf_votedFor.setBounds(new Rectangle(180, 130, 110, 25));
        add(tf_votedFor);

        // 创建保存按钮，并设置其在界面中的位置和大小
        // 创建一个按钮用于触发保存用户信息到数据库的操作，用户在填写完所有必要信息后，点击此按钮来执行添加用户的核心业务逻辑，按照指定的坐标位置放置在界面中。
        bt_save = new JButton("保存");
        bt_save.setBounds(new Rectangle(100, 170, 80, 25));
        // 为保存按钮添加单击事件监听器，点击时调用 save_actionPerformed 方法
        // 通过添加事件监听器，将按钮的点击操作与具体的业务处理方法关联起来，当用户点击保存按钮时，会自动执行 `save_actionPerformed` 方法中的逻辑来处理添加用户的相关操作。
        bt_save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                save_actionPerformed();
            }
        });
        add(bt_save);

        // 创建关闭按钮，并设置其在界面中的位置和大小
        // 创建关闭按钮方便用户随时关闭当前添加用户的界面，无需进行不必要的操作或者等待，提升用户操作的便捷性，按照指定位置显示在界面中。
        bt_close = new JButton("关闭");
        bt_close.setBounds(new Rectangle(200, 170, 80, 25));
        // 为关闭按钮添加单击事件监听器，点击时关闭当前界面（释放资源）
        // 当用户点击关闭按钮时，通过调用 `dispose` 方法来关闭当前窗口，释放该窗口占用的系统资源，如内存等，避免资源浪费。
        bt_close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        add(bt_close);
    }

    /**
     * 成员方法： "保存"按钮的事件响应方法，用于获取界面输入的信息，验证后调用 UserDao 的方法将新用户信息插入数据库
     * 该方法是整个添加用户操作的核心业务逻辑处理部分，负责收集用户在界面上输入的信息，进行必要的合法性验证，然后尝试将新用户信息插入到数据库中，并根据插入操作的结果给用户相应的提示反馈。
     */
    void save_actionPerformed() {
        // 获取用户名文本框中输入的用户名，并去除前后空格，转换为字符串类型
        // 通过调用文本框的 `getText` 方法获取用户输入的内容，然后使用 `trim` 方法去除可能存在的前后空格，确保获取到的用户名是干净、符合预期格式的字符串，方便后续验证和使用。
        String in_username = tf_user.getText().trim();
        // 获取密码框中输入的密码，转换为字符串类型（这里获取密码的方式要确保安全性，可进一步优化）
        // 通过调用密码框的 `getPassword` 方法获取用户输入的密码字符数组，然后将其转换为字符串类型。需要注意的是，在实际应用中，为了保障密码安全，应该对获取到的密码进行加密处理后再存储或传输，这里只是简单的类型转换，后续可进一步完善安全机制。
        String pass = new String(pf_pass.getPassword());
        // 获取投票目标文本框中输入的内容，转换为整数（这里需要添加更完善的错误处理，比如确保输入的是合法数字等）
        // 尝试将用户在投票目标文本框中输入的内容转换为整数类型，因为投票目标通常以数字（用户编号）形式表示。目前代码中只是简单地进行转换，如果输入的内容不符合整数格式会抛出异常，后续需要更完善的错误提示和处理逻辑，比如提示用户重新输入合法数字等。
        int votedFor;
        try {
            votedFor = Integer.parseInt(tf_votedFor.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "投票目标（用户编号）必须为整数，请重新输入！");
            tf_votedFor.requestFocus();
            return;
        }

        // 判断用户名或密码是否为空，如果为空则弹出提示框告知用户，并将焦点设置到用户名文本框
        // 进行基本的合法性验证，确保用户名和密码不能为空，若为空则弹出提示框告知用户需要输入相应信息，并将焦点设置到用户名文本框，方便用户直接进行输入操作，提升用户体验和数据的合法性。
        if (in_username.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "用户名或者密码不允许为空！");
            tf_user.requestFocus();
            return;
        }

        // 检查投票验证码验证是否开启，如果开启则进行验证
        // 这里用于判断是否需要进行验证码验证操作，目前先假设验证功能未开启（设置为 `false`），实际应用中需要从系统配置等地方获取真实的开启状态，只有在开启的情况下才进行后续的验证码验证逻辑。
        boolean isVerificationEnabled = false; // 这里需要获取实际的配置状态，假设先为 false
        if (isVerificationEnabled) {
            // 模拟验证码验证，实际应改为获取用户输入并与正确验证码比较
            // 此处只是简单模拟了验证码验证的逻辑，实际应用中应该获取用户输入的验证码内容，并与系统生成的正确验证码进行比较，目前写死正确验证码为 `1234`，只是为了演示验证失败的情况，后续需要完善为真实的验证码生成和比较机制。
            if (!"1234".equals("1234")) { // 这里先写死正确验证码为 1234，实际应生成随机验证码并比较
                JOptionPane.showMessageDialog(this, "验证码错误，请重新输入！");
                return;
            }
        }

        // 调用 UserDao 的 InsertUser 方法插入新用户信息到数据库，传入用户名、密码和投票目标，根据返回值判断插入是否成功
        // 通过调用 `UserDao` 类中的 `InsertUser` 方法，将收集并验证后的用户名、密码以及投票目标信息传递给数据访问层，尝试将新用户记录插入到数据库中，然后根据 `InsertUser` 方法返回的影响行数来判断插入操作是否成功，进而给用户相应的提示信息。
        int i = UserDao.InsertUser(in_username, pass, votedFor);
        if (i == 1) {
            JOptionPane.showMessageDialog(null, "添加用户成功!");
            // 这里可以选择关闭界面，或者根据需求决定是否保留界面继续添加用户等操作，目前先注释掉关闭界面代码
            // dispose();
        } else {
            JOptionPane.showMessageDialog(null, "添加用户失败!");
        }
    }
}