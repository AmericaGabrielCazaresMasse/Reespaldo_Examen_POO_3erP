module com.example.examen_3erp_poo {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.examen_3erp_poo to javafx.fxml;
    exports com.example.examen_3erp_poo;
}