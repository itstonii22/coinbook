# Coinbook

Aplicación Android para llevar tu colección de monedas: busca una moneda en el catálogo, anota las que tienes y consúltalas desde el móvil. Sin cuentas: tu colección se guarda solo en tu dispositivo.

> **En desarrollo.** Todavía no hay una versión para descargar.

[Web del proyecto](https://claude.ai/artifact/62LFRPrnDZKbFjJdBysZD8)

## Estado

- [x] Conexión con la API del catálogo
- [x] Lista de monedas con país, año y marca de acuñación
- [x] Carga del catálogo completo por páginas al desplazarse
- [x] Búsqueda en el catálogo
- [x] Ficha con los datos de cada moneda
- [ ] Filtros por país, metal y denominación
- [ ] Colección propia guardada en el móvil
- [ ] Uso sin conexión
- [ ] Peticiones para añadir monedas que faltan

## Tecnologías

- Java 11 y vistas XML
- Retrofit y Gson para leer la API
- RecyclerView y Material Components
- Android 11 (API 30) o superior

## Ejecutar el proyecto

Necesitas Android Studio y la API de Coinbook en marcha en tu ordenador, en el puerto 8080. Su código se publicará en un repositorio aparte.

1. Clona el repositorio y ábrelo con Android Studio:

   ```bash
   git clone https://github.com/itstonii22/coinbook.git
   ```

2. Arranca la API y ejecuta la app en un emulador. La app se conecta a `http://10.0.2.2:8080`, que es tu ordenador visto desde el emulador.

3. En Android 17 o superior, concede el acceso a la red local. Hazlo desde *Información de la aplicación > Permisos > Dispositivos cercanos* o con este comando, y vuelve a abrir la app:

   ```bash
   adb shell pm grant com.antoniomolina.coinbook android.permission.ACCESS_LOCAL_NETWORK
   ```

Si la lista sale vacía, filtra *Logcat* por `Monedas` para ver el motivo.

## Sobre el proyecto

Programo esta aplicación como proyecto personal para mi portfolio. La API del catálogo y la web se han hecho con inteligencia artificial.

## Licencia

El código tiene licencia [GNU AGPL v3](LICENSE): puedes usarlo, modificarlo y compartirlo, pero las versiones que distribuyas u ofrezcas por internet deben seguir siendo abiertas.

## Autor

**Antonio Molina** · [GitHub](https://github.com/itstonii22) · [Instagram](https://instagram.com/itstonii22) · antoniomolinaamoress@proton.me
