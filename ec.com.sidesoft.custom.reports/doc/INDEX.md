# Índice de conocimiento — Customization -Print Reports Generics

## Resumen ejecutivo

Impresión **genérica** de documentos ERP mediante plantillas configurables (`SESCR_TEMPLATE_REPORT`) y procesos Jasper: retenciones, cheques/pagos, movimientos de almacén, asientos, detalle de pagos parciales. Ventana de configuración *Setup - Template Reports*.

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
| Ventanas (`AD_WINDOW`) | 1 |
| Menús (`AD_MENU`) | 3 |
| Tablas físicas | 1 |
| Triggers | 0 |
| Funciones PL/pgSQL | 22 |
| Procesos / botones | 1 |
| Informes (`ISREPORT`) | 5 |
| Procesos background | 1 |
| Procesos con Java (`AD_MODEL_OBJECT`) | 5 |
| Clases Java | 5 |
| Recursos web | 0 |
| Vistas BD | 3 |
| Tablas core modificadas | 1 |
<!-- /knowledge-extract:module_stats -->

## Regenerar documentación negocio + técnico

```bash
python3 generate_module_docs.py ec.com.sidesoft.custom.reports --general
python3 generate_module_docs.py ec.com.sidesoft.custom.reports --general --with-ai
```

Desde la raíz del repositorio.

## Referencia técnica

| Item | Valor |
|------|--------|
| Carpeta módulo | `ec.com.sidesoft.custom.reports` |
| Paquete Java | `ec.com.sidesoft.custom.reports` |
| Prefijo BD | `SESCR` |
| Traducciones | `ec.com.sidesoft.custom.reports.es_ES/referencedata/translation/` |

## Documentación negocio + técnico (completa)

```bash
python3 generate_module_docs.py ec.com.sidesoft.custom.reports --general
python3 generate_module_docs.py ec.com.sidesoft.custom.reports --general --with-ai  # + narrativa IA
```
