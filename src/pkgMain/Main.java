package pkgMain;

import javax.swing.UIManager;

import pkgGui.MainFrame;

public class Main {
    public static void main(String[] args) throws Exception {
    	
    	for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    	
        MainFrame mainFrame = new MainFrame();
        mainFrame.setVisible(true);
    }
}
