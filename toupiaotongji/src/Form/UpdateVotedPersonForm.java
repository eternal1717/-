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

// `UpdateVotedPersonForm`类用于创建一个更新被投票者信息的图形界面，用户输入要更新的被投票者编号、新姓名，点击更新按钮执行更新操作
// 该类继承自 `PublicJFrame`（其会为界面设置统一的图标、背景颜色等公共属性），主要负责构建用于更新被投票者信息的交互界面，以及处理将用户输入的更新信息保存到数据库中，对相应被投票者记录进行更新的相关业务逻辑。

public class UpdateVotedPersonForm extends PublicJFrame {

    // 定义用于输入要更新的被投票者编号的文本框
    // 此文本框供用户输入想要更新信息的被投票者在数据库中的编号，后续会获取该文本框中的内容进行合法性验证，然后依据编号查找对应的被投票者记录，并进行相应的信息更新操作。
    private JTextField tf_id;

    // 定义用于输入新的被投票者姓名的文本框
    // 用户通过这个文本框输入更新后的被投票者姓名信息，后续代码会获取该文本框中的内容进行必要处理（如去除空格等），并将其更新到数据库中对应被投票者的记录里，实现姓名信息的更新。
    private JTextField tf_newName;

    // 定义更新按钮，点击可执行更新被投票者信息操作
    // 当用户在界面中填写好要更新的被投票者编号和新姓名后，点击此按钮将触发更新被投票者信息的业务逻辑，把用户输入的更新信息传递给相应的数据访问方法，进而更新数据库中对应的被投票者记录。
    private JButton bt_update;

    // 定义关闭按钮，点击可关闭当前更新被投票者信息界面
    // 方便用户在完成更新操作或者不想继续当前更新操作时，能够快速关闭当前界面，释放其所占用的系统资源，提升用户操作的便捷性以及系统资源的利用效率。
    private JButton bt_close;

