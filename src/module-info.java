
module test {
    requires javafx.controls;
    requires javafx.graphics;

    opens application to javafx.base;
    exports application;
}
