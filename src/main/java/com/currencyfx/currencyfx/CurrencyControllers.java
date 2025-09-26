package com.currencyfx.currencyfx;

import com.google.gson.JsonParser;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import com.google.gson.JsonObject;
import javafx.scene.control.Label;

import java.awt.event.ActionEvent;
import java.io.IOException;
import java.util.Objects;

public class CurrencyControllers {
//    @FXML
//    private Label welcomeText;
//
//    @FXML
//    protected void onHelloButtonClick() {
//        welcomeText.setText("Welcome to JavaFX Application!");
//    }

    @FXML
    private TextField sourceCurrency;

    @FXML
    private TextField targetCurrency;

    @FXML
    private Label resultLabel;

    @FXML
    private Label help;

    @FXML
    protected void onConvertButtonClicked() throws IOException {

        help.setText("");

        String sourceCurrencyValue = sourceCurrency.getText();
        String targetCurrencyValue = targetCurrency.getText();

        OkHttpClient client = new OkHttpClient();

            String apiURL = "https://open.er-api.com/v6/latest/%s";
            String requestURL = String.format(apiURL, sourceCurrencyValue);


            Request request = new Request.Builder()
                    .url(requestURL)
                    .build();

            try (Response response = client.newCall(request).execute()) {
                assert response.body() != null;

                String responseBody = response.body().string();

                JsonObject jsonObject = JsonParser.parseString(responseBody).getAsJsonObject();

                if (Objects.equals(jsonObject.get("result").getAsString(), "error")) {
                    resultLabel.setText("Source currency is not valid");
                    help.setText("Currency must be all capital case , \n Valid standard shortcut like USD , EUR , AUD ...");
                } else {

                    JsonObject currency = jsonObject.get("rates").getAsJsonObject();

                    if (currency.has(targetCurrencyValue)) {

                        String finalPrice = currency.get(targetCurrencyValue).getAsString();

                        String resultTextTemplate = "Each %s is %s %s";

                        String finalResultText = String.format(resultTextTemplate, sourceCurrencyValue, finalPrice , targetCurrencyValue);

                        resultLabel.setText(finalResultText);


                    } else {
                        resultLabel.setText("Target currency is not valid");
                        help.setText("Currency must be all capital case , \n Valid standard shortcut like USD , EUR , AUD ...");
                    }

                }

            }
        }

        @FXML
        protected void showCredentials() throws IOException {
            Alert credentialsAlert = new Alert(Alert.AlertType.INFORMATION);

            credentialsAlert.setTitle("Credentials");
            credentialsAlert.setHeaderText(null);
            credentialsAlert.setContentText("This app powered by java programming language \n Gui by javaFX framework \n API call by okhttp3 \n API by https://www.exchangerate-api.com");

            credentialsAlert.showAndWait();
        }


        @FXML
        protected void whoIsDeveloper() throws IOException {
            Alert developerAlert = new Alert(Alert.AlertType.INFORMATION);

            developerAlert.setTitle("Who is developer");
            developerAlert.setHeaderText(null);
            developerAlert.setContentText("App developed by hosseinyn \n Github : https://github.com/hosseinyn \n Project repository : https://github.com/hosseinyn/CurrencyFX");


            developerAlert.showAndWait();

        }


    }
