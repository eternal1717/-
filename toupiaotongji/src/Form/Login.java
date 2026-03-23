package Form;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import DB.UserDao;
import Entity.User;

// `Login`类用于创建登录界面，用户输入用户名和密码后进行登录验证，若验证通过则进入系统主界面
// 该类继承自 `PublicJFrame`（虽然不清楚 `PublicJFrame` 的具体细节，但推测它对标准 `JFrame` 做了一些通用设置或扩展），主要负责构建用户登录的交互界面以及处理登录验证相关的业务逻辑，是整个系统的入口界面之一。

public class Login extends PublicJFrame {

    // 定义用于输入用户名的文本框
    // 此文本框提供给用户输入登录的用户名，后续代码会获取该文本框中的内容进行合法性验证，并作为查询数据库验证用户身份的关键参数之一。
    private JTextField tf_user;

    // 定义用于输入密码的密码框
    // 用户通过这个密码框输入登录密码，出于安全考虑，密码框会对输入内容进行特殊处理（如显示为星号等形式），后续同样会获取其内容用于验证操作，且在实际应用中，密码传输和存储通常还需要进一步加密处理。
    private JPasswordField pf_pass;

    // 定义登录按钮，点击进行登录验证操作
    // 当用户在界面中填写好用户名和密码后，点击此按钮触发登录验证的业务逻辑，将输入的用户名和密码与数据库中存储的用户信息进行比对，判断是否允许用户登录系统。
    private JButton bt_login;

    // 定义关闭按钮，点击可关闭登录界面
    // 方便用户在不想登录或者操作完成后，能够快速关闭登录界面，释放其所占用的系统资源，提升用户操作的便捷性以及系统资源的利用效率。
    private JButton bt_close;

