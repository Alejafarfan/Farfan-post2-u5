# Catálogo de Productos con Carrito
_Alejandra Farfán Duarte 0230131026_

## Descripción
Aplicación web Java que implementa un catálogo de productos con
búsqueda por nombre, filtrado por categoría y un carrito de compras
simple almacenado en sesión HTTP. Tiene tres vistas: catálogo,
carrito y confirmación de pedido.

## Funcionalidades
- Mostrar catálogo de 6 productos (GET)
- Buscar productos por nombre
- Filtrar productos por categoría
- Agregar productos al carrito (sesión HTTP)
- Incrementar cantidad si el producto ya está en el carrito
- Limpiar carrito completo
- Confirmar pedido

## Tecnologías usadas
- Java 17
- Jakarta Servlet API 6.0
- Apache Tomcat 11
- JSP + JSTL 3.0
- Expression Language (EL)
- Maven 3.8+
- CSS3
## Estructura del proyecto
    src/
    main/java/com/ejemplo/
    model/
    Producto.java
    CarritoItem.java 

    servlet/
    CatalogoServlet.java
    CarritoServlet.java

    webapp/WEB-INF/
    views/
    catalogo.jsp
    carrito.jsp
    confirmacion.jsp

    web.xml

    css/ estilos.css
    index.jsp
    pom.xml

## Instrucciones de ejecución
1. Clonar el repositorio:
https://github.com/Alejafarfan/Farfan-post2-u5.git
2. Abrir en IntelliJ IDEA
3. Compilar con Maven:mvn clean package 
4. Configurar Apache Tomcat en IntelliJ
5. Ejecutar y acceder a:
   http://localhost:8080/catalogo-web/catalogo

## Capturas de pantalla

### Catálogo de productos
<img width="700" alt="catalogo" src="https://res.cloudinary.com/dindlmikf/image/upload/v1776363723/Captura_de_pantalla_2026-04-16_132116_zacipj.png">

### Búsqueda por nombre
<img width="700" alt="busqueda" src="https://res.cloudinary.com/dindlmikf/image/upload/v1776364066/Captura_de_pantalla_2026-04-16_132730_aszmym.png">

### Filtro por categoría
<img width="700" alt="filtro" src="https://res.cloudinary.com/dindlmikf/image/upload/v1776364066/Captura_de_pantalla_2026-04-16_132730_aszmym.png">

### Carrito de compras
<img width="700" alt="carrito" src="https://res.cloudinary.com/dindlmikf/image/upload/v1776364901/Captura_de_pantalla_2026-04-16_134119_ixec5z.png">

### Confirmación de pedido
<img width="700" alt="confirmacion" src="https://res.cloudinary.com/dindlmikf/image/upload/v1776365845/Captura_de_pantalla_2026-04-16_135716_z7uqij.png">

## Verificación
- Al acceder a /catalogo se muestran los 6 productos
- La búsqueda por texto filtra correctamente
- El filtro por categoría muestra solo los productos correspondientes
- Al agregar el mismo producto dos veces, la cantidad se incrementa
- El botón limpiar vacía el carrito y redirige a /catalogo
- La confirmación muestra mensaje de pedido exitoso