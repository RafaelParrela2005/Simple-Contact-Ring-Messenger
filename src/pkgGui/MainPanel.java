package pkgGui;

import javax.swing.*;
import java.awt.*;
import org.jdesktop.swingx.prompt.PromptSupport;

@SuppressWarnings("serial")
public class MainPanel extends JPanel {

    int prefWidth = 800;
    int prefHeight = 500;

    JButton addButton = new JButton("Salvar");
    JButton editButton = new JButton("Editar");
    JButton deleteButton = new JButton("Deletar");

    JTextField regIdTextField = new JTextField();
    JTextField regNameTextField = new JTextField();
    JTextField regEmailTextField = new JTextField();
    JTextField regTelephoneTextField = new JTextField();

    public MainPanel() {
        setPreferredSize(new Dimension(prefWidth, prefHeight));
        setLayout(null);

        addButton.setBounds(10, 10, 70, 30);
        editButton.setBounds(80, 10, 70, 30);
        deleteButton.setBounds(150, 10, 70, 30);

        regIdTextField.setBounds(10, 50, 50, 30);
        regNameTextField.setBounds(70, 50, 250, 30);
        regEmailTextField.setBounds(330, 50, 250, 30);
        regTelephoneTextField.setBounds(70, 90, 75, 30);

        PromptSupport.setPrompt("ID", regIdTextField);
        PromptSupport.setPrompt("Nome", regNameTextField);
        PromptSupport.setPrompt("E-mail", regEmailTextField);
        PromptSupport.setPrompt("Telefone", regTelephoneTextField);

        PromptSupport.setForeground(Color.GRAY, regIdTextField);
        PromptSupport.setForeground(Color.GRAY, regNameTextField);
        PromptSupport.setForeground(Color.GRAY, regEmailTextField);
        PromptSupport.setForeground(Color.GRAY, regTelephoneTextField);

        addButton.setToolTipText("Salvar o contato");
        editButton.setToolTipText("Editar o contato");
        deleteButton.setToolTipText("Deletar o contato");

        add(addButton);
        add(editButton);
        add(deleteButton);
        add(regIdTextField);
        add(regNameTextField);
        add(regEmailTextField);
        add(regTelephoneTextField);
    }
}
