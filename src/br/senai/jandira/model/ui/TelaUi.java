package br.senai.jandira.model.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaUi extends Application{

    @Override
    public void start(Stage stage) throws Exception {
        //comfigurar tamanho tela
        stage.setWidth(600);
        stage.setHeight(500);
        stage.setResizable(false);
        stage.setTitle("Tabuada");

        //painel principal
        VBox root = new VBox();
        root.setStyle("-fx-background-color: #000000;");

        //Criamos a cena e colocamos o root dentro da cena
        Scene scene = new Scene(root);

        // o Header da tela
        VBox header = new VBox();
        header.setPrefHeight(100);
        header.setStyle("-fx-background-color: #fb1010;");
        //Label do header
        Label titulo = new Label("Tabuada");
        Label subTitulo = new Label("Tabuada");
        titulo.setText("Crie a tabuada que você quiser ");
        header.getChildren().addAll(titulo,subTitulo);


        //Grid formulario
        GridPane gridFormulario = new GridPane();
        gridFormulario.setPrefHeight(200);
        gridFormulario.setStyle("-fx-background-color: #3bd910;");

        //conteudo do grid
        Label lblmultiplicando1 = new Label("Multiplicando");
        TextField txtMultiplicando1 = new TextField();

        Label lblMultiplicando2 = new Label("menor Multiplicando");
        TextField txtMultiplicando2 = new TextField();

        Label lblMultiplicando3 = new Label("maior Multiplicando");
        TextField txtMultiplicando3 = new TextField();

        gridFormulario.add(lblmultiplicando1,0,0);
        gridFormulario.add(txtMultiplicando1,1,0);
        gridFormulario.add(lblMultiplicando2,0,1);
        gridFormulario.add(txtMultiplicando2,1,1);
        gridFormulario.add(lblMultiplicando3,0,2);
        gridFormulario.add(txtMultiplicando3,1,2);


        //Criar box botão
        HBox boxBotao = new HBox();
        boxBotao.setPrefHeight(100);
        boxBotao.setStyle("-fx-background-color: #ff9900;");
        //criar os botões
        Button botao = new Button("Botao");
        Button botao2 = new Button("Botao");
        Button botao3 = new Button("Botao");
        //adicionar botão
        boxBotao.getChildren().addAll(botao,botao2,botao3);


        //caixa de resutado
        VBox boxResultado = new VBox();
        boxResultado.setPrefHeight(200);
        boxResultado.setStyle("-fx-background-color: #005bff;");
        //criar a list viw
        Label resultado = new Label("Resultado");
        ListView listaTabuada = new ListView();
        //adicionar lista
        boxResultado.getChildren().addAll(resultado,listaTabuada);


        root.getChildren().add(header);
        root.getChildren().add(gridFormulario);
        root.getChildren().add(boxBotao);
        root.getChildren().add(boxResultado);
        stage.setScene(scene);
        stage.show();
    }
}
