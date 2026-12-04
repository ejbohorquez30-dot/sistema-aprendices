-- =====================================================================
-- Sistema Integral de Gestión de Aprendices - Script de base de datos
-- Motor: MySQL 8.4 LTS  |  Base de datos: bd_sistema_aprendices
-- Cambios frente al script original: ver docs/05_Correcciones_al_modelo.md
-- =====================================================================
DROP DATABASE IF EXISTS `bd_sistema_aprendices`;
CREATE DATABASE `bd_sistema_aprendices` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `bd_sistema_aprendices`;

-- ---------- Catálogos ----------
CREATE TABLE `tipos_documento` (
  `id_tipo_documento` BIGINT NOT NULL AUTO_INCREMENT,
  `sigla`  VARCHAR(10) NOT NULL,
  `nombre` VARCHAR(60) NOT NULL,
  `estado` ENUM('ACTIVO','INACTIVO') NOT NULL DEFAULT 'ACTIVO',
  PRIMARY KEY (`id_tipo_documento`),
  UNIQUE KEY `uk_tipo_doc_sigla` (`sigla`)
) ENGINE=InnoDB;

CREATE TABLE `programas_formacion` (
  `id_programa` BIGINT NOT NULL AUTO_INCREMENT,
  `codigo_programa` VARCHAR(20) NOT NULL,
  `nombre` VARCHAR(150) NOT NULL,
  `nivel` ENUM('TECNICO','TECNOLOGO','ESPECIALIZACION','COMPLEMENTARIA') NOT NULL,
  `duracion_meses` SMALLINT NOT NULL,
  `estado` ENUM('ACTIVO','INACTIVO') NOT NULL DEFAULT 'ACTIVO',
  PRIMARY KEY (`id_programa`),
  UNIQUE KEY `uk_programa_codigo` (`codigo_programa`)
) ENGINE=InnoDB;

-- ---------- Módulo 1: usuarios ----------
CREATE TABLE `usuarios` (
  `id_usuario` BIGINT NOT NULL AUTO_INCREMENT,
  `nombres` VARCHAR(80) NOT NULL,
  `apellidos` VARCHAR(80) NOT NULL,
  `correo` VARCHAR(120) NOT NULL,
  `id_tipo_documento` BIGINT NOT NULL,
  `numero_documento` VARCHAR(20) NOT NULL,
  `telefono` VARCHAR(20),
  `estado` ENUM('ACTIVO','INACTIVO') NOT NULL DEFAULT 'ACTIVO',
  `creado_en` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `actualizado_en` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `uk_usuario_correo` (`correo`),
  UNIQUE KEY `uk_usuario_documento` (`id_tipo_documento`,`numero_documento`),
  CONSTRAINT `fk_usuario_tipodoc` FOREIGN KEY (`id_tipo_documento`) REFERENCES `tipos_documento` (`id_tipo_documento`)
) ENGINE=InnoDB;

