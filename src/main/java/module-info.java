module com.example.utilizeremulator {

    requires spark.core;
    requires com.google.gson;
    requires java.sql;
    requires org.slf4j;

    opens com.example.utilizeremulator to javafx.fxml;
    exports com.example.utilizeremulator;
    exports com.example.utilizeremulator.servises;
    opens com.example.utilizeremulator.servises to javafx.fxml;
}