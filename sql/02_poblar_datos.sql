-- ================================================================
-- SCRIPT DE POBLADO DE DATOS INICIALES
-- Sistema de Gestión de Funcionarios
-- ================================================================

-- Insertar departamentos
INSERT OR IGNORE INTO departamentos (nombre, descripcion) VALUES
    ('Recursos Humanos',  'Gestión del talento humano'),
    ('Tecnología',        'Desarrollo y soporte de sistemas'),
    ('Contabilidad',      'Gestión financiera y contable'),
    ('Operaciones',       'Gestión de procesos operativos'),
    ('Dirección General', 'Dirección y toma de decisiones');

-- Insertar cargos
INSERT OR IGNORE INTO cargos (nombre, nivel_salarial) VALUES
    ('Analista',     'Junior'),
    ('Desarrollador','Semi-Senior'),
    ('Coordinador',  'Senior'),
    ('Jefe de Área', 'Gerencial'),
    ('Director',     'Ejecutivo');

-- Insertar funcionarios de ejemplo
INSERT OR IGNORE INTO funcionarios
    (cedula, nombres, apellidos, correo, telefono, fecha_ingreso, salario, activo, id_departamento, id_cargo)
VALUES
    ('1001234567','Carlos','García López',    'carlos.garcia@entidad.gov.co',  '3001234567','2020-03-15',3500000.00,1,2,2),
    ('1009876543','María', 'Rodríguez Pérez', 'maria.rodriguez@entidad.gov.co','3109876543','2019-07-01',4200000.00,1,1,3),
    ('1005678901','Juan',  'Martínez Gómez',  'juan.martinez@entidad.gov.co',  '3205678901','2021-01-10',2800000.00,1,3,1),
    ('1002345678','Ana',   'López Hernández',  'ana.lopez@entidad.gov.co',      '3002345678','2018-11-20',5500000.00,1,5,4),
    ('1008765432','Pedro', 'Sánchez Díaz',    'pedro.sanchez@entidad.gov.co',  '3108765432','2022-06-05',3100000.00,1,4,2);