-- ---------- Módulo 3: instructores ----------
CREATE TABLE `instructores` (
  `id_instructor` BIGINT NOT NULL AUTO_INCREMENT,
  `nombres` VARCHAR(80) NOT NULL,
  `apellidos` VARCHAR(80) NOT NULL,
  `correo` VARCHAR(120) NOT NULL,
  `id_tipo_documento` BIGINT NOT NULL,
  `numero_documento` VARCHAR(20) NOT NULL,
  `telefono` VARCHAR(20),
  `especialidad` VARCHAR(100),
  `tipo_vinculacion` ENUM('PLANTA','CONTRATISTA') NOT NULL DEFAULT 'CONTRATISTA',
  `estado` ENUM('ACTIVO','INACTIVO','SUSPENDIDO') NOT NULL DEFAULT 'ACTIVO',
  `creado_en` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `actualizado_en` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_instructor`),
  UNIQUE KEY `uk_instructor_correo` (`correo`),
  UNIQUE KEY `uk_instructor_documento` (`id_tipo_documento`,`numero_documento`),
  CONSTRAINT `fk_instructor_tipodoc` FOREIGN KEY (`id_tipo_documento`) REFERENCES `tipos_documento` (`id_tipo_documento`)
) ENGINE=InnoDB;

-- ---------- Módulo 4: fichas ----------
CREATE TABLE `fichas` (
  `id_ficha` BIGINT NOT NULL AUTO_INCREMENT,
  `numero_ficha` VARCHAR(15) NOT NULL,
  `id_programa` BIGINT NOT NULL,
  `id_instructor_lider` BIGINT NULL,
  `fecha_inicio` DATE NOT NULL,
  `fecha_fin` DATE NOT NULL,
  `jornada` ENUM('MANANA','TARDE','NOCHE','MIXTA') NOT NULL,
  `modalidad` ENUM('PRESENCIAL','VIRTUAL','A_DISTANCIA') NOT NULL DEFAULT 'PRESENCIAL',
  `cupo_maximo` SMALLINT NOT NULL DEFAULT 30,
  `estado` ENUM('PLANEADA','EN_EJECUCION','FINALIZADA','CANCELADA') NOT NULL DEFAULT 'PLANEADA',
  `creado_en` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_ficha`),
  UNIQUE KEY `uk_ficha_numero` (`numero_ficha`),
  CONSTRAINT `fk_ficha_programa` FOREIGN KEY (`id_programa`) REFERENCES `programas_formacion` (`id_programa`),
  CONSTRAINT `fk_ficha_instructor` FOREIGN KEY (`id_instructor_lider`) REFERENCES `instructores` (`id_instructor`),
  CONSTRAINT `ck_ficha_fechas` CHECK (`fecha_fin` > `fecha_inicio`),
  CONSTRAINT `ck_ficha_cupo` CHECK (`cupo_maximo` > 0)
) ENGINE=InnoDB;

