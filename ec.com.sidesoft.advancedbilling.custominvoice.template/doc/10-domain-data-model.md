---
topic: data_model
keywords: [ec.com.sidesoft.advancedbilling.custominvoice.template, tables, triggers, unique, foreign key]
tables:
  []
---

# Domain — data model

## Functional

Este módulo plantilla **no crea tablas** en `model/tables/`. Las extensiones de datos viven en el módulo funcional `ec.com.sidesoft.advancedbilling.custominvoice` (`modifiedTables/OPFTDDT_MAIN`, columna `EM_Sabci_Relate_Invoice`).

La plantilla solo altera metadatos de UI (proceso enlazado a columna, lógica de visualización). Para el modelo físico consulte [10-domain-data-model.md](../ec.com.sidesoft.advancedbilling.custominvoice/10-domain-data-model.md) del módulo hijo y las tablas `OPFTDDT_*` de Openia.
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

*(ninguna)*

### Views

*(ninguna)*
