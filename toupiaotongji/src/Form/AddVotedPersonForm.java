package Form;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import DB.VotedPersonDao;
import Entity.VotedPerson;

// `AddVotedPersonForm`类用于创建一个新增被投票者的图形界面，用户可以在界面中输入被投票者的姓名和编号，然后点击保存按钮将新被投票者信息插入到数据库中
// 该类继承自 `PublicJFrame`（虽然不清楚 `PublicJFrame` 的具体细节，但推测它是对标准 `JFrame` 做了一些通用设置或者扩展），主要负责构建新增被投票者信息的交互界面以及处理将输入信息保存到数据库的相关业务逻辑。
public class AddVotedPersonForm extends PublicJFrame {

    // 定义用于输入被投票者姓名的文本框
    // 这个文本框提供给用户输入被投票者的姓名信息，后续会获取该文本框中的内容进行合法性验证，并封装到 `VotedPerson` 对象中，用于插入数据库操作。
    private JTextField tf_name;

    // 定义用于输入被投票者编号的文本框
    // 用户通过此文本框输入被投票者的编号，该编号在数据库中通常作为唯一标识被投票者的重要字段，同样需要对输入内容进行格式验证等处理后，用于数据库插入操作。
    private JTextField tf_id;

    // 定义保存按钮，点击可执行新增被投票者操作
    // 当用户在界面中填写好被投票者的姓名和编号信息后，点击此按钮触发新增被投票者的业务逻辑，将输入的信息保存到数据库中对应的 `Voted_person` 表内。
    private JButton bt_save;

    // 定义关闭按钮，点击可关闭当前新增被投票者界面
    // 方便用户在完成操作或者不想继续新增被投票者时，能够快速关闭当前界面，释放所占用的系统资源，提高系统资源的利用效率和用户操作的便捷性。
    private JButton bt_close;

