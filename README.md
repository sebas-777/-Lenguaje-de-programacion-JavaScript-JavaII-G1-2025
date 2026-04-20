# 🛍️ OmniCommerce Headless Engine

> **Un motor de comercio electrónico headless moderno, robusto y escalable, construido con estándares Web2 y Clean Architecture.**

OmniCommerce Headless Engine es una plataforma de e-commerce que desacopla completamente el frontend del backend (arquitectura headless), permitiendo una experiencia de usuario rápida, dinámica y altamente personalizable. El backend expone una robusta API RESTful desarrollada en **Java 21**, la cual es consumida por una Single Page Application (SPA) en **JavaScript (ES6+)** puro.

---

## 🚀 Características Principales

*   **🛒 Gestión Completa de Productos:** Catálogo dinámico con búsqueda, filtrado y paginación.
*   **🛍️ Carrito de Compras Persistente:** Gestión del estado del carrito en tiempo real, garantizando una transición fluida hacia el checkout.
*   **🔐 Autenticación y Autorización Segura:** Gestión de identidades de usuario (Roles: Clientes y Administradores) protegiendo los endpoints sensibles.
*   **🛠️ Panel de Administración Básico:** ABM (Alta, Baja, Modificación) para productos, gestión de inventario y monitoreo del estado de los pedidos.
*   **🧩 Arquitectura Desacoplada (Headless):** Flexibilidad total para cambiar o actualizar el frontend sin afectar la lógica de negocio subyacente.

---

## 🏗️ Stack Tecnológico & Arquitectura

### Backend (API RESTful)
*   **Lenguaje:** Java 21
*   **Gestor de Dependencias:** Maven
*   **Arquitectura:** Clean Architecture (Capas / Microservicios)
*   **Patrones de Diseño Implementados:** DAO, Factory, Singleton.

### Base de Datos
*   **Motor:** MySQL
*   **Esquema:** Relacional, Normalizado (3FN).

### Frontend (SPA)
*   **Lenguaje:** JavaScript (ES6+), HTML5, CSS3
*   **Framework UI:** Bootstrap 5
*   **Comunicación:** Fetch API / Axios para consumir la API REST.

---

## 📁 Estructura del Proyecto (Clean Architecture)

El proyecto backend está estructurado siguiendo los principios de **Clean Architecture** para garantizar un alto grado de mantenibilidad, testabilidad y separación de responsabilidades:

```text
src/
├── presentation/   # Controladores REST, gestión de peticiones y respuestas HTTP.
├── application/    # Casos de uso de la aplicación, orquestación lógica.
├── domain/         # Entidades del núcleo del negocio, lógicas e interfaces (Contratos).
└── infrastructure/ # Implementaciones técnicas (DAO, Conexión MySQL, Frameworks).
```

---

## 🗄️ Modelo de Datos (MySQL)

El modelo de datos relacional asegura la integridad y consistencia de las transacciones comerciales. Las tablas principales incluyen:

| Tabla | Descripción | Columnas Principales |
| :--- | :--- | :--- |
| **`users`** | Almacena las credenciales de clientes y administradores. | `id`, `username`, `password_hash`, `email`, `role`, `created_at` |
| **`products`** | Catálogo central de artículos disponibles para la venta. | `id`, `sku`, `name`, `description`, `price`, `stock`, `category_id` |
| **`orders`** | Cabecera de los pedidos realizados por los usuarios. | `id`, `user_id`, `status`, `total_amount`, `created_at` |
| **`order_details`**| Líneas de detalle de cada pedido (relaciona productos con pedidos).| `id`, `order_id`, `product_id`, `quantity`, `unit_price_at_purchase` |

---

## ⚙️ Guía de Instalación y Ejecución

Sigue estos pasos para obtener una copia local y poner en marcha el entorno de desarrollo.

### Prerrequisitos
*   **Java Development Kit (JDK) 21**
*   **Apache Maven** (v3.8+)
*   **MySQL Server** (v8.0+)
*   **Node.js & npm** (Opcional, si se implementa un bundler o Live Server).

