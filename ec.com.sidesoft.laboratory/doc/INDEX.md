# Índice de conocimiento — Laboratory

## Resumen ejecutivo

Gestión de **laboratorio clínico**: convenios con aseguradoras, pacientes, CIE-10, flujo preliminar → diagnóstico → entrega de resultados, facturación por convenio y comisiones. Integra pedidos/facturas core y opcionalmente Advanced Billing (`OPFTDDT_MAIN`).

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
| Ventanas (`AD_WINDOW`) | 6 |
| Menús (`AD_MENU`) | 11 |
| Tablas físicas | 8 |
| Triggers | 13 |
| Funciones PL/pgSQL | 11 |
| Procesos / botones | 8 |
| Informes (`ISREPORT`) | 3 |
| Procesos background | 0 |
| Procesos con Java (`AD_MODEL_OBJECT`) | 3 |
| Clases Java | 10 |
| Recursos web | 1 |
| Vistas BD | 1 |
| Tablas core modificadas | 11 |
<!-- /knowledge-extract:module_stats -->

## Regenerar documentación negocio + técnico

```bash
python3 generate_module_docs.py ec.com.sidesoft.laboratory --general
python3 generate_module_docs.py ec.com.sidesoft.laboratory --general --with-ai
```

Desde la raíz del repositorio.

## Referencia técnica

| Item | Valor |
|------|--------|
| Carpeta módulo | `ec.com.sidesoft.laboratory` |
| Paquete Java | `ec.com.sidesoft.laboratory` |
| Prefijo BD | `SLAB` |
| Traducciones | `ec.com.sidesoft.laboratory.es_ES/referencedata/translation/` |

## Documentación negocio + técnico (completa)

```bash
python3 generate_module_docs.py ec.com.sidesoft.laboratory --general
python3 generate_module_docs.py ec.com.sidesoft.laboratory --general --with-ai  # + narrativa IA
```