    AddVotedPersonForm() {
        // 设置“新增被投票者”界面的基本属性，这里调大界面尺寸（宽和高的值可根据实际需求进一步调整）
        // 设置界面的标题为“--新增被投票者--”，清晰地告知用户此界面的功能用途，便于用户识别操作。
        setTitle("--新增被投票者--");
        // 设置界面的大小为宽 450 像素，高 300 像素，相较于默认尺寸适当增大了窗口大小，以便更好地展示界面上的各个组件，具体尺寸可根据实际的布局美观性和用户操作便利性等需求进一步调整优化。
        setSize(450, 300); // 增大窗口大小，原先是(380, 260)
        // 设置界面不可调整大小，确保界面布局的稳定性，防止用户随意改变窗口大小导致界面显示混乱等问题，不过也可根据实际情况决定是否允许用户调整界面大小。
        setResizable(false);
        // 设置界面在屏幕中居中显示，传入 `null` 参数让系统自动计算合适的位置，使界面呈现更加美观、符合用户操作习惯，提升用户体验。
        setLocationRelativeTo(null);
        // 获取当前框架的内容面板，并设置其布局管理器为 `null`，即采用绝对布局方式，这样可以精确地控制每个组件在界面中的位置和大小，不过绝对布局需要开发者更精细地规划坐标等参数，以保证界面布局合理。
        this.getContentPane().setLayout(null);

        // 创建显示“请输入被投票者姓名:”的标签，并设置其在界面中的位置和大小
        // 创建一个 `JLabel` 用于提示用户在对应的文本框中输入被投票者的姓名信息，通过 `setBounds` 方法结合 `Rectangle` 参数来指定其在界面中的坐标位置（横坐标、纵坐标、宽度、高度），确保标签准确显示在期望的位置上，方便引导用户操作。
        JLabel lb_name = new JLabel("请输入被投票者姓名:");
        lb_name.setBounds(new Rectangle(80, 50, 200, 25));
        add(lb_name);

        // 创建被投票者姓名文本框，并设置其在界面中的位置和大小
        // 创建用于接收用户输入被投票者姓名的文本框，同样利用 `setBounds` 方法按照设定的坐标位置和大小显示在界面上，使其与前面的提示标签相对应，便于用户准确输入姓名信息。
        tf_name = new JTextField();
        tf_name.setBounds(new Rectangle(300, 50, 110, 25));
        add(tf_name);

        // 创建显示“请输入被投票者编号:”的标签，并设置其在界面中的位置和大小
        // 生成一个标签提示用户在此处对应的文本框中输入被投票者编号，按照指定的坐标位置在界面中展示出来，让用户清楚知晓需要输入的内容要求。
        JLabel lb_id = new JLabel("请输入被投票者编号:");
        lb_id.setBounds(new Rectangle(80, 90, 200, 25));
        add(lb_id);

        // 创建被投票者编号文本框，并设置其在界面中的位置和大小
        // 创建文本框供用户输入被投票者编号，通过 `setBounds` 方法确定其在界面中的布局位置和大小，使其与相应提示标签配合，方便用户进行编号输入操作。
        tf_id = new JTextField();
        tf_id.setBounds(new Rectangle(300, 90, 110, 25));
        add(tf_id);

        // 创建保存按钮，并设置其在界面中的位置和大小
        // 创建一个按钮用于触发保存新的被投票者信息到数据库的操作，按照指定的坐标位置放置在界面中，用户填写完必要信息后点击此按钮来执行新增被投票者的核心业务逻辑。
        bt_save = new JButton("保存");
        bt_save.setBounds(new Rectangle(100, 170, 80, 25));
        // 为保存按钮添加单击事件监听器，点击时调用 save_actionPerformed 方法
        // 通过添加事件监听器，将按钮的点击动作与具体的业务处理方法关联起来，当用户点击保存按钮时，会自动执行 `save_actionPerformed` 方法中的逻辑，来处理新增被投票者信息插入数据库等相关操作。
        bt_save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                save_actionPerformed();
            }
        });
        add(bt_save);

        // 创建关闭按钮，并设置其在界面中的位置和大小
        // 创建关闭按钮以便用户能够随时关闭当前新增被投票者的界面，按照设定的坐标位置显示在界面中，提升用户操作的灵活性和便捷性。
        bt_close = new JButton("关闭");
        bt_close.setBounds(new Rectangle(200, 170, 80, 25));
        // 为关闭按钮添加单击事件监听器，点击时关闭当前界面（释放资源）
        // 当用户点击关闭按钮时，调用 `dispose` 方法来关闭当前窗口，释放该窗口占用的系统资源，如内存等，避免资源浪费，优化系统性能。
        bt_close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        add(bt_close);
    }

    /**
     * 成员方法： "保存"按钮的事件响应方法，用于获取界面输入的信息，验证后调用 VotedPersonDao 的方法将新被投票者信息插入数据库
     * 此方法是整个新增被投票者操作的核心业务逻辑处理部分，负责收集用户在界面上输入的被投票者姓名和编号信息，进行必要的合法性验证，然后通过 `VotedPersonDao` 类的方法将新的被投票者信息插入到数据库中，并根据插入操作的结果给用户相应的提示反馈。
     */
    void save_actionPerformed() {
        // 获取被投票者姓名文本框中输入的姓名，并去除前后空格，转换为字符串类型
        // 通过调用文本框的 `getText` 方法获取用户输入的内容，再使用 `trim` 方法去除可能存在的前后空格，得到干净、符合预期格式的被投票者姓名字符串，方便后续的验证和数据库插入操作。
        String in_name = tf_name.getText().trim();
        // 获取被投票者编号文本框中输入的编号，转换为整数（这里需要添加更完善的错误处理，比如确保输入的是合法数字等）
        // 尝试将用户在被投票者编号文本框中输入的内容转换为整数类型，因为编号在数据库中通常是以整数形式存储和作为唯一标识的。目前代码只是简单进行转换，如果输入内容不符合整数格式会抛出异常，后续需要更完善的错误提示和处理逻辑，例如提示用户重新输入合法数字等操作，以增强程序的健壮性。
        int in_id;
        try {
            in_id = Integer.parseInt(tf_id.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "被投票者编号必须为整数，请重新输入！");
            tf_id.requestFocus();
            return;
        }

        // 判断姓名是否为空，如果为空则弹出提示框告知用户，并将焦点设置到姓名文本框
        // 进行基本的合法性验证，确保被投票者姓名不能为空，若为空则弹出提示框告知用户需要输入相应信息，并将焦点设置到姓名文本框，方便用户直接进行输入操作，提高用户体验以及保证输入数据的合法性。
        if (in_name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "被投票者姓名不允许为空！");
            tf_name.requestFocus();
            return;
        }

        // 创建 VotedPerson 对象，用于传递给 VotedPersonDao 插入数据库
        // 创建一个 `VotedPerson` 实体对象，该对象对应数据库中的 `Voted_person` 表结构，将从界面获取并验证后的被投票者姓名和编号信息封装到这个对象中，以便后续传递给数据访问层（`VotedPersonDao`）进行数据库插入操作。
        VotedPerson votedPerson = new VotedPerson();
        votedPerson.setName(in_name);
        votedPerson.setId(in_id);

        // 调用 VotedPersonDao 的 insert 方法插入新被投票者信息到数据库，根据返回值判断插入是否成功
        // 通过调用 `VotedPersonDao` 类中的 `insert` 方法，将封装好的 `VotedPerson` 对象传递给数据访问层，尝试将新的被投票者记录插入到数据库的 `Voted_person` 表中，然后根据 `insert` 方法返回的影响行数来判断插入操作是否成功，进而给用户相应的提示信息，告知新增操作的结果。
        int i = VotedPersonDao.insert(votedPerson);
        if (i == 1) {
            JOptionPane.showMessageDialog(null, "新增被投票者成功!");
            // 这里可以选择关闭界面，或者根据需求决定是否保留界面继续新增被投票者等操作，目前先注释掉关闭界面代码
            // dispose();
        } else {
            JOptionPane.showMessageDialog(null, "新增被投票者失败!");
        }
    }
}