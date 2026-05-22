# Índice de conocimiento — Advanced Billing

## Resumen ejecutivo

**Advanced Billing** (Openia): facturación **masiva** desde pedidos/entregas con borradores revisables antes de contabilizar. Ventanas de configuración y operación; tablas `OPFTDDT_*`.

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
| Ventanas (`AD_WINDOW`) | 2 |
| Menús (`AD_MENU`) | 3 |
| Tablas físicas | 6 |
| Triggers | 5 |
| Funciones PL/pgSQL | 8 |
| Procesos / botones | 5 |
| Informes (`ISREPORT`) | 0 |
| Procesos background | 0 |
| Procesos con Java (`AD_MODEL_OBJECT`) | 0 |
| Clases Java | 0 |
| Recursos web | 0 |
| Vistas BD | 0 |
| Tablas core modificadas | 4 |
<!-- /knowledge-extract:module_stats -->

## Regenerar documentación negocio + técnico

```bash
python3 generate_module_docs.py it.openia.advanced.billing --general
python3 generate_module_docs.py it.openia.advanced.billing --general --with-ai
```

Desde la raíz del repositorio.

## Referencia técnica

| Item | Valor |
|------|--------|
| Carpeta módulo | `it.openia.advanced.billing` |
| Paquete Java | `it.openia.advanced.billing` |
| Prefijo BD | `OPFTDDT` |
| Traducciones | *(no se detectó módulo `.es_ES`; tablas usan solo en_US)* |

## Documentación negocio + técnico (completa)

```bash
python3 generate_module_docs.py it.openia.advanced.billing --general
python3 generate_module_docs.py it.openia.advanced.billing --general --with-ai  # + narrativa IA
```
