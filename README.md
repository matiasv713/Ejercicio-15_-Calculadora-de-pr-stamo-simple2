# Calculadora de Préstamo Simple

Aplicación de consola en Java para analizar un préstamo antes de aceptarlo: calcula el interés simple, el total a pagar, la cuota mensual y compara la cuota según distintos plazos.

Ejercicio 15 — Actividad práctica colaborativa de Git y GitHub.

---

## Integrantes y roles

| Integrante | Rol | Rama | Funcionalidad |
|---|---|---|---|
| Matías Torres | Integrador y Dev 1 | `feature/interes-simple` | Interés simple |
| Gabriela Ponce | Dev 2 | `feature/total-a-pagar` | Total a pagar |
| Valentina Caballero | Dev 3 | `feature/cuota-mensual` | Cuota mensual |
| Matías Torres | Dev 4 | `feature/comparar-plazos` | Comparación de cuotas por plazo |

El grupo está conformado por tres integrantes. Para cubrir las cuatro funcionalidades y los cuatro Pull Requests que exige el ejercicio, el Integrador asumió dos módulos.

## Funcionalidades

| Módulo | Método | Descripción |
|---|---|---|
| 1 | `calcularInteresSimple` | Interés generado por el préstamo |
| 2 | `calcularTotalAPagar` | Préstamo más interés |
| 3 | `calcularCuotaMensual` | Total dividido entre el número de meses |
| 4 | `compararCuotasPorPlazo` | Cuota resultante para 6, 12 y 24 meses |

## Fórmulas

La tasa se interpreta como anual y se prorratea por meses.

```
interés  = préstamo * (tasa / 100) * (meses / 12)
total    = préstamo + interés
cuota    = total / meses
comparar = total / 6, total / 12, total / 24
```

Cada método calcula el interés internamente. Es una línea repetida a propósito: así cada rama compila y funciona por sí sola, sin depender del código de las otras ramas.

**Ejemplo del enunciado:** préstamo `1000000`, tasa `12`, meses `12`

```
Interes generado: $120000.00
Total a pagar: $1120000.00
Cuota mensual: $93333.33
Comparacion de cuotas:
6 meses -> $186666.67
12 meses -> $93333.33
24 meses -> $46666.67
```

El código fuente está escrito sin tildes a propósito: así la salida se ve igual en cualquier consola de Windows, sin depender de la codificación de caracteres.

## Estructura del proyecto

```
calculadora-prestamo/
├── README.md
├── .gitignore
└── src/
    ├── Main.java
    ├── CalculadoraPrestamo.java
    └── CalculadoraPrestamoCli.java
```

| Archivo | Responsabilidad |
|---|---|
| `Main.java` | Inicia la aplicación |
| `CalculadoraPrestamo.java` | Lógica de los cuatro módulos |
| `CalculadoraPrestamoCli.java` | Menú, captura de datos y presentación de resultados |

## Requisitos

- JDK 8 o superior (`javac` y `java` en el PATH)
- Terminal o consola

Verificar la instalación:

```bash
javac -version
java -version
```

## Ejecución

```bash
cd src
javac *.java
java Main
```

Menú de la aplicación:

```
=== Calculadora de Prestamo ===

1. Calcular interes simple
2. Calcular total a pagar
3. Calcular cuota mensual
4. Comparar cuotas por plazo
5. Salir
```

## Flujo de trabajo colaborativo

Regla de oro: nadie escribe directamente en `main`.

1. Cada integrante crea su rama desde `main`:

```bash
git checkout main
git pull origin main
git checkout -b feature/nombre-funcionalidad
```

2. Implementa su método en `src/CalculadoraPrestamo.java` y verifica que compile.
3. Registra los cambios:

```bash
git status
git diff
git add .
git commit -m "Agregar cálculo de ..."
git push origin feature/nombre-funcionalidad
```

4. Abre un Pull Request hacia `main` en GitHub.
5. Otro integrante revisa, comenta y aprueba.
6. El autor hace el merge, elimina la rama remota y actualiza su repositorio local:

```bash
git checkout main
git pull origin main
```

## Evidencias del flujo colaborativo

Las capturas están en `docs/evidencias/`.

| Evidencia | Archivo |
|---|---|
| Colaboradores agregados | `docs/evidencias/01-colaboradores.png` |
| Rama `main` protegida | `docs/evidencias/02-main-protegida.png` |
| Ramas creadas | `docs/evidencias/03-ramas.png` |
| Pull Requests | `docs/evidencias/04-pull-requests.png` |
| Revisiones y aprobaciones | `docs/evidencias/05-revisiones.png` |
| Merges hacia `main` | `docs/evidencias/06-merges.png` |
| Historial de commits | `docs/evidencias/07-historial.png` |

Historial del repositorio:

```bash
git log --oneline --graph --decorate --all
```
