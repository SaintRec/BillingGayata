---
topic: data_model
keywords: [ec.com.sidesoft.advancedbilling.custominvoice, tables, triggers, unique, foreign key]
tables:
  []
---

# Domain — data model

## Functional

**Tabla core extendida:** `OPFTDDT_MAIN` (Openia) + columna **`EM_Sabci_Relate_Invoice`** — indica si el registro de borrador ya fue consolidado en una FV.

**Entidades Openia relacionadas** (módulo `it.openia.advanced.billing`): `OPFTDDT_MAIN`, `OPFTDDT_MAIN_GS`, líneas de borrador, configuración `OPFTDDT_CONF`. Este módulo no duplica esas tablas; las usa y actualiza vía funciones PL.

**Trigger `SABCI_RELATE_INVOICE_TRG`:** en INSERT/UPDATE de `opftddt_main` valida coherencia antes de permitir relación (evita estados inconsistentes).

Consulte el catálogo inferior para columnas UNIQUE/FK de tablas del módulo (si las hubiera) y el detalle de `modifiedTables`.
<!-- knowledge-manual-functional -->


## Technical

### Physical tables (`src-db/database/model/tables/`)

<!-- knowledge-extract:physical_tables -->
| Tabla física |
| --- |
<!-- /knowledge-extract:physical_tables -->

### Catálogo de tablas (funcional y técnico)

<!-- knowledge-extract:tables_catalog -->
| Tabla | AD_TABLE (diccionario) | Triggers | UNIQUE | FK principales | Propósito (funcional) | Notas técnicas |
| --- | --- | --- | --- | --- | --- | --- |
| *(sin tablas en model/tables)* | — | — | — | — | — | — |
<!-- /knowledge-extract:tables_catalog -->

### AD_TABLE names (dictionary)

<!-- knowledge-extract:ad_tables -->
| AD_TABLE.NAME |
| --- |
<!-- /knowledge-extract:ad_tables -->

### Modified core tables

`OPFTDDT_MAIN`

### Views

*(ninguna)*