-- ---------- Módulo 2: aprendices ----------
CREATE TABLE `aprendices` (
  `id_aprendiz` BIGINT NOT NULL AUTO_INCREMENT,
  `nombres` VARCHAR(80) NOT NULL,
  `apellidos` VARCHAR(80) NOT NULL,
  `correo` VARCHAR(120) NOT NULL,
  `id_tipo_documento` BIGINT NOT NULL,
  `numero_documento` VARCHAR(20) NOT NULL,
  `telefono` VARCHAR(20),
  `fecha_nacimiento` DATE,
  `direccion` VARCHAR(150),
  `id_ficha` BIGINT NULL,
  `estado` ENUM('ACTIVO','INACTIVO','RETIRADO','EGRESADO') NOT NULL DEFAULT 'ACTIVO',
  `creado_en` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `actualizado_en` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_aprendiz`),
  UNIQUE KEY `uk_aprendiz_correo` (`correo`),
  UNIQUE KEY `uk_aprendiz_documento` (`id_tipo_documento`,`numero_documento`),
  KEY `idx_aprendiz_ficha` (`id_ficha`),
  CONSTRAINT `fk_aprendiz_tipodoc` FOREIGN KEY (`id_tipo_documento`) REFERENCES `tipos_documento` (`id_tipo_documento`),
  CONSTRAINT `fk_aprendiz_ficha` FOREIGN KEY (`id_ficha`) REFERENCES `fichas` (`id_ficha`)
) ENGINE=InnoDB;

-- ---------- Módulo 5: competencias ----------
CREATE TABLE `competencias` (
  `id_competencia` BIGINT NOT NULL AUTO_INCREMENT,
  `codigo` VARCHAR(20) NOT NULL,
  `nombre` VARCHAR(200) NOT NULL,
  `descripcion` TEXT,
  `duracion_horas` SMALLINT NOT NULL,
  `tipo` ENUM('TECNICA','TRANSVERSAL') NOT NULL DEFAULT 'TECNICA',
  `estado` ENUM('ACTIVO','INACTIVO') NOT NULL DEFAULT 'ACTIVO',
  PRIMARY KEY (`id_competencia`),
  UNIQUE KEY `uk_competencia_codigo` (`codigo`),
  CONSTRAINT `ck_competencia_horas` CHECK (`duracion_horas` > 0)
) ENGINE=InnoDB;

-- ---------- Relación N:M ficha - competencia ----------
CREATE TABLE `ficha_competencia` (
  `id_ficha` BIGINT NOT NULL,
  `id_competencia` BIGINT NOT NULL,
  PRIMARY KEY (`id_ficha`,`id_competencia`),
  CONSTRAINT `fk_fc_ficha` FOREIGN KEY (`id_ficha`) REFERENCES `fichas` (`id_ficha`) ON DELETE CASCADE,
  CONSTRAINT `fk_fc_competencia` FOREIGN KEY (`id_competencia`) REFERENCES `competencias` (`id_competencia`)
) ENGINE=InnoDB;

-- ---------- Módulo 6: evaluaciones ----------
CREATE TABLE `evaluaciones` (
  `id_evaluacion` BIGINT NOT NULL AUTO_INCREMENT,
  `id_aprendiz` BIGINT NOT NULL,
  `id_competencia` BIGINT NOT NULL,
  `id_instructor` BIGINT NOT NULL,
  `fecha_evaluacion` DATE NOT NULL,
  `calificacion` DECIMAL(2,1) NOT NULL,
  `observaciones` VARCHAR(500),
  `resultado` ENUM('APROBADO','NO_APROBADO') NOT NULL,
  `creado_en` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_evaluacion`),
  KEY `idx_eval_aprendiz` (`id_aprendiz`),
  KEY `idx_eval_competencia` (`id_competencia`),
  CONSTRAINT `fk_eval_aprendiz` FOREIGN KEY (`id_aprendiz`) REFERENCES `aprendices` (`id_aprendiz`),
  CONSTRAINT `fk_eval_competencia` FOREIGN KEY (`id_competencia`) REFERENCES `competencias` (`id_competencia`),
  CONSTRAINT `fk_eval_instructor` FOREIGN KEY (`id_instructor`) REFERENCES `instructores` (`id_instructor`),
  CONSTRAINT `ck_eval_nota` CHECK (`calificacion` BETWEEN 0.0 AND 5.0)
) ENGINE=InnoDB;

-- =====================================================================
-- DATOS DE PRUEBA (ficticios)
-- =====================================================================
INSERT INTO tipos_documento (sigla, nombre) VALUES
 ('CC','Cédula de ciudadanía'),('TI','Tarjeta de identidad'),('CE','Cédula de extranjería'),('PPT','Permiso por protección temporal');

INSERT INTO programas_formacion (codigo_programa, nombre, nivel, duracion_meses) VALUES
 ('228118','Análisis y Desarrollo de Software','TECNOLOGO',27),
 ('228106','Gestión Contable y de Información Financiera','TECNOLOGO',24),
 ('233104','Programación de Software','TECNICO',12);

INSERT INTO instructores (nombres, apellidos, correo, id_tipo_documento, numero_documento, telefono, especialidad, tipo_vinculacion) VALUES
 ('Carlos','Mendoza Ruiz','cmendoza@ejemplo.edu.co',1,'72100001','3001112233','Programación Java','PLANTA'),
 ('Laura','Gómez Pérez','lgomez@ejemplo.edu.co',1,'32100002','3004445566','Bases de Datos','CONTRATISTA'),
 ('Andrés','Torres Vega','atorres@ejemplo.edu.co',1,'72100003','3007778899','Desarrollo Web','CONTRATISTA');

