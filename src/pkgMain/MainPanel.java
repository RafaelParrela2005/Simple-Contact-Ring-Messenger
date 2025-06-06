package pkgMain;

import javafx.scene.control.Button;
import javafx.scene.layout.Pane;

public class MainPanel extends Pane {
	
	Button btn = new Button("Clique Aqui!");
	
	public MainPanel() {
		
		btn.setLayoutX(10);
		btn.setLayoutY(10);
		
		getChildren().add(btn);
	}
}