    Login() {
        // 第1步：获取框架内容面板，并设置内容面板的布局为绝对布局
        // 通过获取当前框架的内容面板，并将其布局管理器设置为 `null`，即采用绝对布局方式，这样后续可以精确地指定每个组件在界面中的位置和大小，不过使用绝对布局需要开发者更细致地规划组件的坐标等参数，以保障界面布局合理有序。
        this.getContentPane().setLayout(null);

        // 第2步：在框架的内容面板上，创建、设置各个组件

        // 创建显示“用户名:”的标签，并设置其在界面中的位置和大小
        // 创建一个 `JLabel` 用于提示用户在对应的文本框中输入用户名信息，通过 `setBounds` 方法结合 `Rectangle` 参数来明确其在界面中的坐标位置（横坐标、纵坐标、宽度、高度），使得标签能准确显示在期望的引导用户输入的位置上。
        JLabel lb_user = new JLabel("用户名:");
        lb_user.setBounds(new Rectangle(100, 50, 70, 25));
        add(lb_user);

        // 创建用户名文本框，并设置其在界面中的位置和大小
        // 创建用于接收用户输入用户名的文本框，同样利用 `setBounds` 方法按照设定的坐标位置和大小将其显示在界面上，使其与前面的提示标签相对应，方便用户准确输入用户名信息。
        tf_user = new JTextField();
        tf_user.setBounds(new Rectangle(170, 50, 110, 25));
        add(tf_user);

        // 创建显示“密码：”的标签，并设置其在界面中的位置和大小
        // 生成一个标签提示用户在此处对应的密码框中输入密码，按照指定的坐标位置在界面中展示出来，让用户清楚知晓需要输入的内容要求。
        JLabel lb_pass = new JLabel("密码：");
        lb_pass.setBounds(new Rectangle(100, 90, 50, 25));
        add(lb_pass);

        // 创建密码框，并设置其在界面中的位置和大小
        // 创建用于输入密码的文本框，密码框会对用户输入的字符进行隐藏处理（通常显示为星号等形式），按照指定位置和大小显示在界面上，保障密码输入的隐私性，便于用户进行密码输入操作。
        pf_pass = new JPasswordField();
        pf_pass.setBounds(new Rectangle(170, 90, 110, 25));
        add(pf_pass);

        // 创建登录按钮，并设置其在界面中的位置和大小
        // 创建一个按钮用于触发登录验证操作，按照指定的坐标位置放置在界面中，用户填写完用户名和密码后，点击此按钮来执行核心的登录验证业务逻辑。
        bt_login = new JButton("登录");
        bt_login.setBounds(new Rectangle(100, 160, 80, 25));
        // 为登录按钮添加单击事件监听器，点击时调用bt_login_actionPerformed方法进行登录验证
        // 通过添加事件监听器，将按钮的点击动作与具体的业务处理方法关联起来，当用户点击登录按钮时，会自动执行 `bt_login_actionPerformed` 方法中的逻辑，来处理登录验证以及后续相关操作（如进入系统主界面等）。
        bt_login.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                bt_login_actionPerformed();
            }
        });
        add(bt_login);

        // 创建关闭按钮，并设置其在界面中的位置和大小
        // 创建关闭按钮以便用户能够随时关闭当前登录界面，按照设定的坐标位置显示在界面中，提高用户操作的灵活性，方便用户在不需要继续登录操作时快速关闭窗口。
        bt_close = new JButton("关闭");
        bt_close.setBounds(new Rectangle(200, 160, 80, 25));
        // 为关闭按钮添加单击事件监听器，点击时关闭登录界面（释放资源）
        // 当用户点击关闭按钮时，调用 `dispose` 方法来关闭当前窗口，释放该窗口占用的系统资源，如内存等，避免资源浪费，优化系统的性能表现。
        bt_close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        add(bt_close);

        // 第4步：设置“登录界面的标题、大小、位置等属性
        // 设置界面的标题为“登录界面”，使其明确地告知用户此界面的功能，便于用户识别操作。
        setTitle("登录界面");
        // 设置界面的大小为宽 380 像素，高 260 像素，确定了界面在屏幕上显示的初始尺寸，该尺寸可根据实际的组件布局美观性以及用户操作便利性等需求进行适当调整。
        setSize(380, 260);
        // 设置界面不可调整大小，确保界面布局的稳定性，避免用户随意改变窗口大小导致界面上的组件显示混乱等问题，不过也可根据实际情况决定是否允许用户调整界面大小。
        setResizable(false);
        // 设置界面在屏幕中居中显示，通过传入 `null` 参数让系统自动计算合适的位置，使界面呈现更加美观、符合用户操作习惯，提升用户体验。
        setLocationRelativeTo(null);
        // 设置当用户点击窗口的关闭按钮（系统默认的关闭按钮，通常在窗口标题栏右上角）时，整个程序退出，这是一种常见的设置方式，确保关闭登录界面时程序能正确结束运行。
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * 成员方法1： "登录"按钮的事件响应方法，用于获取用户名和密码，进行登录验证，若成功则进入主界面
     * 此方法是整个登录操作的核心业务逻辑处理部分，负责收集用户在界面上输入的用户名和密码信息，进行必要的合法性验证，然后通过调用数据访问层方法与数据库中的用户信息进行比对验证，根据验证结果决定是否允许用户进入系统主界面，并给出相应的提示反馈。
     */
    void bt_login_actionPerformed() {
        // 第1步: 获得用户名和密码，去除前后空格转换为合适类型
        // 通过调用文本框的 `getText` 方法获取用户输入的用户名内容，再使用 `trim` 方法去除可能存在的前后空格，得到干净、符合预期格式的用户名字符串。对于密码，通过调用密码框的 `getPassword` 方法获取密码字符数组，转换为字符串后同样使用 `trim` 方法去除空格，方便后续的验证操作。
        String name = tf_user.getText().trim();
        String pass = new String(pf_pass.getPassword()).trim();

        // 第2步：判断用户名或密码是否为空，如果为空则弹出提示框告知用户，并返回不进行后续验证
        // 进行基本的合法性验证，确保用户名和密码不能为空，若为空则弹出提示框告知用户需要输入相应信息，并直接返回，不再执行后续的登录验证逻辑，提高用户体验以及保证输入数据的合法性。
        if (name.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "用户信息不允许为空！");
            return;
        }

        // 第3步：调用方法，获取登录用户对象，根据用户名和密码从数据库中查询用户信息
        // 通过调用 `UserDao` 类中的 `getUser` 方法，将获取到的用户名和密码作为参数传递给数据访问层，从数据库的用户表中查询是否存在匹配的用户记录，如果存在则返回对应的 `User` 对象，该对象包含了从数据库中获取到的该用户的各项信息（如 `id`、`name`、`password` 等）。
        User user = UserDao.getUser(name, pass);

        // 第4步：判断登录用户对象是否存在，如果存在则表示登录成功
        if (user!= null) {
            // 这里可添加保存当前登录用户对象等逻辑，例如：GlobalVar.login_user = user;
            // 目前先注释掉，创建系统主界面并设置相关属性，关闭登录界面
            // 若从数据库中查询到了匹配的用户对象，说明登录验证成功，可以考虑将当前登录用户对象保存为全局变量（如上述注释代码所示，方便在其他界面或功能模块中获取当前登录用户信息），这里暂时注释掉相关代码。然后创建系统主界面实例，并进行相关属性设置（目前部分设置代码暂未完善，比如根据用户权限设置主界面显示内容等，后续需根据实际业务逻辑补充），最后关闭登录界面，完成登录到进入主界面的流程。
            MainForm main = new MainForm();
            // 根据用户权限，设置需要显示的系统主界面内容（此处相关代码暂未完善，需根据实际权限逻辑补充）
            // main.setPurView((byte) user.getIs_admin());
            this.dispose();
            return;
        } else {
            // 第6步：如果用户不存在，显示提示对话框告知用户名或密码错误，清空用户名和密码文本框内容
            // 若从数据库中未查询到匹配的用户对象，说明用户名或密码输入错误，此时弹出提示框告知用户，并且为了方便用户重新输入，将用户名和密码文本框的内容清空，等待用户再次尝试登录。
            JOptionPane.showMessageDialog(this, "用户名或密码错误!");
            tf_user.setText("");
            pf_pass.setText("");
            return;
        }
    }

    /**
     * 主方法：“投票统计中枢”入口，用于创建登录界面实例，启动程序时显示登录界面
     * 作为整个程序的入口点，通过创建 `Login` 类的实例，启动程序时会显示出登录界面，供用户进行登录操作，从而进入系统后续的功能界面进行相应操作。
     */
    public static void main(String args[]) {
        new Login();
    }
}