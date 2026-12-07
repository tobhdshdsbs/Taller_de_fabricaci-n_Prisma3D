module com.example.prisma3d {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.prisma3d to javafx.fxml;
    exports com.example.prisma3d;
}