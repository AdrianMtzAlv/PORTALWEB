CREATE DATABASE IF NOT EXISTS portalweb_db;
USE portalweb_db;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    matricula VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    rol ENUM('admin', 'empleado') NOT NULL,
    horario VARCHAR(100),
    sede VARCHAR(100)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO usuarios (matricula, nombre, password, rol, horario, sede)
VALUES ('admin01', 'Administrador', 'admin123', 'admin', NULL, NULL);

INSERT INTO usuarios (matricula, nombre, password, rol, horario, sede) VALUES
('emp001', 'Carlos Perez', '123', 'empleado', 'Lunes-Viernes 9:00-18:00', 'Oficina Central'),
('emp002', 'Maria Lopez', '123', 'empleado', 'Lunes-Viernes 7:00-15:00', 'Sucursal Norte'),
('emp003', 'Juan Garcia', '123', 'empleado', 'Martes-Sabado 10:00-19:00', 'Oficina Central');