package pkgGui;

import javax.swing.*;

@SuppressWarnings("serial")
public class MainFrame extends JFrame {

    String appName = "SimpleCRM";
    String appVersion = "v0.1";
    String frameTitle = appName + " - " + appVersion;

    public MainFrame() {
        setTitle(frameTitle);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MainPanel mainPanel = new MainPanel();

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
    }
}
