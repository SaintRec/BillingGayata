---
topic: module_overview
keywords: [openbravo, ec.com.sidesoft.advancedbilling.custominvoice.template]
---

# Module overview — Sidesoft unique invoice for advance billing Template

## Functional

**Sidesoft unique invoice for advance billing Template** es un módulo **TYPE=T** (plantilla). No añade lógica de negocio ejecutable: al instalar/actualizar aplica parches al diccionario de aplicación mediante `configScript.xml`.

**Actores:** administrador funcional / consultor de despliegue que instala el paquete Sidesoft sobre Advanced Billing.

**Alcance:** reasignar `AD_PROCESS_ID` en columnas de la ventana Openia *Advanced Billing* al proceso **Delete draft invoices** del módulo hijo (`Sabci_delete_invoices`), y definir `DISPLAYLOGIC` para que el botón de relación solo sea visible cuando el registro está en borrador (`@Status@='D'`), existen borradores y **aún no** está marcada la relación (`@EM_Sabci_Relate_Invoice@` vacío o falso).

**No cubre:** generación de borradores, contabilización ni consolidación en una FV (eso es Openia + módulo `advancedbilling.custominvoice`).

**Relación:** instalar **antes o junto** con `ec.com.sidesoft.advancedbilling.custominvoice` (≥1.0.0) y `it.openia.advanced.billing` (≥0.0.12).
<!-- knowledge-manual-functional -->


## Technical

| Item | Location |
|------|----------|
| Module descriptor | `src-db/database/sourcedata/AD_MODULE.xml` |
| Dependencies | `src-db/database/sourcedata/AD_MODULE_DEPENDENCY.xml` |
| Application dictionary | `src-db/database/sourcedata/` |
| Physical model | `src-db/database/model/tables/`, `triggers/`, `functions/`, `views/` |
| Core extensions | `src-db/database/model/modifiedTables/` |
| Java | `src/ec/com/sidesoft/advancedbilling/custominvoice/template` |
| Web | `web/ec.com.sidesoft.advancedbilling.custominvoice.template/` |

### Declared dependencies

- *(ninguna en AD_MODULE_DEPENDENCY.xml)*

### Version

**1.0.0** (from `AD_MODULE.xml`).

### DB prefix

*(sin prefijo en AD_MODULE_DBPREFIX)*
