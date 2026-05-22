---
topic: module_overview
keywords: [openbravo, it.openia.advanced.billing]
---

# Module overview — Advanced Billing

## Functional

**Advanced Billing** permite facturar en lote con control previo: filtrar documentos, **generar borradores**, revisar totales y **contabilizar** o borrar.

**HELP oficial:** configurar tipos de documento; revisar/modificar antes de completar.

**Actores:** facturación masiva.

**Ventanas:** *Advanced Billing Configurations*, *Advanced Billing*.

**Procesos:** *Filter*, *Generate draft invoices*, *Update totals*, *Delete draft invoices*, *Book Invoices* → funciones `OPFTDDT_*`.

**Extensiones Sidesoft:** módulo `ec.com.sidesoft.advancedbilling.custominvoice` añade *Relacionar FV* y borrado Sidesoft (vía plantilla).

**Dependencia:** Core.
<!-- knowledge-manual-functional -->


## Technical

| Item | Location |
|------|----------|
| Module descriptor | `src-db/database/sourcedata/AD_MODULE.xml` |
| Dependencies | `src-db/database/sourcedata/AD_MODULE_DEPENDENCY.xml` |
| Application dictionary | `src-db/database/sourcedata/` |
| Physical model | `src-db/database/model/tables/`, `triggers/`, `functions/`, `views/` |
| Core extensions | `src-db/database/model/modifiedTables/` |
| Java | `src/it/openia/advanced/billing` |
| Web | `web/it.openia.advanced.billing/` |

### Declared dependencies

- Core

### Version

**0.0.12** (from `AD_MODULE.xml`).

### DB prefix

`OPFTDDT`
