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
import Entity.User;

// `UpdateUserForm`类用于创建一个修改用户信息的界面，目前可修改用户的密码等信息（可根据实际需求进一步扩展修改投票目标等其他信息的功能），修改后保存到数据库中
// 该类继承自 `PublicJFrame`（其会为界面设置统一的图标、背景颜色等公共属性），主要负责构建用于修改用户信息的交互界面，以及处理将用户在界面上修改后的信息更新到数据库中的相关业务逻辑。

public class UpdateUserForm extends PublicJFrame {

    /** 成员变量 */
    // 定义用于显示用户名的文本框（不可编辑，用于展示要修改的用户的用户名）
    // 此文本框用于向用户展示当前要进行信息修改的是哪个用户，它是不可编辑的，仅起到提示作用，告知用户正在操作的对象是谁，方便后续修改对应用户的其他信息（如密码等）时明确主体。
    private JTextField tf_user;

    // 定义用于输入新密码的密码框
    // 用户通过这个密码框输入想要修改后的新密码信息，后续代码会获取该密码框中的内容进行合法性验证，并将其更新到数据库中对应用户的记录里，同时在实际应用中，对密码的获取和存储还需考虑安全性，可进一步优化相关操作。
    private JPasswordField pf_pass;

    // 定义保存按钮，点击可执行保存修改信息的操作
    // 当用户在界面中输入了新的密码信息后，点击此按钮将触发保存修改信息的业务逻辑，把用户输入的新密码等相关信息更新到数据库中对应的用户记录内，完成用户信息的修改操作。
    private JButton bt_save;

    // 定义关闭按钮，点击可关闭当前修改用户信息界面
    // 方便用户在完成修改操作或者不想继续当前修改操作时，能够快速关闭当前界面，释放其所占用的系统资源，提升用户操作的便捷性以及系统资源的利用效率。
    private JButton bt_close;

