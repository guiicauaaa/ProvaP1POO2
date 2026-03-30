package com.example.provap1poo2;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class MainApp extends Application {

    private ClienteService clienteService = new ClienteService();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cadastro de Clientes");

        // Layout Principal
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        // Campos de Entrada
        Label lblId = new Label("ID:");
        TextField txtId = new TextField();

        Label lblNome = new Label("Nome:");
        TextField txtNome = new TextField();

        Label lblEmail = new Label("Email:");
        TextField txtEmail = new TextField();

        // Botão Salvar
        Button btnSalvar = new Button("Salvar Cliente");

        // Adicionando os componentes no Grid
        grid.add(lblId, 0, 0);
        grid.add(txtId, 1, 0);
        grid.add(lblNome, 0, 1);
        grid.add(txtNome, 1, 1);
        grid.add(lblEmail, 0, 2);
        grid.add(txtEmail, 1, 2);
        grid.add(btnSalvar, 1, 3);

        // Ação do Botão
        btnSalvar.setOnAction(event -> {
            String idStr = txtId.getText().trim();
            String nome = txtNome.getText().trim();
            String email = txtEmail.getText().trim();

            // Validação Extra (1): Campos não podem estar vazios
            if (idStr.isEmpty() || nome.isEmpty() || email.isEmpty()) {
                mostrarAlerta(Alert.AlertType.WARNING, "Aviso", "Todos os campos devem ser preenchidos.");
                return;
            }

            try {
                // Validação Extra (1): ID deve ser número
                int id = Integer.parseInt(idStr);

                // Requisito 2: Criar objeto e salvar
                Cliente novoCliente = new Cliente(id, nome, email);
                clienteService.salvarCliente(novoCliente);

                // Validação Extra (2): Mensagem de sucesso
                mostrarAlerta(Alert.AlertType.INFORMATION, "Sucesso", "Cliente cadastrado com sucesso!");

                // Limpa os campos após salvar
                txtId.clear();
                txtNome.clear();
                txtEmail.clear();

            } catch (NumberFormatException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Erro", "O campo ID deve conter apenas números inteiros.");
            } catch (Exception ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Erro", ex.getMessage());
            }
        });

        Scene scene = new Scene(grid, 350, 250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Método utilitário para exibir os alertas na tela
    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensagem) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}