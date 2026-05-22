---
topic: data_model
keywords: [it.openia.advanced.billing, tables, triggers, unique, foreign key]
tables:
  - opftddt_conf
  - opftddt_conf_doctype
  - opftddt_main
  - opftddt_main_gs
  - opftddt_main_gs_discount
  - opftddt_main_gs_line
---

# Domain — data model

## Functional

**Configuración:** `OPFTDDT_CONF`, `OPFTDDT_CONF_DOCTYPE` — tipos de documento y reglas.

**Operación:** `OPFTDDT_MAIN` (cabecera borrador), `OPFTDDT_MAIN_GS` / `_LINE` / `_DISCOUNT` (líneas y descuentos).

**Triggers:** mantienen totales, sincronizan con `C_INVOICE` (`OPFTDDT_C_INVOICE_TRG`, triggers en líneas GS).

Catálogo inferior: columnas y FK por tabla.
<!-- knowledge-manual-functional -->


## Technical

### Physical tables (`src-db/database/model/tables/`)

<!-- knowledge-extract:physical_tables -->
| Tabla física |
| --- |
| `opftddt_conf` |
| `opftddt_conf_doctype` |
| `opftddt_main` |
| `opftddt_main_gs` |
| `opftddt_main_gs_discount` |
| `opftddt_main_gs_line` |
<!-- /knowledge-extract:physical_tables -->

### Catálogo de tablas (funcional y técnico)

<!-- knowledge-extract:tables_catalog -->
| Tabla | AD_TABLE (diccionario) | Triggers | UNIQUE | FK principales | Propósito (funcional) | Notas técnicas |
| --- | --- | --- | --- | --- | --- | --- |
| `opftddt_conf` | opftddt_conf | — | — | administrative_costs_id→m_product; ad_client_id→ad_client; c_doctype_id→c_doctype; ad_org_id→ad_org; packaging_costs_id→m_product (+1) | Detalle enlazado a ad_client, c_doctype, m_product. | PK `opftddt_conf_key`; Cols: name, transport_costs_id, packaging_costs_id, administrative_costs_id, transport_costs; `OPFTDDT_ISACTIVE_CHECK`: ISACTIVE IN ('Y', 'N'); idx `OPFTDDT_CONF_AD_SEQUENCE_FKI` (c_doctype_id) |
| `opftddt_conf_doctype` | opftddt_conf_doctype | — | — | c_doctype_id→c_doctype; ad_client_id→ad_client; opftddt_conf_id→opftddt_conf; ad_org_id→ad_org | Detalle enlazado a ad_client, c_doctype, opftddt_conf. | PK `opftddt_conf_doctype_k`; Cols: opftddt_conf_id, issotrx, billfrom, c_doctype_id, transport_costs_id; `OPFTDDT_ISACTIVE_CHECK`: ISACTIVE IN ('Y', 'N'); `OPFTDDT_ISSOTRX_CHECK`: ISSOTRX IN ('Y', 'N'); idx `OPFTDDT_CONF_DOCTYPE_CLIENT` (ad_client_id) |
| `opftddt_main` | opftddt_main | — | — | c_bpartner_id→c_bpartner; ad_client_id→ad_client; opftddt_conf_id→opftddt_conf; ad_org_id→ad_org | Detalle enlazado a ad_client, c_bpartner, opftddt_conf. | PK `opftddt_main_k`; Cols: from_date, to_date, c_bpartner_id, billing_schedules, status; `OPFTDDT_MAIN_ISACTIVE_CHECK`: ISACTIVE IN ('Y', 'N'); idx `OPFTDDT_MAIN_CONF_FKI` (opftddt_conf_id) |
| `opftddt_main_gs` | opftddt_main_gs | `OPFTDDT_MAIN_GS_TOT_TRG`; `OPFTDDT_MAIN_GS_TRG` | — | c_order_id→c_order; m_inout_id→m_inout; c_activity_id→c_activity; c_bpartner_id→c_bpartner; c_bpartner_location_id→c_bpartner_location (+9) | Detalle enlazado a c_activity, c_order, m_inout. Validado por trigger(s): OPFTDDT_MAIN_GS_TOT_TRG, OPFTDDT_MAIN_GS_TRG. | PK `opftddt_main_gs_k`; Cols: opftddt_main_id, c_bpartner_id, m_inout_id, total, grandtotal; `OPFTDDT_MAIN_GS_ISACTIVE_CHECK`: ISACTIVE IN ('Y', 'N') |
| `opftddt_main_gs_discount` | opftddt_main_gs_discount | — | — | ad_client_id→ad_client; c_discount_id→c_discount; opftddt_main_gs_id→opftddt_main_gs; ad_org_id→ad_org | Detalle enlazado a ad_client, c_discount, opftddt_main_gs. | PK `opftddt_main_gs_discount_key`; Cols: opftddt_main_gs_id, c_discount_id, line, cascade; `OPFTDDT_CASCADE_CHK`: CASCADE IN ('Y', 'N'); `OPFTDDT_ISACTIVE_CHK`: ISACTIVE IN ('Y', 'N') |
| `opftddt_main_gs_line` | opftddt_main_gs_line | `OPFTDDT_MAIN_GS_LINETOT_TRG`; `OPFTDDT_MAIN_GS_LINE_TRG` | — | c_tax_id→c_tax; c_uom_id→c_uom; m_inoutline_id→m_inoutline; m_product_id→m_product; opftddt_main_gs_id→opftddt_main_gs (+1) | Detalle enlazado a c_tax, c_uom, m_inoutline. Validado por trigger(s): OPFTDDT_MAIN_GS_LINETOT_TRG, OPFTDDT_MAIN_GS_LINE_TRG. | PK `opftddt_main_gs_line_k`; Cols: opftddt_main_gs_id, m_product_id, description, qty, priceactual; `OPFTDDT_MAIN_GS_LINE_ACTCHK`: ISACTIVE IN ('Y', 'N'); `OPFTDDT_MAIN_GS_LINE_STCHK`: STATUS IN ('Y', 'N') |
<!-- /knowledge-extract:tables_catalog -->

### AD_TABLE names (dictionary)

<!-- knowledge-extract:ad_tables -->
| AD_TABLE.NAME |
| --- |
| `opftddt_conf` |
| `opftddt_conf_doctype` |
| `opftddt_main` |
| `opftddt_main_gs` |
| `opftddt_main_gs_discount` |
| `opftddt_main_gs_line` |
<!-- /knowledge-extract:ad_tables -->

### Modified core tables

`C_BPARTNER`, `C_INVOICE`, `C_INVOICELINE`, `C_ORDERLINE`

### Views

*(ninguna)*
