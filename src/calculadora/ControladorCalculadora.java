package calculadora;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ControladorCalculadora {

    private ModeloCalculadora model = new ModeloCalculadora();

    @FXML
    private TextField txtN1;
    @FXML
    private TextField txtN2;

    @FXML
    private Button btnSumar;
    @FXML
    private Button btnRestar;
    @FXML
    private Button btnMultiplicar;
    @FXML
    private Button btnDividir;
    @FXML
    private Button btnLimpiar;

    @FXML
    private Label lblSalida;

    private double N1, N2, resultado;

    @FXML
    private void sumar(){
        N1=Double.parseDouble(txtN1.getText());
        N2=Double.parseDouble(txtN2.getText());
        resultado=model.sumar(N1,N2);
        lblSalida.setText(String.valueOf(resultado));
        lblSalida.setText(String.valueOf(resultado));
    }

    @FXML
    private void restar(){
        N1=Double.parseDouble(txtN1.getText());
        N2=Double.parseDouble(txtN2.getText());
        resultado=model.restar(N1,N2);
        lblSalida.setText(String.valueOf(resultado));
    }

    @FXML
    private void multiplicar(){
        N1=Double.parseDouble(txtN1.getText());
        N2=Double.parseDouble(txtN2.getText());
        resultado=model.multiplicar(N1,N2);
        lblSalida.setText(String.valueOf(resultado));
    }

    @FXML
    private void dividir(){
        N1=Double.parseDouble(txtN1.getText());
        N2=Double.parseDouble(txtN2.getText());
        if(N2 == 0){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("No se puede dividir por 0");
            alert.showAndWait();
            return;
        }
        resultado=model.dividir(N1,N2);
        lblSalida.setText(String.valueOf(resultado));
    }

    @FXML
    private void limpiar(){
        txtN1.clear();
        txtN2.clear();
    }
}
