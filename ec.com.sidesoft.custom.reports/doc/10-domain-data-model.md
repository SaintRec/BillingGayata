---
topic: data_model
keywords: [ec.com.sidesoft.custom.reports, tables, triggers, unique, foreign key]
tables:
  - sescr_template_report
---

# Domain — data model

## Functional

**Tabla de configuración:** `SESCR_TEMPLATE_REPORT` — define qué plantilla JRXML y parámetros usar por tipo de documento.

**Vistas** `SESCR_*_V` y **extensión** `FIN_PAYMENT` (`modifiedTables`) para datos de impresión de pagos.

**Funciones PL (22):** helpers de formato y extracción de datos para informes (no son tablas transaccionales).

Use el catálogo inferior para columnas, FK y triggers por tabla.
<!-- knowledge-manual-functional -->


## Technical

### Physical tables (`src-db/database/model/tables/`)

<!-- knowledge-extract:physical_tables -->
| Tabla física |
| --- |
| `sescr_template_report` |
<!-- /knowledge-extract:physical_tables -->

### Catálogo de tablas (funcional y técnico)

<!-- knowledge-extract:tables_catalog -->
| Tabla | AD_TABLE (diccionario) | Triggers | UNIQUE | FK principales | Propósito (funcional) | Notas técnicas |
| --- | --- | --- | --- | --- | --- | --- |
| `sescr_template_report` | sescr_template_report | — | — | ad_client_id→ad_client; c_doctype_id→c_doctype; ad_org_id→ad_org; ad_table_id→ad_table; ad_window_id→ad_window | Detalle enlazado a ad_client, ad_org, c_doctype. | PK `sescr_template_report_pk`; Cols: ad_window_id, template_dir, name_report, title, ad_table_id; `SESCR_TEMPREPORT_ISACTIV_CHK`: ISACTIVE IN ('Y', 'N') |
<!-- /knowledge-extract:tables_catalog -->

### AD_TABLE names (dictionary)

<!-- knowledge-extract:ad_tables -->
| AD_TABLE.NAME |
| --- |
| `sescr_template_report` |
<!-- /knowledge-extract:ad_tables -->

### Modified core tables

`FIN_PAYMENT`

### Views

`SESCR_INVOICE_PAYMENT_V`, `SESCR_ORDER_SUMMARY_V`, `SESCR_TREENODE_V`
