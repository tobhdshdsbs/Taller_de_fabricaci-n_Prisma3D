module org.example.taller_prisma3d {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.taller_prisma3d to javafx.fxml;
    exports org.example.taller_prisma3d;
}