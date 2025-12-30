INSERT INTO users (gmail, password) VALUES ('admin@gmail.com', '$2a$10$lOEAJ0WJzKFI4Mw4B3dkT.1jX/QnQROult2cIOm0tNY8TYFeyAnly');

INSERT INTO tasks (title, description, status) VALUES
                                                  ('Comprar materiales', 'Adquirir todos los insumos necesarios para el proyecto.', 'PENDING'),
                                                  ('Diseñar logo', 'Crear el diseño inicial del logotipo de la aplicación.', 'IN_PROGRESS'),
                                                  ('Configurar base de datos', 'Levantar la base de datos en PostgreSQL.', 'DONE'),
                                                  ('Reunión con el cliente', 'Presentar avances y recibir feedback.', 'PENDING'),
                                                  ('Implementar login', 'Crear autenticación con JWT.', 'IN_PROGRESS'),
                                                  ('Testing del API', 'Probar los endpoints del backend con Postman.', 'PENDING'),
                                                  ('Maquetar pantalla principal', 'Desarrollar layout de la vista Home.', 'DONE'),
                                                  ('Optimizar consultas SQL', 'Mejorar el rendimiento de las queries.', 'IN_PROGRESS'),
                                                  ('Crear manual de usuario', 'Documentación para el usuario final.', 'PENDING'),
                                                  ('Deploy en servidor', 'Subir el proyecto al VPS de producción.', 'PENDING'),
                                                  ('Diseñar reportes PDF', 'Crear plantillas para reportes generados.', 'IN_PROGRESS'),
                                                  ('Corregir bugs críticos', 'Errores reportados durante QA.', 'DONE'),
                                                  ('Integrar pasarela de pagos', 'Conectar sistema con PayU.', 'IN_PROGRESS'),
                                                  ('Migración de datos', 'Mover datos antiguos a la nueva base.', 'PENDING'),
                                                  ('Agregar notificaciones', 'Notificaciones push cuando se actualiza una tarea.', 'IN_PROGRESS'),
                                                  ('Capacitación del equipo', 'Explicar uso del panel administrativo.', 'DONE'),
                                                  ('Crear endpoint de métricas', 'Exponer datos de rendimiento del sistema.', 'PENDING'),
                                                  ('Prototipo en Figma', 'Diseñar las pantallas principales.', 'DONE'),
                                                  ('Configurar CI/CD', 'Pipeline automático para testing y deploy.', 'IN_PROGRESS'),
                                                  ('SEO para landing page', 'Optimizar etiquetas y contenido para buscadores.', 'PENDING');