### 1. Clonar el Repositorio

```bash
git clone https://github.com/tu-usuario/omnicommerce-headless.git
cd omnicommerce-headless
```

### 2. Configuración de Base de Datos MySQL

Crea la base de datos en tu servidor MySQL local:

```sql
CREATE DATABASE ecommerce_db;
```

Configura las variables de entorno o el archivo de propiedades en tu entorno local (ej. `src/main/resources/application.properties`):

```properties
DB_URL=jdbc:mysql://localhost:3306/ecommerce_db
DB_USER=root
DB_PASSWORD=tu_contraseña_segura
```

### 3. Compilar y Ejecutar el Backend (Maven)

Navega al directorio raíz del proyecto backend y ejecuta:

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="com.omnicommerce.Main"
```
*(El servidor backend iniciará la API RESTful típicamente en `http://localhost:8080/api`)*

### 4. Lanzar el Frontend

Dado que es una aplicación Headless (SPA), simplemente debes servir la carpeta `frontend/` mediante un servidor estático web. Por ejemplo, utilizando Python:

```bash
cd frontend
python -m http.server 3000
```
O usando Node:
```bash
npx serve .
```

Visita `http://localhost:3000` en tu navegador.

---

## 📡 Endpoints Clave de la API

La API RESTful interactúa utilizando JSON y convenciones estándar orientadas a recursos:

| Método | Endpoint | Descripción | Body/Params |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/products` | Obtiene el catálogo de productos paginado. | `?page=1&limit=20` |
| `GET` | `/api/products/{id}` | Retorna el detalle de un producto específico. | |
| `POST` | `/api/auth/login` | Autenticación de usuario. Devuelve el JWT o Sesión. | `{ "email": "...", "pwd": "..." }` |
| `POST` | `/api/cart` | Añade un nuevo producto al carrito de compras. | `{ "productId": 1, "qty": 2 }` |
| `POST` | `/api/orders` | Procesa el checkout del carrito y genera una nueva orden. | |

---

## 🧑‍💻 Código Limpio y Diseño Orientado a Objetos (Clean Code)

Este proyecto promueve rigurosamente las prácticas de **Clean Code**. Priorizamos la claridad sobre la complejidad:
Las clases y métodos están diseñados teniendo en cuenta el Principio de Responsabilidad Única (SRP). 

Hacemos uso intensivo de **Patrones de Diseño** clave en la resolución de problemas arquitectónicos:
*   **DAO (Data Access Object):** Utilizado en la capa de Infrastructure para abstraer y encapsular la persistencia y lectura de datos, aislando el dominio de la tecnología SQL de MySQL.
*   **Factory Method:** Implementado para instanciar objetos complejos del dominio (como la creación de líneas de pedidos dependiendo de lógicas de negocio).
*   **Singleton:** Garantizando una única instancia de componentes críticos y costosos a nivel memoria, como el gestor de la conexión a la base de datos (Pool de Conexiones).

---

## 🤝 Contribución

¡Las contribuciones son bienvenidas para mejorar la arquitectura o sumar características! Para aportar al proyecto, por favor sigue el estándar:

1. Haz un Fork del repositorio.
2. Crea una rama para la nueva funcionalidad (`git checkout -b feature/NuevaFuncionalidad`).
3. Realiza tus cambios, manteniendo la claridad de código (`git commit -m 'feat: Añadir NuevaFuncionalidad'`).
4. Haz push a la rama en tu repositorio (`git push origin feature/NuevaFuncionalidad`).
5. Abre un **Pull Request** para revisión y eventual integración.

---

## 📄 Licencia

Este proyecto se distribuye bajo la **Licencia MIT**. Siéntete libre de consultar el archivo `LICENSE` para obtener más información sobre los derechos de uso.

---
*Desarrollado y diseñado con ☕ y Clean Architecture para la web moderna.*
