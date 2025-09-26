package com.currencyfx.currencyfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CurrencyApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(CurrencyApplication.class.getResource("currency-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 321, 360);
        stage.setTitle("CurrencyFX");
        stage.setScene(scene);
        stage.show();
    }
}