    UpdateUserForm(int id) {
        // 设置界面的标题、大小、可调整性以及在屏幕中的位置等基本属性
        // 设置界面的标题为“--修改用户信息--”，清晰地告知用户此界面的功能是用于修改用户信息，便于用户识别操作。
        setTitle("--修改用户信息--");
        // 设置界面的大小为宽 380 像素，高 260 像素，确定了界面在屏幕上显示的初始尺寸，该尺寸可根据实际的组件布局美观性以及用户操作便利性等需求进行适当调整。
        setSize(380, 260);
        // 设置界面不可调整大小，确保界面布局的稳定性，避免用户随意改变窗口大小导致界面上的组件显示混乱等问题，不过也可根据实际情况决定是否允许用户调整界面大小。
        setResizable(false);
        // 设置界面在屏幕中居中显示，通过传入 `null` 参数让系统自动计算合适的位置，使界面呈现更加美观、符合用户操作习惯，提升用户体验。
        setLocationRelativeTo(null);
        // 获取当前框架的内容面板，并设置其布局管理器为 `null`，即采用绝对布局方式，这样后续可以精确地指定每个组件在界面中的位置和大小，不过使用绝对布局需要开发者更细致地规划组件的坐标等参数，以保障界面布局合理有序。
        this.getContentPane().setLayout(null);

        // 第2步：在框架的内容面板上，创建、设置各个组件

        // 创建显示“修改用户名:”的标签，并设置其在界面中的位置和大小
        // 创建一个 `JLabel` 用于提示用户此处对应的文本框是展示要修改的用户的用户名信息，通过 `setBounds` 方法结合 `Rectangle` 参数来明确其在界面中的坐标位置（横坐标、纵坐标、宽度、高度），使得标签能准确显示在期望的引导用户查看用户名的位置上。
        JLabel lb_username = new JLabel("修改用户名:");
        lb_username.setBounds(new Rectangle(100, 50, 70, 25));
        add(lb_username);

        // 创建用户名文本框，用于展示要修改的用户的用户名，设置为不可编辑状态
        // 创建用于显示用户名的文本框，按照设定的坐标位置和大小显示在界面上，并通过调用 `setEditable(false)` 方法将其设置为不可编辑状态，保证用户名只是用于展示，用户不能随意修改，确保操作的准确性和数据的一致性。
        tf_user = new JTextField();
        tf_user.setBounds(new Rectangle(180, 50, 110, 25));
        tf_user.setEditable(false);
        add(tf_user);

        // 创建显示“请输入新密码:”的标签，并设置其在界面中的位置和大小
        // 生成一个标签提示用户在此处对应的密码框中输入新密码信息，按照指定的坐标位置在界面中展示出来，让用户清楚知晓需要输入的内容要求。
        JLabel lb_password = new JLabel("请输入新密码:");
        lb_password.setBounds(new Rectangle(100, 90, 80, 25));
        add(lb_password);

        // 创建密码框，用于输入新密码
        // 创建用于输入新密码的文本框，密码框会对用户输入的字符进行隐藏处理（通常显示为星号等形式），按照指定位置和大小显示在界面上，保障密码输入的隐私性，便于用户进行密码输入操作。
        pf_pass = new JPasswordField();
        pf_pass.setBounds(new Rectangle(180, 90, 110, 25));
        add(pf_pass);

        // 创建保存按钮，并设置其在界面中的位置和大小
        // 创建一个按钮用于触发保存修改后的用户信息到数据库的操作，按照指定的坐标位置放置在界面中，用户填写完新密码后，点击此按钮来执行核心的保存信息更新到数据库的业务逻辑。
        bt_save = new JButton("保存");
        bt_save.setBounds(new Rectangle(100, 130, 80, 25));
        // 为保存按钮添加单击事件监听器，点击时调用save_actionPerformed方法来保存修改后的信息到数据库
        // 通过添加事件监听器，将按钮的点击动作与具体的业务处理方法关联起来，当用户点击保存按钮时，会自动执行 `save_actionPerformed` 方法中的逻辑，来处理将修改后的用户信息（当前主要是新密码）更新到数据库中的相关操作，并且将当前要修改信息的用户的 `id` 作为参数传递给该方法，以便准确更新对应的用户记录。
        bt_save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                save_actionPerformed(id);
            }
        });
        add(bt_save);

        // 创建关闭按钮，并设置其在界面中的位置和大小
        // 创建关闭按钮以便用户能够随时关闭当前修改用户信息的界面，按照设定的坐标位置显示在界面中，提高用户操作的灵活性，方便用户在不需要继续修改操作时快速关闭窗口。
        bt_close = new JButton("关闭");
        bt_close.setBounds(new Rectangle(200, 130, 80, 25));
        // 为关闭按钮添加单击事件监听器，点击时关闭当前修改用户信息界面
        // 当用户点击关闭按钮时，调用 `dispose` 方法来关闭当前窗口，释放该窗口占用的系统资源，如内存等，避免资源浪费，优化系统的性能表现。
        bt_close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        add(bt_close);

        // 根据传入的用户ID，从数据库获取该用户的信息，并展示在界面相应组件上（目前展示用户名，后续可扩展展示更多信息）
        // 通过调用 `UserDao` 类中的 `getUserById` 方法，根据传入的用户 `id` 参数从数据库中查询获取对应的用户信息，若查询到用户记录（即返回的 `User` 对象不为 `null`），则将该用户的用户名信息设置到前面创建的用于展示用户名的文本框中，方便用户知晓当前正在修改的是哪个用户的信息，后续也可根据实际需求扩展此处代码，展示更多用户相关信息在界面上。
        User user = UserDao.getUserById(id);
        if (user!= null) {
            tf_user.setText(user.getName());
        }
    }

    /**
     * 成员方法：保存按钮的事件响应方法，用于获取界面输入的新密码信息，验证后调用UserDao的方法将修改后的用户信息更新到数据库中
     *
     * @param id 要修改信息的用户的ID
     * 此方法是整个修改用户信息操作的核心业务逻辑处理部分，负责收集用户在界面上输入的新密码信息，进行必要的合法性验证，然后通过创建临时的 `User` 对象封装修改后的信息，并调用 `UserDao` 类的方法将更新后的用户信息保存到数据库中，最后根据更新操作的结果给用户相应的提示反馈。
     */
    void save_actionPerformed(int id) {
        // 获取密码框中输入的新密码，转换为字符串类型（这里获取密码的方式要确保安全性，可进一步优化）
        // 通过调用密码框的 `getPassword` 方法获取用户输入的密码字符数组，再将其转换为字符串类型，需要注意的是，在实际应用中，为了保障密码安全，应该对获取到的密码进行加密等安全处理后再存储或传输，这里只是简单的类型转换，后续可进一步完善安全机制。
        String newPass = new String(pf_pass.getPassword());

        // 判断新密码是否为空，如果为空则弹出提示框告知用户，并将焦点设置到密码框
        // 进行基本的合法性验证，确保新密码不能为空，若为空则弹出提示框告知用户需要输入相应信息，并将焦点设置到密码框，方便用户直接进行输入操作，提高用户体验以及保证输入数据的合法性。
        if (newPass.equals("")) {
            JOptionPane.showMessageDialog(this, "新密码不允许为空！");
            pf_pass.requestFocus();
            return;
        }

        // 创建一个临时的User对象，用于传递给UserDao的更新方法（目前只设置密码，可根据实际需求扩展设置其他属性比如投票目标等）
        // 创建一个临时的 `User` 对象，用于封装要更新到数据库中的用户信息，目前只设置了密码属性（通过调用 `setPassword` 方法将获取并验证后的新密码设置进去），后续可根据实际需求扩展代码，比如添加设置投票目标等其他属性的操作，以便更全面地更新用户信息。
        User updatedUser = new User();
        updatedUser.setPassword(newPass);

        // 调用UserDao的updateUser方法更新用户信息到数据库，传入用户ID和更新后的用户对象，根据返回值判断更新是否成功
        // 通过调用 `UserDao` 类中的 `updateUser` 方法，将当前要修改信息的用户的 `id` 和封装好修改后信息的 `User` 对象作为参数传递给数据访问层，尝试将更新后的用户信息保存到数据库中对应的用户记录里，然后根据 `updateUser` 方法返回的影响行数来判断更新操作是否成功，进而给用户相应的提示信息，告知用户信息修改的结果。
        int i = UserDao.updateUser(id, updatedUser);
        if (i == 1) {
            JOptionPane.showMessageDialog(null, "用户信息修改成功!");
            // 这里可以选择关闭界面，或者根据需求决定是否保留界面继续修改其他用户信息等操作，目前先注释掉关闭界面代码
            // dispose();
        } else {
            JOptionPane.showMessageDialog(null, "用户信息修改失败!");
        }
    }
}