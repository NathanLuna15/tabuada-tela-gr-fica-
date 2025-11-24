package br.senai.jandira.model.ui;

import br.senai.jandira.model.tabuada;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TelaUi extends Application{

    @Override
    public void start(Stage stage) throws Exception {
        //comfigurar tamanho tela
        stage.setHeight(600);
        stage.setWidth(500);
        stage.setResizable(false);
        stage.setTitle("Tabuada");

        //painel principal
        VBox root = new VBox();
        root.setStyle("-fx-background-color: #16ae08;");

        //Criamos a cena e colocamos o root dentro da cena
        Scene scene = new Scene(root);

        // o Header da tela
        VBox header = new VBox();
       // header.setPrefHeight(100);
        header.setStyle("-fx-background-color: #3bd910;;");
        //Label do header
        Label titulo = new Label("Tabuada");
        titulo.setStyle("-fx-text-fill: white;");
        titulo.setStyle("-fx-font-size: 30;");
        titulo.setPadding(new Insets(10));
        Label subTitulo = new Label();
        subTitulo.setText("Crie a tabuada que você quiser ");
        subTitulo.setStyle("--body-background-color:  #ffffff");
        subTitulo.setPadding(new Insets(0, 0, 8, 8));
        header.getChildren().addAll(titulo,subTitulo);


        //Grid formulario
        GridPane gridFormulario = new GridPane();
        gridFormulario.setStyle("-fx-background-color: #2ca60c;");

        //conteudo do grid
        gridFormulario.setVgap(10);
        gridFormulario.setHgap(10);
        gridFormulario.setPadding(new Insets(8, 0, 8, 8));

        Label lblmultiplicando1 = new Label("Multiplicando:");
        TextField txtMultiplicando = new TextField();

        Label lblMultiplicando2 = new Label("menor Multiplicador:");
        TextField txtMenorMultiplicador = new TextField();

        Label lblMultiplicando3 = new Label("maior Multiplicador:");
        TextField txtMaiorMultiplicador = new TextField();

        gridFormulario.add(lblmultiplicando1,0,0);
        gridFormulario.add(txtMultiplicando,1,0);
        gridFormulario.add(lblMultiplicando2,0,1);
        gridFormulario.add(txtMenorMultiplicador,1,1);
        gridFormulario.add(lblMultiplicando3,0,2);
        gridFormulario.add(txtMaiorMultiplicador,1,2);

        //Criar box botão
        Pane paneBotao = new Pane();
        paneBotao.setPadding(new Insets(16, 0, 16, 8));
        HBox boxBotao = new HBox();
        boxBotao.setPrefHeight(200);
        boxBotao.setStyle("-fx-background-color: #16ae08;");
        boxBotao.setSpacing(25);
        paneBotao.getChildren().addAll(boxBotao);
        //criar os botões
        Button botaoCalcular = new Button("Calcular");
        botaoCalcular.setPrefHeight(50);
        botaoCalcular.setPrefWidth(70);
        Button botaoLinpar = new Button("linpar");
        botaoLinpar.setPrefHeight(50);
        botaoLinpar.setPrefWidth(70);
        Button botaoSair = new Button("Sair");
        botaoSair.setPrefHeight(50);
        botaoSair.setPrefWidth(70);

        //adicionar botão
        boxBotao.getChildren().addAll(botaoCalcular,botaoLinpar,botaoSair);

        //caixa de resutado
        VBox boxResultado = new VBox();
        boxResultado.setStyle("-fx-background-color: #2ca60c;");

        //criar a list viw
        Label resultado = new Label("Resultado");
        ListView listaTabuada = new ListView();
        resultado.setPadding(new Insets(8, 8, 8, 8));
        listaTabuada.setPadding(new Insets(8, 8, 8, 8));


        //adicionar lista
        boxResultado.getChildren().addAll(resultado,listaTabuada);


        root.getChildren().add(header);
        root.getChildren().add(gridFormulario);
        root.getChildren().add(paneBotao);
        root.getChildren().add(boxResultado);
        stage.setScene(scene);
        stage.show();


        botaoCalcular.setOnAction(e -> {
            tabuada taboada = new tabuada();

            taboada.mutiplicando =
                    Integer.parseInt(txtMultiplicando.getText());

            taboada.mutiplicadorInicial =
                    Integer.parseInt(txtMenorMultiplicador.getText());

            taboada.mutiplicadorFinal=
                    Integer.parseInt(txtMaiorMultiplicador.getText());


            String[] resutado = taboada.Calculo();
            listaTabuada.getItems().addAll(resutado);


            //gravar os dados da tabuada em um arquivo
            Path arquivo = Path.of("c:\\Users\\25205657\\DS1T\\tabuada\\dados_tabuada.csv");

            String dados = txtMultiplicando.getText() + ";" + txtMenorMultiplicador.getText()  + ";" + txtMaiorMultiplicador.getText()  + ";" + LocalDateTime.now() + "\n";

            try {
                Files.writeString(arquivo, dados, StandardOpenOption.APPEND);
            }catch (IOException erro){
                System.out.println(erro.getMessage());
            }

        });

        botaoLinpar.setOnAction(e -> {
            txtMultiplicando.clear();
            txtMenorMultiplicador.clear();
            txtMaiorMultiplicador.clear();
            listaTabuada.getItems().clear();
            txtMultiplicando.requestFocus();
        });

        botaoSair.setOnAction(e -> {
            System.exit(0);
        });
    }
}
