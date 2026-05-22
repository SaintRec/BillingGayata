---
topic: module_overview
keywords: [openbravo, ec.com.sidesoft.advancedbilling.custominvoice]
---

# Module overview — Sidesoft unique invoice for advance billing

## Functional

**Sidesoft unique invoice for advance billing** extiende el flujo de facturación masiva de Openia para escenarios donde varios borradores deben quedar en **una sola FV** antes de contabilizar.

**Actores:** facturación / cuentas por cobrar que trabajan en *Advanced Billing*.

**Flujo típico:** (1) En Openia → filtrar pedidos/entregas y **generar borradores**; (2) seleccionar líneas en *Advanced Billing*; (3) **Relacionar FV** (`sabci_relate_invoice`) → una factura consolidada y marca `EM_Sabci_Relate_Invoice`; (4) revisar totales y **contabilizar** con Openia o limpiar con **Eliminar borradores** (`Sabci_delete_invoices`).

**Dependencias declaradas:** Skin 2.50→3.00, **Advanced Billing** `it.openia.advanced.billing` ≥0.0.12.

**No cubre:** configuración de tipos de documento ni generación inicial de borradores (Openia).
<!-- knowledge-manual-functional -->


## Technical

| Item | Location |
|------|----------|
| Module descriptor | `src-db/database/sourcedata/AD_MODULE.xml` |
| Dependencies | `src-db/database/sourcedata/AD_MODULE_DEPENDENCY.xml` |
| Application dictionary | `src-db/database/sourcedata/` |
| Physical model | `src-db/database/model/tables/`, `triggers/`, `functions/`, `views/` |
| Core extensions | `src-db/database/model/modifiedTables/` |
| Java | `src/ec/com/sidesoft/advancedbilling/custominvoice` |
| Web | `web/ec.com.sidesoft.advancedbilling.custominvoice/` |

### Declared dependencies

- 2.50 to 3.00 Compatibility Skin
- Advanced Billing

### Version

**1.0.0** (from `AD_MODULE.xml`).

### DB prefix

`SABCI`