INSERT INTO competencias (codigo, nombre, descripcion, duracion_horas, tipo) VALUES
 ('220501014','Construir el sistema que cumpla con los requisitos de la solución informática','Codificación y pruebas del sistema',380,'TECNICA'),
 ('220501092','Diseñar bases de datos relacionales','Modelado entidad-relación y normalización',220,'TECNICA'),
 ('240201524','Razonar cuantitativamente frente a situaciones susceptibles de ser abordadas','Matemáticas aplicadas',60,'TRANSVERSAL'),
 ('220501096','Desarrollar interfaces web','HTML, CSS, JavaScript y React',240,'TECNICA');

INSERT INTO fichas (numero_ficha, id_programa, id_instructor_lider, fecha_inicio, fecha_fin, jornada, modalidad, cupo_maximo, estado) VALUES
 ('2900001',1,1,'2026-02-01','2028-05-01','MANANA','PRESENCIAL',30,'EN_EJECUCION'),
 ('2900002',1,2,'2026-07-01','2028-10-01','TARDE','PRESENCIAL',30,'EN_EJECUCION'),
 ('2900003',3,3,'2026-03-01','2027-03-01','NOCHE','VIRTUAL',25,'EN_EJECUCION'),
 ('2800004',2,NULL,'2027-01-15','2029-01-15','MIXTA','PRESENCIAL',30,'PLANEADA');

INSERT INTO ficha_competencia (id_ficha, id_competencia) VALUES (1,1),(1,2),(1,3),(2,2),(2,4),(3,4),(3,3);

INSERT INTO aprendices (nombres, apellidos, correo, id_tipo_documento, numero_documento, telefono, fecha_nacimiento, direccion, id_ficha, estado) VALUES
 ('Valentina','Rojas Díaz','vrojas@ejemplo.com',1,'1001000001','3101000001','2003-04-12','Cra 10 # 5-20, Barranquilla',1,'ACTIVO'),
 ('Juan David','Castro León','jcastro@ejemplo.com',1,'1001000002','3101000002','2002-09-30','Cl 45 # 22-10, Barranquilla',1,'ACTIVO'),
 ('Mariana','Salcedo Ortiz','msalcedo@ejemplo.com',2,'1001000003','3101000003','2008-01-18','Cl 72 # 41-05, Soledad',2,'ACTIVO'),
 ('Sebastián','Pacheco Mora','spacheco@ejemplo.com',1,'1001000004','3101000004','2001-12-05','Cra 21 # 9-33, Malambo',2,'RETIRADO'),
 ('Camila','Herrera Núñez','cherrera@ejemplo.com',1,'1001000005','3101000005','2000-06-22','Cl 30 # 8-14, Barranquilla',3,'ACTIVO'),
 ('Luis Felipe','Ariza Bonilla','lariza@ejemplo.com',3,'E5000006','3101000006','1999-03-09','Cra 50 # 70-12, Barranquilla',NULL,'INACTIVO');

INSERT INTO usuarios (nombres, apellidos, correo, id_tipo_documento, numero_documento, telefono) VALUES
 ('Administrador','Del Sistema','admin@ejemplo.edu.co',1,'900000001','3200000001'),
 ('Marta','Lozano Cruz','mlozano@ejemplo.edu.co',1,'900000002','3200000002');

INSERT INTO evaluaciones (id_aprendiz, id_competencia, id_instructor, fecha_evaluacion, calificacion, observaciones, resultado) VALUES
 (1,1,1,'2026-09-15',4.5,'Excelente manejo de la lógica del sistema','APROBADO'),
 (1,2,2,'2026-10-02',3.8,'Buen modelo, falta normalizar','APROBADO'),
 (2,1,1,'2026-09-15',2.7,'Debe reforzar pruebas unitarias','NO_APROBADO'),
 (2,2,2,'2026-10-02',3.0,'Cumple el mínimo','APROBADO'),
 (3,2,2,'2026-10-20',4.2,NULL,'APROBADO'),
 (5,4,3,'2026-11-05',3.5,'Interfaz funcional','APROBADO');
