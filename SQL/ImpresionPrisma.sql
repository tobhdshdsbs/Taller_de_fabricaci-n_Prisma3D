
DROP DATABASE IF EXISTS prisma3d;
CREATE DATABASE prisma3d CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE prisma3d;


CREATE TABLE tipo_material (
    id_material      INT          NOT NULL,
    descripcion  VARCHAR(30)  NOT NULL,
    CONSTRAINT pk_tipo_material PRIMARY KEY (id_material ),
    CONSTRAINT uq_tipo_material_descripcion UNIQUE (descripcion)
);


CREATE TABLE impresion  (
    id                    INT           NOT NULL AUTO_INCREMENT,
    id_material           INT           NOT NULL,
    tamaño                VARCHAR(20)   NOT NULL,
    cantidad              INT           NOT NULL,
    peso	              DECIMAL(6,2)  NOT NULL,
    CONSTRAINT pk_impresion PRIMARY KEY (id),
    CONSTRAINT fk_impresion_matererial FOREIGN KEY (id_material) REFERENCES tipo_material (id_material)
    
);


INSERT INTO tipo_material (id_material, descripcion) VALUES (1, 'PA');
INSERT INTO tipo_material (id_material, descripcion) VALUES (2, 'PC');
