-- Datos de prueba para Cliente
INSERT INTO clientes (codigo, nombre) VALUES
('cli-001', 'Juan Pérez'),
('cli-002', 'María García'),
('cli-003', 'Carlos López');

-- Datos de prueba para Vendedor
INSERT INTO vendedores (codigo, nombre) VALUES
('vnd-001', 'Pedro Rodríguez'),
('vnd-002', 'Ana Martínez'),
('vnd-003', 'Luis Fernández');

-- Datos de prueba para IVA
INSERT INTO ivas (codigo, descripcion, porcentaje) VALUES
('iva-001', 'IVA 21%', 21.00),
('iva-002', 'IVA 10%', 10.00),
('iva-003', 'IVA 4%', 4.00);

-- Datos de prueba para Articulo
INSERT INTO articulos (codigo, descripcion, precio_unitario) VALUES
('art-001', 'Laptop Dell', 1500.00),
('art-002', 'Mouse Inalámbrico', 25.50),
('art-003', 'Teclado Mecánico', 85.00),
('art-004', 'Monitor LG 24', 250.00),
('art-005', 'Cable HDMI 2m', 12.99);

-- Datos de prueba para Factura
INSERT INTO facturas (folio, fecha, cliente_codigo, vendedor_codigo, iva_codigo) VALUES
('fac-001', '2026-05-01', 'cli-001', 'vnd-001', 'iva-001'),
('fac-002', '2026-05-02', 'cli-002', 'vnd-002', 'iva-001'),
('fac-003', '2026-05-03', 'cli-003', 'vnd-003', 'iva-002');

-- Datos de prueba para DetalleFactura
INSERT INTO detalle_facturas (factura_folio, articulo_codigo, cantidad, precio_unitario) VALUES
('fac-001', 'art-001', 1, 1500.00),
('fac-001', 'art-002', 2, 25.50),
('fac-002', 'art-003', 1, 85.00),
('fac-002', 'art-004', 1, 250.00),
('fac-003', 'art-002', 3, 25.50),
('fac-003', 'art-005', 5, 12.99);