    UpdateVotedPersonForm() {
        // 设置“更新被投票者信息”界面的基本属性，如标题、大小、是否可调整大小以及在屏幕中的位置
        // 设置界面的标题为“--更新被投票者信息--”，清晰地告知用户此界面的功能是用于更新被投票者相关信息，便于用户识别操作。
        setTitle("--更新被投票者信息--");
        // 设置界面的大小为宽 380 像素，高 260 像素，确定了界面在屏幕上显示的初始尺寸，该尺寸可根据实际的组件布局美观性以及用户操作便利性等需求进行适当调整。
        setSize(380, 260);
        // 设置界面不可调整大小，确保界面布局的稳定性，避免用户随意改变窗口大小导致界面上的组件显示混乱等问题，不过也可根据实际情况决定是否允许用户调整界面大小。
        setResizable(false);
        // 设置界面在屏幕中居中显示，通过传入 `null` 参数让系统自动计算合适的位置，使界面呈现更加美观、符合用户操作习惯，提升用户体验。
        setLocationRelativeTo(null);
        // 获取当前框架的内容面板，并设置其布局管理器为 `null`，即采用绝对布局方式，这样后续可以精确地指定每个组件在界面中的位置和大小，不过使用绝对布局需要开发者更细致地规划组件的坐标等参数，以保障界面布局合理有序。
        this.getContentPane().setLayout(null);

        // 创建显示“请输入要更新的被投票者编号:”的标签，并设置其在界面中的位置和大小
        // 创建一个 `JLabel` 用于提示用户在对应的文本框中输入要更新的被投票者编号信息，通过 `setBounds` 方法结合 `Rectangle` 参数来明确其在界面中的坐标位置（横坐标、纵坐标、宽度、高度），使得标签能准确显示在期望的引导用户输入编号的位置上。
        JLabel lb_id = new JLabel("请输入要更新的被投票者编号:");
        lb_id.setBounds(new Rectangle(50, 50, 200, 25));
        add(lb_id);

        // 创建要更新的被投票者编号文本框，并设置其在界面中的位置和大小
        // 创建用于接收用户输入要更新的被投票者编号的文本框，同样利用 `setBounds` 方法按照设定的坐标位置和大小将其显示在界面上，使其与前面的提示标签相对应，方便用户准确输入编号信息。
        tf_id = new JTextField();
        tf_id.setBounds(new Rectangle(200, 50, 110, 25));
        add(tf_id);

        // 创建显示“请输入新的被投票者姓名:”的标签，并设置其在界面中的位置和大小
        // 生成一个标签提示用户在此处对应的文本框中输入新的被投票者姓名信息，按照指定的坐标位置在界面中展示出来，让用户清楚知晓需要输入的内容要求。
        JLabel lb_newName = new JLabel("请输入新的被投票者姓名:");
        lb_newName.setBounds(new Rectangle(50, 90, 200, 25));
        add(lb_newName);

        // 创建新的被投票者姓名文本框，并设置其在界面中的位置和大小
        // 创建用于输入新的被投票者姓名的文本框，按照指定位置和大小显示在界面上，便于用户进行姓名输入操作，后续会获取该文本框中的内容用于更新数据库中对应被投票者的姓名信息。
        tf_newName = new JTextField();
        tf_newName.setBounds(new Rectangle(200, 90, 110, 25));
        add(tf_newName);

        // 创建更新按钮，并设置其在界面中的位置和大小
        // 创建一个按钮用于触发更新被投票者信息的操作，按照指定的坐标位置放置在界面中，用户填写完要更新的编号和新姓名后，点击此按钮来执行核心的更新业务逻辑。
        bt_update = new JButton("更新");
        bt_update.setBounds(new Rectangle(100, 170, 80, 25));
        // 为更新按钮添加单击事件监听器，点击时调用update_actionPerformed方法
        // 通过添加事件监听器，将按钮的点击动作与具体的业务处理方法关联起来，当用户点击更新按钮时，会自动执行 `update_actionPerformed` 方法中的逻辑，来处理将用户输入的更新信息保存到数据库中，对相应被投票者记录进行更新的相关操作。
        bt_update.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                update_actionPerformed();
            }
        });
        add(bt_update);

        // 创建关闭按钮，并设置其在界面中的位置和大小
        // 创建关闭按钮以便用户能够随时关闭当前更新被投票者信息的界面，按照设定的坐标位置显示在界面中，提高用户操作的灵活性，方便用户在不需要继续更新操作时快速关闭窗口。
        bt_close = new JButton("关闭");
        bt_close.setBounds(new Rectangle(200, 170, 80, 25));
        // 为关闭按钮添加单击事件监听器，点击时关闭当前更新被投票者信息界面
        // 当用户点击关闭按钮时，调用 `dispose` 方法来关闭当前窗口，释放该窗口占用的系统资源，如内存等，避免资源浪费，优化系统的性能表现。
        bt_close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        add(bt_close);
    }

    /**
     * 成员方法： "更新"按钮的事件响应方法，用于获取界面输入的信息，验证后调用 VotedPersonDao 的方法更新对应被投票者信息
     * 此方法是整个更新被投票者信息操作的核心业务逻辑处理部分，负责收集用户在界面上输入的要更新的被投票者编号和新姓名信息，进行必要的合法性验证，然后通过查询原被投票者信息、创建更新后的对象并调用相应数据访问方法，将更新后的信息保存到数据库中，最后根据更新操作的结果给用户相应的提示反馈。
     */
    void update_actionPerformed() {
        // 获取要更新的被投票者编号文本框中输入的编号，转换为整数（这里需要添加更完善的错误处理，比如确保输入的是合法数字等）
        // 尝试将用户在被投票者编号文本框中输入的内容转换为整数类型，因为数据库中存储的被投票者编号通常是以整数形式存在的，且作为唯一标识被投票者记录的关键信息。目前代码只是简单进行转换，如果输入内容不符合整数格式会抛出异常，后续需要更完善的错误提示和处理逻辑，例如提示用户重新输入合法数字等操作，以增强程序应对异常输入的能力。
        int in_id;
        try {
            in_id = Integer.parseInt(tf_id.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "被投票者编号必须为整数，请重新输入！");
            tf_id.requestFocus();
            return;
        }

        // 获取新的被投票者姓名文本框中输入的姓名，并去除前后空格，转换为字符串类型
        // 通过调用文本框的 `getText` 方法获取用户输入的新姓名内容，再使用 `trim` 方法去除可能存在的前后空格，得到干净、符合预期格式的新姓名字符串，方便后续的验证和数据库更新操作。
        String in_newName = tf_newName.getText().trim();

        // 判断姓名是否为空，如果为空则弹出提示框告知用户，并将焦点设置到姓名文本框
        // 进行基本的合法性验证，确保新的被投票者姓名不能为空，若为空则弹出提示框告知用户需要输入相应信息，并将焦点设置到姓名文本框，方便用户直接进行输入操作，提高用户体验以及保证输入数据的合法性。
        if (in_newName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "新的被投票者姓名不允许为空！");
            tf_newName.requestFocus();
            return;
        }

        // 通过编号先查询出原被投票者对象（这里可用于后续扩展更多复杂逻辑，比如记录原信息用于日志等，目前简单查询验证是否存在）
        // 通过调用 `VotedPersonDao` 类中的 `getById` 方法，根据获取并验证后的被投票者编号，从数据库中查询对应的原被投票者对象，一方面可以验证要更新的被投票者是否确实存在，另一方面这个原对象信息在后续扩展功能时（比如记录修改前后的对比信息用于日志记录等情况）可能会有用处，目前主要用于简单验证是否存在。
        VotedPerson oldVotedPerson = VotedPersonDao.getById(in_id);
        if (oldVotedPerson == null) {
            JOptionPane.showMessageDialog(null, "要更新的被投票者不存在，请确认编号是否正确！");
            return;
        }

        // 创建新的 VotedPerson 对象，设置更新后的编号和姓名（假设目前只更新姓名，可按需扩展更多属性设置）
        // 创建一个新的 `VotedPerson` 对象，用于封装更新后的被投票者信息，目前仅设置了编号（保持与要更新的原对象编号一致）和新的姓名信息（通过前面获取并验证后的 `in_newName` 设置），后续可根据实际需求扩展代码，比如添加更新其他属性（如票数等）的相关操作，以便更全面地更新被投票者信息。
        VotedPerson updatedVotedPerson = new VotedPerson();
        updatedVotedPerson.setId(in_id);
        updatedVotedPerson.setName(in_newName);

        // 调用 VotedPersonDao 的 updateById 方法更新对应被投票者信息，根据返回值判断更新是否成功
        // 通过调用 `VotedPersonDao` 类中的 `updateById` 方法，将封装好更新信息的 `VotedPerson` 对象传递给数据访问层，尝试将更新后的被投票者信息保存到数据库中对应的记录里，然后根据 `updateById` 方法返回的影响行数来判断更新操作是否成功，进而给用户相应的提示信息，告知更新操作的结果。
        int i = VotedPersonDao.updateById(updatedVotedPerson);
        if (i == 1) {
            JOptionPane.showMessageDialog(null, "更新被投票者信息成功!");
            // 这里可以选择关闭界面，或者根据需求决定是否保留界面继续执行更新操作等，目前先注释掉关闭界面代码
            // dispose();
        } else {
            JOptionPane.showMessageDialog(null, "更新被投票者信息失败!");
        }
    }
}