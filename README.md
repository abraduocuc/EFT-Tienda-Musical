
# Almas Musicales

## Integrantes

- Abraham Núñez
- Linda Villena

## Descripción del proyecto

Almas Musicales es una aplicación de escritorio desarrollada en Java para gestionar una tienda de vinilos y CD.

El sistema permite registrar, listar y eliminar productos musicales, calcular sus precios finales y gestionar sus estados de venta, almacenando la información en una base de datos MySQL.

## Funcionalidades

- Registro de vinilos y CD.
- Listado de productos registrados.
- Eliminación de productos.
- Cambio de estado de los productos.
- Cálculo automático del precio final.
- Validación de datos ingresados.
- Asociación de productos con un proveedor.
- Persistencia de datos en MySQL.

## Reglas de negocio

- Código único con formato AAA-0000.
- Los vinilos tienen un recargo del 20%.
- Los CD Deluxe tienen un recargo del 10%.
- Los CD normales mantienen su precio base.
- Los vinilos permiten tamaños de 7, 10 y 12 pulgadas.
- Las velocidades permitidas son 33, 45 y 78 RPM.
- Los CD deben contener entre 1 y 50 canciones.
- Los estados siguen el orden Disponible, Reservado y Vendido.

## Tecnologías utilizadas

- Java 21
- JavaFX
- FXML
- CSS
- Maven
- MySQL
- JDBC
- XAMPP
- IntelliJ IDEA
- Git y GitHub

## Arquitectura del proyecto

El proyecto utiliza el patrón MVC y una estructura organizada en capas.

- Model: clases, atributos y reglas de negocio.
- Controller: gestión de la interfaz gráfica.
- DAO: operaciones con la base de datos.
- Repository: comunicación entre el controlador y el DAO.
- Config: configuración de la conexión MySQL.
- Resources: interfaz FXML y estilos CSS.

## Base de datos

La base de datos se llama almas_musicales y contiene cuatro tablas:

- producto_musical
- proveedor
- vinilo
- cd

Dentro de la carpeta database se encuentran:

- almas_musicales.sql
- MER_Almas_Musicales.pdf

## Instalación y ejecución

1. Clonar el repositorio de GitHub.
2. Abrir el proyecto en IntelliJ IDEA.
3. Configurar Java 21 y cargar las dependencias Maven.
4. Iniciar Apache y MySQL desde XAMPP.
5. Crear la base de datos almas_musicales en phpMyAdmin.
6. Importar el archivo almas_musicales.sql.
7. Comprobar que exista el proveedor PRO-0001.
8. Verificar la configuración de ConexionBD.java.
9. Ejecutar javafx:run desde Maven.

## Evaluación

Examen Final Transversal (EFT).

Asignatura: Programación Orientada a Objetos.

Institución: Duoc UC.
