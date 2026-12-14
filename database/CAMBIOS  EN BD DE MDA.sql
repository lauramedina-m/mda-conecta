-- Cambios en base de datos
use mda;
-- Para que un lider tenga acceso solo a su ministerio y no a todo
ALTER TABLE pertenencia ADD es_lider BOOLEAN DEFAULT FALSE;


INSERT INTO pertenencia (usuario_id, ministerio_id) VALUES
(1,3);
select * from usuario;

-- insercion de usuario sin ministerio para pruebas
INSERT INTO usuario
(nombre, primer_apellido, email, password, rol_id)
VALUES
('Diego', 'Romero', 'diego.romero@gmail.com',
'1993diego', 3);
select * from usuario;

USE mda;

ALTER TABLE material
    ADD COLUMN ministerio_id INT UNSIGNED NULL AFTER subido_por_id;

ALTER TABLE material
    ADD CONSTRAINT fk_material_ministerio
    FOREIGN KEY (ministerio_id)
    REFERENCES ministerio(id)
    ON DELETE SET NULL;

