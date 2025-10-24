module edu.utsa.cs3443.rowdyquizapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.utsa.cs3443.rowdyquizapp to javafx.fxml;
    exports edu.utsa.cs3443.rowdyquizapp;
}