DROP DATABASE IF EXISTS prisma3d;
CREATE DATABASE prisma3d CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE prisma3d;

--- tabla actulizada
CREATE TABLE tipo_impresion (
                                id_tipo      INT          NOT NULL,
                                descripcion  VARCHAR(30)  NOT NULL,
                                CONSTRAINT pk_tipo_impresion PRIMARY KEY (id_tipo),
                                CONSTRAINT uq_tipo_impresion_descripcion UNIQUE (descripcion)
);

CREATE TABLE cliente (
                         rut     VARCHAR(12) NOT NULL,
                         nombre  VARCHAR(30) NOT NULL,
                         correo  VARCHAR(20) NOT NULL,
                         CONSTRAINT pk_cliente PRIMARY KEY (rut),
                         CONSTRAINT uq_cliente_correo UNIQUE (correo)
);

CREATE TABLE impresion (
                           id               INT         NOT NULL AUTO_INCREMENT,
                           encargo          VARCHAR(40)         NOT NULL,
                           rut_cliente      VARCHAR(12) NOT NULL,
                           descripcion      VARCHAR(20) NOT NULL,
                           cantidad         INT         NOT NULL,
                           prioridad        INT         NOT NULL,

                           material         INT         NOT NULL,
                           gramos           INT         NOT NULL,

                           mililitros       INT         NOT NULL,
                           curado_adicional BOOLEAN     NOT NULL,

                           material_plancha INT         NOT NULL,
                           minutos_corte    INT         NOT NULL,

                           CONSTRAINT pk_impresion         PRIMARY KEY (id),

                           CONSTRAINT fk_impresion_tipo    FOREIGN KEY (encargo)     REFERENCES tipo_impresion (id_tipo),
                           CONSTRAINT fk_impresion_cliente FOREIGN KEY (rut_cliente) REFERENCES cliente (rut),

                           CONSTRAINT ck_impresion_cantidad   CHECK (cantidad      BETWEEN 1 AND 2000),
                           CONSTRAINT ck_impresion_gramos     CHECK (gramos        BETWEEN 1 AND 1000),
                           CONSTRAINT ck_impresion_mililitros CHECK (mililitros    BETWEEN 1 AND 1000),
                           CONSTRAINT ck_impresion_cortes     CHECK (minutos_corte BETWEEN 1 AND 240)
);

INSERT INTO tipo_impresion (id_tipo, descripcion) VALUES (1, 'FDM');
INSERT INTO tipo_impresion (id_tipo, descripcion) VALUES (2, 'Resina');
INSERT INTO tipo_impresion (id_tipo, descripcion) VALUES (3, 'Laser');