module edu.bhcc.cs239 {
    requires javafx.controls;
    requires javafx.fxml;

    opens edu.bhcc.cs239 to javafx.fxml;
    exports edu.bhcc.cs239;
    exports edu.bhcc.cs239.Ball to javafx.graphics;
}
