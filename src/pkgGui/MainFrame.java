package pkgGui;

import org.jdesktop.swingx.*;

@SuppressWarnings("serial")
public class MainFrame extends JXFrame {

    String appName = "SimpleCRM";
    String appVersion = "v1.0";
    String frameTitle = appName + " - " + appVersion;

    public MainFrame() {
        setTitle(frameTitle);
        setResizable(false);
        setDefaultCloseOperation(JXFrame.EXIT_ON_CLOSE);

        MainPanel mainPanel = new MainPanel();

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
    }
}
