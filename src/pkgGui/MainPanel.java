package pkgGui;

import java.awt.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.Timer;

import org.jdesktop.swingx.*;
import org.jdesktop.swingx.decorator.HighlighterFactory;
import org.jdesktop.swingx.prompt.PromptSupport;

import pkgDao.DataHandler;
import pkgModel.Contact;

@SuppressWarnings("serial")
public class MainPanel extends JXPanel {

    int prefWidth = 800;
    int prefHeight = 500;
    
    boolean isSearchActive = false;

    private final DataHandler dataHandler = new DataHandler();
    
    JXButton clearButton = new JXButton("Limpar");
    JXButton addButton = new JXButton("Adicionar");
    JXButton editButton = new JXButton("Editar");
    JXButton deleteButton = new JXButton("Deletar");
    JXButton refreshButton = new JXButton("Atualizar");

    JXTextField regIdTextField = new JXTextField();
    JXTextField regNameTextField = new JXTextField();
    JXTextField regEmailTextField = new JXTextField();
    JXTextField regTelephoneTextField = new JXTextField();
    
    JXTable contactTable;
    DefaultTableModel tableModel;
    String[] cols = {"ID", "Nome", "E-mail", "Telefone"};
    JScrollPane scrollPane = new JScrollPane(contactTable);
    
    String[] searchCols = {"Todos", "ID", "Nome", "E-mail", "Telefone"};
    JComboBox<String> colComboBox = new JComboBox<>(searchCols);
    
    JXSearchField searchField = new JXSearchField();

    @SuppressWarnings("unused")
	public MainPanel() {
        setPreferredSize(new Dimension(prefWidth, prefHeight));
        setLayout(null);
        setOpaque(true);
        setBackground(new Color(220, 220, 220));
        
        clearButton.setBounds(10, 10, 70, 30);
        addButton.setBounds(80, 10, 90, 30);
        editButton.setBounds(170, 10, 80, 30);
        deleteButton.setBounds(250, 10, 80, 30);
        refreshButton.setBounds(480, 260, 90, 25);

        clearButton.setToolTipText("Limpa os campos de dados");
        addButton.setToolTipText("Adicionar contato");
        editButton.setToolTipText("Editar contato");
        deleteButton.setToolTipText("Deletar contato selecionado");
        refreshButton.setToolTipText("Atualiza manualmente a tabela");;
        
        addButton.addActionListener(e -> {
            String name = regNameTextField.getText().trim();
            String email = regEmailTextField.getText().trim();
            String phone = regTelephoneTextField.getText().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                DialogUtils.showWarning("Preencha todos os campos obrigatórios!");
                return;
            }

            if (dataHandler.emailExists(email)) {
                DialogUtils.showWarning("Este e-mail já está cadastrado!");
                return;
            }

            int userAnswer = DialogUtils.showConfirm("Deseja realmente adicionar este contato?", "Confirmação");

            if (userAnswer == JOptionPane.YES_OPTION) {
                Contact contact = new Contact(name, email, phone);
                boolean success = dataHandler.addData(contact);

                if (success) {
                    DialogUtils.showSuccess("Contato adicionado com sucesso!");
                    updateTable();
                    clearTextfields();
                } else {
                    DialogUtils.showError("Erro ao adicionar contato.");
                }
            } else {
                DialogUtils.showInfo("Operação de adição cancelada pelo usuário.");
            }
        });
        
        editButton.addActionListener(e -> {
            String idText = regIdTextField.getText().trim();
            String name = regNameTextField.getText().trim();
            String email = regEmailTextField.getText().trim();
            String phone = regTelephoneTextField.getText().trim();

            if (idText.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                DialogUtils.showWarning("Todos os campos devem estar preenchidos para edição!");
                return;
            }

            int userAnswer = DialogUtils.showConfirm("Deseja realmente editar este contato?", "Alerta");

            if (userAnswer == JOptionPane.YES_OPTION) {
                try {
                    int id = Integer.parseInt(idText);
                    Contact contact = new Contact(id, name, email, phone);
                    boolean success = dataHandler.editData(contact);

                    if (success) {
                        DialogUtils.showSuccess("Contato editado com sucesso!");
                        updateTable();
                        clearTextfields();
                    } else {
                        DialogUtils.showError("Erro ao editar contato.");
                    }
                } catch (NumberFormatException ex) {
                    DialogUtils.showError("ID inválido.");
                }
            } else {
                DialogUtils.showError("Operação de edição cancelada pelo usuário.");
            }
        });

        deleteButton.addActionListener(e -> {
            String idText = regIdTextField.getText().trim();

            if (idText.isEmpty()) {
                DialogUtils.showWarning("Informe o ID do contato a ser deletado!");
                return;
            }

            int userAnswer = DialogUtils.showConfirm("Deseja realmente excluir este contato?", "Alerta");

            if (userAnswer == JOptionPane.YES_OPTION) {
                try {
                    int id = Integer.parseInt(idText);
                    boolean success = dataHandler.deleteData(id);

                    if (success) {
                        DialogUtils.showSuccess("Contato excluído com sucesso!");
                        updateTable();
                        clearTextfields();
                    } else {
                        DialogUtils.showError("Erro ao excluir contato.");
                    }
                } catch (NumberFormatException ex) {
                    DialogUtils.showError("ID inválido.");
                }
            } else {
                DialogUtils.showError("Operação de exclusão cancelada pelo usuário.");
            }
        });

       
        refreshButton.addActionListener(e -> {
            updateTable();
            isSearchActive = false;
        });
        
        regIdTextField.setBounds(10, 50, 50, 30);
        regNameTextField.setBounds(70, 50, 250, 30);
        regEmailTextField.setBounds(330, 50, 250, 30);
        regTelephoneTextField.setBounds(590, 50, 110, 30);

