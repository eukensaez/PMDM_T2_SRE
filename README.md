
Aplicación Android desarrollada en Kotlin que consume una API REST de productos utilizando Retrofit, siguiendo arquitectura MVVM y mostrando los datos con Jetpack Compose.

⸻

Descripción

La aplicación realiza una petición HTTP a una API pública y muestra un listado de productos con:
	•	Imagen del producto
	•	Nombre
	•	Descripción
	•	Precio

La app utiliza programación asíncrona con Coroutines y una UI reactiva basada en Jetpack Compose.

⸻

Arquitectura

Se ha implementado el patrón MVVM (Model – View – ViewModel):

data/
 ├─ model/        → Modelos de datos (ProductDto, ApiResponse)
 ├─ remote/       → Retrofit (API + Network)
 └─ repository/   → Acceso a datos

presentation/
 └─ viewmodel/    → ViewModel + UiState

ui/
 └─ screens/      → Pantalla Compose (LazyColumn)


 API utilizada

Endpoint:

https://peticiones.online/api/products

Tecnologías usadas
	•	Kotlin
	•	Android Studio
	•	Retrofit
	•	Moshi / Gson (JSON Converter)
	•	Coroutines
	•	MVVM
	•	Jetpack Compose
	•	LazyColumn
	•	Coil (carga de imágenes)

	Funcionamiento
	1.	El ViewModel solicita los datos al Repository.
	2.	El Repository realiza la llamada a la API mediante Retrofit.
	3.	La respuesta JSON se convierte a objetos Kotlin.
	4.	La UI observa el estado (UiState) y muestra:
	•	Loader mientras carga
	•	Lista de productos al completarse
	•	Mensaje de error si falla


Ejecución
	1.	Clonar repositorio
	2.	Abrir en Android Studio
	3.	Ejecutar en emulador o dispositivo físico
	4.	Conexión a Internet requerida

	Evidencias

La aplicación muestra correctamente los productos consumidos desde la API REST, cumpliendo los requisitos de:
	•	Retrofit + Coroutines
	•	Arquitectura MVVM
	•	UI con Jetpack Compose
	•	Lista dinámica con LazyColumn

