package Form;

import java.awt.Color;
import java.awt.Toolkit;
import javax.swing.JFrame;
import javax.swing.JPanel;

// 作为其他界面类的基类，统一设置一些界面的公共属性，如图标、背景颜色等
public class PublicJFrame extends JFrame {
    public PublicJFrame() {
        // 设置界面图标（假设图标文件路径正确且存在）
        setIconImage(Toolkit.getDefaultToolkit().getImage("images/icon.png"));

        // 设置内容面板背景颜色为默认颜色（这里可以根据实际需求调整默认值，当前保持默认白色）
        JPanel contentPane = (JPanel) getContentPane();
        contentPane.setBackground(Color.WHITE);

        // 设置界面初始可见
        setVisible(true);
    }
}