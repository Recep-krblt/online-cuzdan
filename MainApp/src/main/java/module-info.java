module com.onlinecuzdan.mainapp {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.onlinecuzdan.mainapp to javafx.fxml;
    exports com.onlinecuzdan.mainapp;
}