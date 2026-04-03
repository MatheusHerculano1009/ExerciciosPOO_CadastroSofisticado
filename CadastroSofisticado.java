
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class CadastroSofisticado extends Application {

    public void start (Stage stage){

        Pane p = new Pane();
        Scene scen = new Scene(p, 700, 300);

        Label lblNomeProduto = new Label("Nome do produto:");
        Label lblQuantidade = new Label("Quantidade:");
        Label lblDimensoes = new Label("Dimensoes:");
        Label lblPeso = new Label("Peso:");
        Label lblEstoque = new Label("Estoque:");

        TextField txtNomeProduto = new TextField();
        txtNomeProduto.setPrefWidth(300);
        TextField txtQuantidade = new TextField();
        txtQuantidade.setPrefWidth(300);
        TextField txtAltura = new TextField();
        TextField txtLargura = new TextField();
        TextField txtComprimento = new TextField();
        Slider sldPeso = new Slider();
        sldPeso.setMin(0);
        sldPeso.setMax(100);
        sldPeso.setValue(50);
        ComboBox<String> cbEstoque = new ComboBox<>();
        cbEstoque.getItems().addAll("Central", "Filial 1", "Filial 2", "Depósito");
        Button btnOk = new Button("Ok");
        Button btnCancel = new Button("Cancel");
        
        lblNomeProduto.relocate(25, 25);
        lblQuantidade.relocate(25, 75);
        lblDimensoes.relocate(25, 125);
        lblPeso.relocate(25, 175);
        lblEstoque.relocate(25, 225);
        btnOk.relocate(25, 250);
        btnCancel.relocate(75, 250);
        txtNomeProduto.relocate(300, 25);
        txtQuantidade.relocate(300, 75);
        txtAltura.relocate(300, 125);
        txtLargura.relocate(300, 125);
        txtComprimento.relocate(300, 125);
        sldPeso.relocate(300, 175);
        cbEstoque.relocate(300, 225);

        p.getChildren().addAll(lblNomeProduto, lblQuantidade, lblDimensoes, lblPeso, lblEstoque, btnOk, btnCancel, txtNomeProduto, txtQuantidade, txtAltura, txtLargura, txtComprimento, sldPeso, cbEstoque);

        stage.setTitle("Gestão de Produtos");
        stage.setScene(scen);
        stage.show();
    }

    public static void main (String [] args){
        Application.launch(CadastroSofisticado.class, args);
    }
}