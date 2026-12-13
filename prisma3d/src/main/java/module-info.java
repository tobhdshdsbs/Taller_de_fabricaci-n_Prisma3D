module com.example.prisma3d {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    exports cl.taller.prisma3D;
    opens cl.taller.prisma3D to javafx.fxml;
    opens cl.taller.prisma3D.controller to javafx.fxml;
    
}