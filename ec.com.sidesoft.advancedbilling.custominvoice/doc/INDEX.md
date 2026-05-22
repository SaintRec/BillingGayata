# Índice de conocimiento — Sidesoft unique invoice for advance billing

## Resumen ejecutivo

Extensión Sidesoft sobre **Advanced Billing** (Openia): consolida varios borradores de factura en **una factura de venta (FV)** y permite eliminar borradores. Añade columna `EM_Sabci_Relate_Invoice` en `OPFTDDT_MAIN`. Requiere plantilla `.template` para cablear UI.

## Empieza aquí en chats

Para preguntas de **usuario / soporte** (ventanas, botones, errores), abre **[01-user-chat-guide.md](01-user-chat-guide.md)**.

## Mapa de temas

| Tema | Archivo | Cuándo usarlo |
|------|---------|----------------|
| Guía de chat | [01-user-chat-guide.md](01-user-chat-guide.md) | Lenguaje natural, soporte |
| Alcance y dependencias | [00-module-overview.md](00-module-overview.md) | Despliegue |
| Modelo de datos | [10-domain-data-model.md](10-domain-data-model.md) | Tablas y entidades |
| Ventanas y menús | [20-functional-windows-menus.md](20-functional-windows-menus.md) | Navegación UI |
| Procesos | [30-functional-processes.md](30-functional-processes.md) | Botones y procesos |
| Java | [40-technical-java-extensions.md](40-technical-java-extensions.md) | Código servidor |
| BD (triggers/funciones) | [50-technical-db-triggers-functions.md](50-technical-db-triggers-functions.md) | PL/pgSQL |
| Front-end | [60-technical-frontend.md](60-technical-frontend.md) | JS/CSS |

## Manifest para bots / RAG

[MANIFEST.json](MANIFEST.json)

## Estadísticas del módulo (regeneradas)

<!-- knowledge-extract:module_stats -->
| Métrica | Valor |
| --- | --- |
| Ventanas (`AD_WINDOW`) | 0 |
| Menús (`AD_MENU`) | 0 |
| Tablas físicas | 0 |
| Triggers | 1 |
| Funciones PL/pgSQL | 2 |
| Procesos / botones | 2 |
| Informes (`ISREPORT`) | 0 |
| Procesos background | 0 |
| Procesos con Java (`AD_MODEL_OBJECT`) | 0 |
| Clases Java | 0 |
| Recursos web | 0 |
| Vistas BD | 0 |
| Tablas core modificadas | 1 |
<!-- /knowledge-extract:module_stats -->

## Regenerar documentación negocio + técnico

```bash
python3 generate_module_docs.py ec.com.sidesoft.advancedbilling.custominvoice --general
python3 generate_module_docs.py ec.com.sidesoft.advancedbilling.custominvoice --general --with-ai
```

Desde la raíz del repositorio.

## Referencia técnica

| Item | Valor |
|------|--------|
| Carpeta módulo | `ec.com.sidesoft.advancedbilling.custominvoice` |
| Paquete Java | `ec.com.sidesoft.advancedbilling.custominvoice` |
| Prefijo BD | `SABCI` |
| Traducciones | `ec.com.sidesoft.advancedbilling.custominvoice.es_ES/referencedata/translation/` |

## Documentación negocio + técnico (completa)

```bash
python3 generate_module_docs.py ec.com.sidesoft.advancedbilling.custominvoice --general
python3 generate_module_docs.py ec.com.sidesoft.advancedbilling.custominvoice --general --with-ai  # + narrativa IA
```
