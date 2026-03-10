# 💱 Conversor de Monedas

Proyecto desarrollado en **Java** que permite realizar conversiones de monedas en tiempo real mediante una API de tasas de cambio.

Este proyecto fue realizado como parte del **Challenge Conversor de Monedas** de **Oracle Next Education + Alura Latam**.

---

## 📌 Descripción

El objetivo de esta aplicación es permitir al usuario convertir valores entre diferentes monedas a través de una interfaz en consola.

Para ello, el programa:

- muestra un menú interactivo,
- permite elegir una conversión,
- solicita un valor,
- consulta una API de tasas de cambio,
- procesa la respuesta en formato JSON,
- y muestra el resultado final de la conversión.

---

## 🚀 Funcionalidades

- Menú interactivo en consola
- Conversión de monedas en tiempo real
- Consumo de API externa
- Procesamiento de respuestas JSON con Gson
- Uso de `HttpClient`, `HttpRequest` y `HttpResponse`
- Manejo básico de errores
- Repetición del menú hasta que el usuario decida salir

---

## 💵 Monedas disponibles

El conversor incluye las siguientes opciones:

1. **USD → ARS** | Dólar estadounidense → Peso argentino  
2. **ARS → USD** | Peso argentino → Dólar estadounidense  
3. **USD → BRL** | Dólar estadounidense → Real brasileño  
4. **BRL → USD** | Real brasileño → Dólar estadounidense  
5. **USD → COP** | Dólar estadounidense → Peso colombiano  
6. **COP → USD** | Peso colombiano → Dólar estadounidense  

---

## 🛠️ Tecnologías utilizadas

- **Java 17+**
- **IntelliJ IDEA**
- **Gson**
- **ExchangeRate API**

---

## 📂 Estructura del proyecto

```bash
conversor-de-moneda-challenge/
│
├── src/
│   └── Main.java
│
├── lib/
│   └── gson-2.13.2.jar
│
├── .gitignore
└── README.md
⚙️ Cómo ejecutar el proyecto

Clona o descarga este repositorio.

Abre el proyecto en IntelliJ IDEA.

Verifica que la biblioteca Gson esté agregada en las dependencias.

Reemplaza en el código:

private static final String API_KEY = "TU_API_KEY";

por tu clave personal de ExchangeRate API.

Ejecuta el archivo Main.java.

🔑 Configuración de la API

Este proyecto utiliza ExchangeRate API para obtener tasas de cambio actualizadas.

La URL utilizada tiene esta estructura:

https://v6.exchangerate-api.com/v6/TU_API_KEY/pair/USD/ARS

Antes de ejecutar el proyecto, debes generar tu propia clave API y colocarla en el código.

🧠 Conceptos aplicados

Durante el desarrollo de este challenge se pusieron en práctica conceptos como:

Consumo de APIs REST

Manejo de solicitudes HTTP en Java

Procesamiento de JSON con Gson

Uso de métodos para modularizar el código

Estructuras de control (switch, while)

Interacción con el usuario con Scanner

▶️ Ejemplo de uso
*************************************************
Sea bienvenido/a al Conversor de Moneda =]
1) Dólar =>> Peso argentino
2) Peso argentino =>> Dólar
3) Dólar =>> Real brasileño
4) Real brasileño =>> Dólar
5) Dólar =>> Peso colombiano
6) Peso colombiano =>> Dólar
7) Salir
*************************************************
Elija una opción válida: 1
Ingrese el valor que deseas convertir: 100
El valor 100.0 [USD] corresponde al valor final de =>>> 106500.0 [ARS]
📈 Estado del proyecto

✅ Finalizado
✅ Funcional
✅ Entregado como parte del challenge

🔮 Posibles mejoras

Agregar más monedas

Formatear resultados con dos decimales

Validar mejor los datos ingresados por el usuario

Separar el proyecto en varias clases

Agregar historial de conversiones

Crear una interfaz gráfica en el futuro

👨‍💻 Autor

Lucrecia Medina

Desarrollado como parte del programa Oracle Next Education + Alura Latam.
