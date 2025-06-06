package pkgMain;

import java.io.IOException;
import java.net.ServerSocket;
import pkgDao.DataHandler;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import pkgGui.MainFrame;

public class Main {
    public static void main(String[] args) throws Exception {
    	
    	if(SingleInstanceGuard.isAlreadyRunning(9999)) {
    		JOptionPane.showMessageDialog(null, "O programa já está rodando neste computador.",
    				"Erro", JOptionPane.ERROR_MESSAGE);
    		
    		System.exit(0);
    	}
    	
    	for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    	
    	DataHandler dataHandler = new DataHandler();
    	dataHandler.createDataTable();
        MainFrame mainFrame = new MainFrame();
        mainFrame.setVisible(true);
    }
}

class SingleInstanceGuard {
    @SuppressWarnings("unused")
	private static ServerSocket lockSocket;

    public static boolean isAlreadyRunning(int port) {
        try {
            lockSocket = new ServerSocket(port);
            return false;
        } catch (IOException e) {
            return true;
        }
    }
}