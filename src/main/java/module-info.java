module org.adjgroup.project {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires jdk.compiler;
    requires javafx.media;


    opens org.adjgroup.project to javafx.fxml;
    exports org.adjgroup.project;
    exports org.adjgroup.project.Monsters;
    opens org.adjgroup.project.Monsters to javafx.fxml;
}