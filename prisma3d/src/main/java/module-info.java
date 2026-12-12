module com.example.prisma3d {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.prisma3d to javafx.fxml;
    exports cl.taller.prisma3D;
    opens cl.taller.prisma3D to javafx.fxml;
}
