module com.currencyfx.currencyfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires okhttp3;
    requires com.google.gson;


    opens com.currencyfx.currencyfx to javafx.fxml;
    exports com.currencyfx.currencyfx;
}