DROP DATABASE IF EXISTS prisma3d;
CREATE DATABASE prisma3d CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE prisma3d;

CREATE TABLE tipo_impresion (
                                id_tipo      INT         NOT NULL,
                                descripcion  VARCHAR(30) NOT NULL,
                                CONSTRAINT pk_tipo_impresion PRIMARY KEY (id_tipo),
                                CONSTRAINT uq_tipo_impresion_descripcion UNIQUE (descripcion)
);

CREATE TABLE impresion_FDM (
                               id_tipo_FDM       INT         NOT NULL,
                               tipo_material_FDM VARCHAR(30) NOT NULL,
                               CONSTRAINT pk_id_tipo_FDM PRIMARY KEY (id_tipo_FDM),
                               CONSTRAINT uq_tipo_material_FDM UNIQUE (tipo_material_FDM)
);

CREATE TABLE corte_laser (
                             id_corte_laser        INT         NOT NULL,
                             tipo_material_plancha VARCHAR(30) NOT NULL,
                             CONSTRAINT pk_id_corte_laser PRIMARY KEY (id_corte_laser),
                             CONSTRAINT uq_tipo_material_plancha UNIQUE (tipo_material_plancha)
);

CREATE TABLE cliente (
                         rut    VARCHAR(12)  NOT NULL,
                         nombre VARCHAR(30)  NOT NULL,
                         correo VARCHAR(100) NOT NULL,
                         CONSTRAINT pk_cliente PRIMARY KEY (rut),
                         CONSTRAINT uq_cliente_correo UNIQUE (correo)
);

CREATE TABLE impresion (
                           id               INT         NOT NULL AUTO_INCREMENT,
                           encargo          INT         NOT NULL,
                           rut_cliente      VARCHAR(12) NOT NULL,
                           descripcion      VARCHAR(20) NOT NULL,
                           cantidad         INT         NOT NULL,
                           prioridad        INT         NOT NULL,

                           material         INT         NULL,
                           gramos           INT         NULL,

                           mililitros       INT         NULL,
                           curado_adicional BOOLEAN     NULL,

                           material_plancha INT         NULL,
                           minutos_corte    INT         NULL,

                           CONSTRAINT pk_impresion PRIMARY KEY (id),

                           CONSTRAINT fk_impresion_tipo FOREIGN KEY (encargo) REFERENCES tipo_impresion (id_tipo),
                           CONSTRAINT fk_id_tipo_FDM FOREIGN KEY (material) REFERENCES impresion_FDM (id_tipo_FDM),
                           CONSTRAINT fk_id_corte_laser FOREIGN KEY (material_plancha) REFERENCES corte_laser (id_corte_laser),
                           CONSTRAINT fk_impresion_cliente FOREIGN KEY (rut_cliente) REFERENCES cliente (rut),

                           CONSTRAINT ck_impresion_cantidad CHECK (cantidad BETWEEN 1 AND 2000),
                           CONSTRAINT ck_impresion_gramos CHECK (gramos BETWEEN 1 AND 1000),
                           CONSTRAINT ck_impresion_mililitros CHECK (mililitros BETWEEN 1 AND 1000),
                           CONSTRAINT ck_impresion_cortes CHECK (minutos_corte BETWEEN 1 AND 240)
);

INSERT INTO tipo_impresion VALUES (1,'FDM'), (2,'Resina'), (3,'Laser');
INSERT INTO impresion_FDM VALUES (1,'PLA'), (2,'PETG'), (3,'ABS');
INSERT INTO corte_laser VALUES (1,'MDF'), (2,'acrilico'), (3,'carton');
