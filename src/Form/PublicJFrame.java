package Form;

import java.awt.Color;
import java.awt.Image;
import javax.swing.JFrame;

public class PublicJFrame extends JFrame {
    /**
     * 构造方法：用于初始化基础框架，设置统一系统图标、背景颜色、可见性
     */
    PublicJFrame() {
        // 创建、设置界面框架的图标
        Image icon = new JFrame().getToolkit().getImage("C:\\Users\\34945\\Pictures\\Saved Pictures\\1.jpg");
        this.setIconImage(icon);
        // 设置框架内容面板的背景颜色
        this.getContentPane().setBackground(new Color(210, 242, 243));
        this.setVisible(true);// 设置框架可见
    }
}