        PromptSupport.setPrompt("ID", regIdTextField);
        PromptSupport.setPrompt("Nome", regNameTextField);
        PromptSupport.setPrompt("E-mail", regEmailTextField);
        PromptSupport.setPrompt("Telefone", regTelephoneTextField);
        
        regIdTextField.setEnabled(false);
        
        regIdTextField.setToolTipText(null);
        regNameTextField.setToolTipText(null);
        regEmailTextField.setToolTipText(null);
        regTelephoneTextField.setToolTipText(null);
        
        PromptSupport.setForeground(Color.GRAY, regIdTextField);
        PromptSupport.setForeground(Color.GRAY, regNameTextField);
        PromptSupport.setForeground(Color.GRAY, regEmailTextField);
        PromptSupport.setForeground(Color.GRAY, regTelephoneTextField);

        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        contactTable = new JXTable(tableModel);
	    contactTable.setColumnControlVisible(true);
	    contactTable.setHighlighters(HighlighterFactory.createSimpleStriping());
	    
	    contactTable.getColumnModel().getColumn(0).setPreferredWidth(50);   // ID
	    contactTable.getColumnModel().getColumn(1).setPreferredWidth(200);  // Nome
	    contactTable.getColumnModel().getColumn(2).setPreferredWidth(250);  // E-mail
	    contactTable.getColumnModel().getColumn(3).setPreferredWidth(150);  // Telefone

	    contactTable.getSelectionModel().addListSelectionListener(event -> {
	        if (!event.getValueIsAdjusting()) {
	        	getSelectedData();
	        }
	    });

	    
	    scrollPane = new JScrollPane(contactTable);
	    scrollPane.setBounds(10, 290, 780, 200);
        
        searchField.setPrompt("Pesquisar...");
        searchField.setToolTipText(null);
        searchField.setBounds(10, 260, 300, 25);
        searchField.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                    String texto = searchField.getText().trim();
                    String selectedColumn = colComboBox.getSelectedItem().toString();
                    if(!isSearchActive) {
                    	isSearchActive = true;
                    }

                    List<Contact> searchResult = new ArrayList<>();

                    if (selectedColumn.equals("Todos")) {
                        searchResult = dataHandler.getAllContacts();
                        isSearchActive = false;
                    } else if (texto.isEmpty()) {
                        DialogUtils.showWarning("A barra de pesquisas deve conter um alvo!");
                        return;
                    } else {
                        switch (selectedColumn) {
                            case "ID":
                                searchResult = dataHandler.searchContacts("id", texto);
                                break;
                            case "Nome":
                                searchResult = dataHandler.searchContacts("name", texto);
                                break;
                            case "E-mail":
                                searchResult = dataHandler.searchContacts("email", texto);
                                break;
                            case "Telefone":
                                searchResult = dataHandler.searchContacts("telephone", texto);
                                break;
                            default:
                                DialogUtils.showError("Coluna de pesquisa inválida!");
                                return;
                        }
                    }

                    if (searchResult.isEmpty()) {
                        DialogUtils.showError("Nenhum contato encontrado para os critérios de busca informados.");
                        return;
                    }

                    updateTableWith(searchResult);
                }
            }
        });             
        
        colComboBox.setBounds(320, 260, 150, 25);
        
        add(clearButton);
        add(addButton);
        add(editButton);
        add(deleteButton);
        add(refreshButton);
        
        add(regIdTextField);
        add(regNameTextField);
        add(regEmailTextField);
        add(regTelephoneTextField);
        
        add(searchField);
        add(scrollPane);
        add(colComboBox);
        
        updateSystem();
        if(!isSearchActive) {
        	Timer timer = new Timer(10000, e -> updateSystem()); //10s
        	timer.start();
        }
    }
    
    private void clearTextfields() {
    	regIdTextField.setText("");
    	regNameTextField.setText("");
    	regEmailTextField.setText("");
    	regTelephoneTextField.setText("");
    	contactTable.clearSelection();
    }
    
    private void updateTable() {
        tableModel.setRowCount(0);
        for (Contact c : dataHandler.getAllContacts()) {
            Object[] row = {c.getContactId(), c.getContactName(), c.getContactEmailAddress(), c.getContactTelephoneNumber()};
            tableModel.addRow(row);
        }
    }
    
    private void updateTableWith(List<Contact> contacts) {
        tableModel.setRowCount(0);
        isSearchActive = true;
        for (Contact c : contacts) {
            Object[] row = {
                c.getContactId(),
                c.getContactName(),
                c.getContactEmailAddress(),
                c.getContactTelephoneNumber()
            };
            tableModel.addRow(row);
        }
    }
    
    private void updateSystem() {
    	if(!isSearchActive ) {
    		updateTable();
    	}   	
    }

    private void getSelectedData() {
        int selectedRow = contactTable.getSelectedRow();

        if (selectedRow != -1) {
            int modelRow = contactTable.convertRowIndexToModel(selectedRow);
            if (modelRow >= 0 && modelRow < tableModel.getRowCount()) {
                Object id = tableModel.getValueAt(modelRow, 0);
                Object name = tableModel.getValueAt(modelRow, 1);
                Object email = tableModel.getValueAt(modelRow, 2);
                Object phone = tableModel.getValueAt(modelRow, 3);

                regIdTextField.setText(id != null ? id.toString() : "");
                regNameTextField.setText(name != null ? name.toString() : "");
                regEmailTextField.setText(email != null ? email.toString() : "");
                regTelephoneTextField.setText(phone != null ? phone.toString() : "");
                return;
            }
        }
    }

}
