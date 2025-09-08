# Catálogo de Productos - DDD Implementation

Sistema de catálogo de productos agrícolas implementado siguiendo principios de Domain-Driven Design (DDD) para el contexto de Popayán, Cauca.

## 🏗️ Arquitectura DDD

### Capas del Sistema

```
├── domain/                 # Capa de Dominio
│   ├── model/             # Entidades, Value Objects, Agregados
│   ├── event/             # Eventos de Dominio
│   ├── service/           # Servicios de Dominio
│   └── repository/        # Interfaces de Repositorio
├── application/           # Capa de Aplicación
│   ├── dto/              # DTOs
│   └── usecase/          # Casos de Uso
├── infrastructure/        # Capa de Infraestructura
│   ├── persistence/      # Entidades JPA
│   └── repository/       # Implementación de Repositorios
└── api/                  # Capa de Presentación
    ├── controller/       # Controladores REST
    └── exception/        # Manejo de Excepciones
```

## 🚀 Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (desarrollo)
- **Maven**
- **Jackson** (JSON)

## 📋 Modelo de Dominio

### Agregado Principal: Producto

**Value Objects:**
- `ProductoId` - Identificador único del producto
- `NombreProducto` - Nombre del producto con validaciones
- `Categoria` - Enum: café, frutas, tubérculos, granos, lácteos, hortalizas, plantas medicinales
- `ProductorId` - Identificador del productor
- `ZonaVeredalId` - Identificador de zona veredal (tenant)
- `UnidadComercializacion` - Enum: kilo, libra, bulto, atado, canastilla, unidad
- `Dinero` - Monto y moneda (COP)
- `Temporada` - Enum: verano, invierno, todo el año
- `Etiqueta` - Etiquetas descriptivas (orgánico, criolla, etc.)
- `EstadoPublicacion` - Enum: borrador, publicado, no disponible

**Entidades:**
- `Inventario` - Cantidad y última actualización
- `Imagen` - URL, alt text y orden

### Servicios de Dominio

- **PublicacionProductoService** - Valida y publica productos
- **DisponibilidadService** - Determina disponibilidad según inventario y temporada

### Eventos de Dominio

- `ProductoPublicado` - Cuando un producto se publica
- `ProductoDespublicado` - Cuando un producto se despublica
- `StockAgotado` - Cuando el inventario llega a cero

## 🛠️ Instalación y Configuración

### Prerrequisitos

- Java 17 o superior
- Maven 3.6 o superior

### Clonar y Ejecutar

```bash
# Clonar el repositorio
git clone [URL_DEL_REPOSITORIO]
cd catalogo-productos

# Compilar el proyecto
mvn clean compile

# Ejecutar la aplicación
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

### Base de Datos H2

- **URL de consola H2:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:catalogodb`
- **Usuario:** `sa`
- **Contraseña:** (vacía)

## 📚 API Endpoints

### Crear Producto (BORRADOR)

```bash
POST /productos
Content-Type: application/json

{
  "nombre": "Café madurito",
  "categoria": "CAFE",
  "descripcion": "Suave de altura; grano madurito/pintón",
  "productorId": "PROD-9",
  "tenantId": "ZV-CAUCA-POPAYAN",
  "unidad": "LIBRA",
  "precio": {
    "monto": 12000,
    "moneda": "COP"
  },
  "temporadas": ["VERANO"],
  "etiquetas": ["orgánico", "madurito"],
  "inventario": {
    "cantidad": 25
  }
}
```

### Publicar Producto

```bash
POST /productos/{id}/publicar
```

### Ajustar Inventario

```bash
POST /productos/{id}/inventario/ajustar
Content-Type: application/json

{
  "delta": -3
}
```

### Buscar Productos

```bash
GET /productos?categoria=CAFE&temporada=VERANO&tenantId=ZV-CAUCA-POPAYAN&q=café
```

### Obtener Producto por ID

```bash
GET /productos/{id}
```

## 🧪 Pruebas con cURL

### Happy Path Completo

```bash
# 1. Crear producto
curl -X POST http://localhost:8080/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre":"Café madurito",
    "categoria":"CAFE",
    "descripcion":"Suave de altura",
    "productorId":"PROD-9",
    "tenantId":"ZV-CAUCA-POPAYAN",
    "unidad":"LIBRA",
    "precio":{"monto":12000,"moneda":"COP"},
    "temporadas":["VERANO"],
    "etiquetas":["orgánico","madurito"],
    "inventario":{"cantidad":25}
  }'

# 2. Publicar producto (usar ID del paso anterior)
curl -X POST http://localhost:8080/productos/CAT-123/publicar

# 3. Buscar productos por filtros
curl "http://localhost:8080/productos?categoria=CAFE&temporada=VERANO"

# 4. Ajustar inventario
curl -X POST http://localhost:8080/productos/CAT-123/inventario/ajustar \
  -H "Content-Type: application/json" \
  -d '{"delta": -3}'
```

## 🎯 Invariantes del Agregado

### Para Publicar un Producto:
1. Nombre, categoría, productorId, tenantId y unidad son requeridos
2. Precio debe ser mayor o igual a cero
3. Debe tener inventario > 0 O ser un producto de temporada
4. No se puede cambiar productorId ni tenantId una vez creado

### Reglas de Negocio:
- El inventario nunca puede ser negativo
- Los productos de temporada están disponibles según el mes actual
- Cuando el stock llega a cero, se emite evento `StockAgotado`

## 📊 Datos de Ejemplo

El sistema incluye datos de ejemplo que se cargan automáticamente:

- **Café madurito** (BORRADOR) - Libra, $12.000 COP
- **Plátano pintón** (PUBLICADO) - Atado, $3.500 COP
- **Papa criolla** (PUBLICADO) - Bulto, $45.000 COP
- **Frijol bola roja** (PUBLICADO) - Libra, $8.500 COP
- **Lechuga crespa** (PUBLICADO) - Canastilla, $15.000 COP

## 🔧 Configuración

### Profiles de Spring

- **development** (default) - H2 en memoria
- **production** - Configurar base de datos externa

### Variables de Entorno

```properties
SERVER_PORT=8080
DB_URL=jdbc:h2:mem:catalogodb
DB_USERNAME=sa
DB_PASSWORD=
```

## 📈 Monitoreo y Logs

Los logs están configurados para mostrar:
- Consultas SQL (DEBUG)
- Operaciones de dominio (DEBUG)
- Requests HTTP (INFO)

## 🤝 Contribuir

1. Fork del proyecto
2. Crear rama feature (`git checkout -b feature/AmazingFeature`)
3. Commit cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Crear Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo [LICENSE.md](LICENSE.md) para detalles.

---

**Desarrollado para el contexto agrícola de Popayán, Cauca - Colombia** 🇨🇴
