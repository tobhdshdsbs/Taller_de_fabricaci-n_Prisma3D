module com.example.prisma3d {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens cl.taller.prisma3D to javafx.fxml;
    opens cl.taller.prisma3D.controller to javafx.fxml;
    opens cl.taller.prisma3D.model to javafx.base;

    exports cl.taller.prisma3D;
    
}