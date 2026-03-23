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

// `DeleteVotedPersonForm`类用于创建一个删除被投票者的图形界面，用户在界面中输入要删除的被投票者编号，点击删除按钮执行删除操作
// 该类继承自 `PublicJFrame`（虽然不清楚 `PublicJFrame` 的具体实现细节，但可推测它是对常规 `JFrame` 做了一些通用设置或者扩展），主要负责构建用于删除被投票者信息的交互界面，并处理将用户输入的编号对应的被投票者信息从数据库中删除的相关业务逻辑。
public class DeleteVotedPersonForm extends PublicJFrame {

    // 定义用于输入要删除的被投票者编号的文本框
    // 此文本框供用户输入想要删除的被投票者在数据库中的编号信息，后续会获取该文本框中的内容进行合法性验证，然后传递给相应的数据访问方法来执行删除操作。
    private JTextField tf_id;

    // 定义删除按钮，点击可执行删除被投票者操作
    // 当用户在界面中输入了要删除的被投票者编号后，点击此按钮将触发删除被投票者信息的业务逻辑，通过调用相关数据访问方法，从数据库中删除对应编号的被投票者记录。
    private JButton bt_delete;

    // 定义关闭按钮，点击可关闭当前删除被投票者界面
    // 方便用户在完成删除操作或者不想继续当前删除操作时，能够快速关闭当前界面，释放其所占用的系统资源，提升用户操作的便捷性以及系统资源的利用效率。
    private JButton bt_close;

    DeleteVotedPersonForm() {
        // 设置“删除被投票者”界面的基本属性，如标题、大小、是否可调整大小以及在屏幕中的位置
        // 设置界面的标题为“--删除被投票者--”，清晰明确地告知用户此界面的功能是用于删除被投票者相关信息，便于用户快速识别和操作。
        setTitle("--删除被投票者--");
        // 设置界面的大小为宽 380 像素，高 260 像素，确定了界面在屏幕上显示的初始尺寸，该尺寸可根据实际的组件布局美观性以及用户操作便利性等需求进行适当调整。
        setSize(380, 260);
        // 设置界面不可调整大小，确保界面布局的稳定性，避免用户随意改变窗口大小导致界面上的组件显示混乱等问题，不过也可根据实际情况决定是否允许用户调整界面大小。
        setResizable(false);
        // 设置界面在屏幕中居中显示，通过传入 `null` 参数让系统自动计算合适的位置，使界面呈现更加美观、符合用户操作习惯，提升用户体验。
        setLocationRelativeTo(null);
        // 获取当前框架的内容面板，并设置其布局管理器为 `null`，即采用绝对布局方式，这样开发者可以精确地指定每个组件在界面中的位置和大小，不过使用绝对布局需要更细致地规划组件的坐标等参数，以保障界面布局合理有序。
        this.getContentPane().setLayout(null);

        // 创建显示“请输入要删除的被投票者编号:”的标签，并设置其在界面中的位置和大小
        // 创建一个 `JLabel` 用于提示用户在对应的文本框中输入要删除的被投票者编号信息，通过 `setBounds` 方法结合 `Rectangle` 参数来明确其在界面中的坐标位置（横坐标、纵坐标、宽度、高度），使得标签能准确显示在期望的引导用户输入的位置上。
        JLabel lb_id = new JLabel("请输入要删除的被投票者编号:");
        lb_id.setBounds(new Rectangle(80, 50, 200, 25));
        add(lb_id);

        // 创建要删除的被投票者编号文本框，并设置其在界面中的位置和大小
        // 创建用于接收用户输入要删除的被投票者编号的文本框，同样利用 `setBounds` 方法按照设定的坐标位置和大小将其显示在界面上，使其与前面的提示标签相对应，方便用户准确输入编号信息。
        tf_id = new JTextField();
        tf_id.setBounds(new Rectangle(300, 50, 110, 25));
        add(tf_id);

        // 创建删除按钮，并设置其在界面中的位置和大小
        // 创建一个按钮用于触发删除被投票者信息的操作，按照指定的坐标位置放置在界面中，用户在文本框中输入完要删除的被投票者编号后，点击此按钮来执行核心的删除业务逻辑。
        bt_delete = new JButton("删除");
        bt_delete.setBounds(new Rectangle(100, 170, 80, 25));
        // 为删除按钮添加单击事件监听器，点击时调用 delete_actionPerformed 方法
        // 通过添加事件监听器，将按钮的点击动作与具体的业务处理方法关联起来，当用户点击删除按钮时，会自动执行 `delete_actionPerformed` 方法中的逻辑，来处理根据输入编号删除相应被投票者信息的相关操作。
        bt_delete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                delete_actionPerformed();
            }
        });
        add(bt_delete);

        // 创建关闭按钮，并设置其在界面中的位置和大小
        // 创建关闭按钮以便用户能够随时关闭当前删除被投票者的界面，按照设定的坐标位置显示在界面中，提高用户操作的灵活性，方便用户在不需要继续操作时快速关闭窗口。
        bt_close = new JButton("关闭");
        bt_close.setBounds(new Rectangle(200, 170, 80, 25));
        // 为关闭按钮添加单击事件监听器，点击时关闭当前界面（释放资源）
        // 当用户点击关闭按钮时，调用 `dispose` 方法来关闭当前窗口，释放该窗口占用的系统资源，如内存等，避免资源浪费，优化系统的性能表现。
        bt_close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        add(bt_close);
    }

    /**
     * 成员方法： "删除"按钮的事件响应方法，用于获取界面输入的信息，验证后调用 VotedPersonDao 的方法删除对应被投票者信息
     * 此方法是整个删除被投票者操作的核心业务逻辑处理部分，负责收集用户在界面上输入的要删除的被投票者编号信息，进行必要的合法性验证，然后通过调用 `VotedPersonDao` 类的相关方法从数据库中删除对应编号的被投票者记录，并根据删除操作的结果给用户相应的提示反馈。
     */
    void delete_actionPerformed() {
        // 获取要删除的被投票者编号文本框中输入的编号，转换为整数（这里需要添加更完善的错误处理，比如确保输入的是合法数字等）
        // 尝试将用户在被投票者编号文本框中输入的内容转换为整数类型，因为数据库中存储的被投票者编号通常是以整数形式存在的，且作为唯一标识被投票者记录的关键信息。目前代码只是简单进行转换，如果输入内容不符合整数格式会抛出异常，后续需要更完善的错误提示和处理逻辑，例如提示用户重新输入合法数字等操作，以增强程序应对异常输入的能力。
        int in_id;
        try {
            in_id = Integer.parseInt(tf_id.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "被投票者编号必须为整数，请重新输入！");
            tf_id.requestFocus();
            return;
        }

        // 调用 VotedPersonDao 的 deleteById 方法删除对应被投票者信息，根据返回值判断删除是否成功
        // 通过调用 `VotedPersonDao` 类中的 `deleteById` 方法，将获取并验证后的被投票者编号传递给数据访问层，尝试从数据库的 `Voted_person` 表中删除对应编号的被投票者记录，然后根据 `deleteById` 方法返回的影响行数来判断删除操作是否成功，进而给用户相应的提示信息，告知删除操作的结果。
        int i = VotedPersonDao.deleteById(in_id);
        if (i == 1) {
            JOptionPane.showMessageDialog(null, "删除被投票者成功!");
            // 这里可以选择关闭界面，或者根据需求决定是否保留界面继续执行删除操作等，目前先注释掉关闭界面代码
            // dispose();
        } else {
            JOptionPane.showMessageDialog(null, "删除被投票者失败!");
        }
    }
}