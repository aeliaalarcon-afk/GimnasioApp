# Gimnasio FitDuoc · DSY1102

Aplicación de escritorio en **Java 21 + JavaFX 21 + MariaDB** para que la recepción de un gimnasio
registre a sus socios y sepa cuánto paga cada uno al mes.

**Problema en una frase:** la recepcionista del gimnasio necesita registrar y encontrar rápido a los socios
y saber cuánto paga cada uno, porque hoy lo anota en un cuaderno y calcula los descuentos de estudiante a mano.

## Qué hace

| Acción | Regla | Evidencia |
|---|---|---|
| Crear socio | Nombre obligatorio, edad entera entre 14 y 99, tipo y plan obligatorios | Con datos válidos aparece en la tabla; si no, el formulario dice qué corregir y no guarda |
| Consultar | La tabla se filtra mientras se escribe (nombre, tipo o plan) | La tabla cambia con cada letra |
| Editar | Mismas validaciones que crear | El cambio sigue visible al reabrir la app |
| Eliminar | Pide confirmación | Desaparece de la tabla y de la base de datos |
| Mensualidad | Regular paga el 100% del plan; Estudiante paga 70% (30% de descuento) | Columna "Mensualidad" y resumen de ingresos |

**Fuera de alcance:** crear o editar planes (vienen cargados en el script SQL), pagos, login.

## Cómo ejecutarla

1. **Base de datos** (una sola vez): doble clic en `sql/crear_bd.bat` y escribe la clave de root de MariaDB.
   También puedes abrir `sql/gimnasio_db.sql` en HeidiSQL y ejecutarlo completo (F9).
   El script crea `gimnasio_db`, las tablas `plan` y `socio`, datos de prueba y el usuario `gimnasio_app`.
2. **Abrir en IntelliJ**: *File → Open* → carpeta `GimnasioApp` (IntelliJ detecta Maven y descarga las dependencias).
3. **Ejecutar**: arriba a la derecha elige **Ejecutar GimnasioApp** y presiona ▶
   (equivale a `mvn clean javafx:run`).

## Estructura

```
src/main/java/
├── module-info.java                 módulos requeridos, opens y exports
└── cl/duoc/gimnasio/
    ├── App.java                     clase de inicio JavaFX: prueba la conexión, arma las capas y carga la vista
    ├── model/                       EA1: Cobrable (interfaz), Socio (abstracta), SocioRegular, SocioEstudiante,
    │                                     Plan, CalculadoraIngresos
    ├── dao/                         EA3: ConexionBD, SocioDAO / PlanDAO (interfaces),
    │                                     SocioDAOMariaDB / PlanDAOMariaDB (SQL), DatosException
    ├── repository/                  GimnasioRepository (lo único que usa el controlador)
    └── controller/                  EA2: PrincipalController, FormularioController
src/main/resources/cl/duoc/gimnasio/view/
    principal-view.fxml              tabla + filtro + botones
    formulario-view.fxml             formulario secundario (nuevo / editar)
sql/gimnasio_db.sql                  script de la base de datos
docs/                                MER, diagrama de clases y diagrama de capas
```

## Diagramas

- MER normalizado: `docs/MER_gimnasio_db.png`
- Clases del modelo: `docs/diagrama_clases.png`
- Recorrido del botón Guardar: `docs/arquitectura_capas.png`

## Integrantes

- Alejandro Elia
- Victor Cortes
- Joaquin Maciel
  
