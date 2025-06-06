package pkgMain;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainFrame {
	
	String appVersion = "0.1";
	String stageTitle = "SimpleCRM" + " - v" + appVersion;
	
	public MainFrame(Stage stage) {
		MainPanel mainPanel = new MainPanel();
	
	Scene scene = new Scene(mainPanel, 800, 500);
	
	stage.setTitle(stageTitle);
	stage.setScene(scene);
	stage.setResizable(false);
	stage.show();
	}	
}
