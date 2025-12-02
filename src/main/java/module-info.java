module org.alex.simplescriptexecutor {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;

    opens org.alex.simplescriptexecutor to javafx.fxml;
    exports org.alex.simplescriptexecutor;
}