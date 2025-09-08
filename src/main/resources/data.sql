-- Datos de ejemplo para el catálogo de productos

-- Producto 1: Café madurito
INSERT INTO productos (producto_id, nombre, categoria, descripcion, productor_id, tenant_id, unidad, precio_monto, precio_moneda, temporadas, etiquetas, estado, creado_en, actualizado_en)
VALUES ('CAT-CAFE-001', 'Café madurito', 'CAFE', 'Suave de altura; grano madurito/pintón de la región del Cauca', 'PROD-9', 'ZV-CAUCA-POPAYAN', 'LIBRA', 12000.00, 'COP', '["VERANO"]', '["orgánico","madurito"]', 'BORRADOR', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO inventarios (producto_id, cantidad, ultima_actualizacion)
VALUES ('CAT-CAFE-001', 25, CURRENT_TIMESTAMP);

-- Producto 2: Plátano pintón
INSERT INTO productos (producto_id, nombre, categoria, descripcion, productor_id, tenant_id, unidad, precio_monto, precio_moneda, temporadas, etiquetas, estado, creado_en, actualizado_en)
VALUES ('CAT-FRUTA-002', 'Plátano pintón', 'FRUTAS', 'Plátano en punto perfecto de maduración', 'PROD-5', 'ZV-CAUCA-POPAYAN', 'ATADO', 3500.00, 'COP', '["TODO_EL_ANO"]', '["pintón","fresco"]', 'PUBLICADO', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO inventarios (producto_id, cantidad, ultima_actualizacion)
VALUES ('CAT-FRUTA-002', 50, CURRENT_TIMESTAMP);

-- Producto 3: Papa criolla
INSERT INTO productos (producto_id, nombre, categoria, descripcion, productor_id, tenant_id, unidad, precio_monto, precio_moneda, temporadas, etiquetas, estado, creado_en, actualizado_en)
VALUES ('CAT-TUBER-003', 'Papa criolla', 'TUBERCULOS', 'Papa criolla de la región, ideal para preparaciones tradicionales', 'PROD-12', 'ZV-CAUCA-POPAYAN', 'BULTO', 45000.00, 'COP', '["INVIERNO"]', '["criolla","tradicional"]', 'PUBLICADO', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO inventarios (producto_id, cantidad, ultima_actualizacion)
VALUES ('CAT-TUBER-003', 15, CURRENT_TIMESTAMP);

-- Producto 4: Frijol bola roja
INSERT INTO productos (producto_id, nombre, categoria, descripcion, productor_id, tenant_id, unidad, precio_monto, precio_moneda, temporadas, etiquetas, estado, creado_en, actualizado_en)
VALUES ('CAT-GRANO-004', 'Frijol bola roja', 'GRANOS', 'Frijol bola roja, semilla criolla de excelente calidad', 'PROD-8', 'ZV-CAUCA-POPAYAN', 'LIBRA', 8500.00, 'COP', '["VERANO","INVIERNO"]', '["semilla criolla","orgánico"]', 'PUBLICADO', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO inventarios (producto_id, cantidad, ultima_actualizacion)
VALUES ('CAT-GRANO-004', 30, CURRENT_TIMESTAMP);

-- Producto 5: Lechuga crespa
INSERT INTO productos (producto_id, nombre, categoria, descripcion, productor_id, tenant_id, unidad, precio_monto, precio_moneda, temporadas, etiquetas, estado, creado_en, actualizado_en)
VALUES ('CAT-HORTA-005', 'Lechuga crespa', 'HORTALIZAS', 'Lechuga crespa fresca, cultivada sin químicos', 'PROD-3', 'ZV-CAUCA-POPAYAN', 'CANASTILLA', 15000.00, 'COP', '["TODO_EL_ANO"]', '["orgánico","fresco"]', 'PUBLICADO', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO inventarios (producto_id, cantidad, ultima_actualizacion)
VALUES ('CAT-HORTA-005', 20, CURRENT_TIMESTAMP);
