# Fortalecer la seguridad en una aplicación web

Tu empresa ha desarrollado una aplicación web que gestiona datos sensibles de sus clientes. Para cumplir con las normativas de seguridad y proteger la información, es necesario implementar pruebas de seguridad basadas en el marco OWASP 2017-2021. El objetivo es identificar y corregir vulnerabilidades en la aplicación antes de su lanzamiento.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Pruebas de Seguridad OWASP |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: JDK 17+, Maven 3.9+, IDE con soporte Java.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Ejecuta `mvn compile` en la raíz. Si no hay errores, estás listo.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Evaluación inicial de la aplicación

**Objetivo:** Identificar las posibles vulnerabilidades de seguridad en la aplicación.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Analiza la aplicación web para detectar puntos de entrada y salida de datos.
- Investiga las vulnerabilidades más comunes según el marco OWASP 2017-2021.

**Entregable:** Informe de evaluación inicial con las posibles vulnerabilidades identificadas.

<details>
<summary>Pistas de conocimiento</summary>

- Las vulnerabilidades de seguridad pueden estar en diferentes capas de la aplicación: presentación, lógica de negocios y persistencia de datos.
- El marco OWASP proporciona una lista de las vulnerabilidades más críticas en aplicaciones web.

</details>

### Fase 2: Implementación de pruebas de seguridad

**Objetivo:** Aplicar técnicas y herramientas para identificar vulnerabilidades en la aplicación.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Selecciona una herramienta de pruebas de seguridad compatible con el marco OWASP.
- Realiza pruebas en la aplicación para identificar vulnerabilidades.
- Documenta los resultados de las pruebas y propone soluciones para corregirlas.

**Entregable:** Informe de pruebas de seguridad con los resultados y propuestas de corrección.

<details>
<summary>Pistas de conocimiento</summary>

- Las herramientas de pruebas de seguridad pueden automatizar la detección de vulnerabilidades.
- Es importante documentar los resultados de las pruebas y proponer soluciones viables para corregir las vulnerabilidades identificadas.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es el marco OWASP y por qué es importante en la seguridad de aplicaciones web?
- **paraQueSirve**: ¿Para qué sirven las pruebas de seguridad en una aplicación web y cómo ayudan a prevenir vulnerabilidades?
- **comoSeUsa**: ¿Cómo se utilizan las herramientas de pruebas de seguridad para identificar vulnerabilidades en una aplicación web?
- **erroresComunes**: ¿Cuáles son los errores comunes que se deben evitar al realizar pruebas de seguridad en una aplicación web?

## Criterios de Evaluacion

- Identificar posibles vulnerabilidades en la aplicación web.
- Seleccionar y utilizar una herramienta de pruebas de seguridad compatible con el marco OWASP.
- Realizar pruebas de seguridad y documentar los resultados.
- Proponer soluciones viables para corregir las vulnerabilidades identificadas.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
