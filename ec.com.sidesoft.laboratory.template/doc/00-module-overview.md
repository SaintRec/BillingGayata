---
topic: module_overview
keywords: [openbravo, ec.com.sidesoft.laboratory.template]
---

# Module overview — Laboratory Template

## Functional

**Laboratory Template** adapta ventanas **estándar de ventas/pedidos** al flujo de laboratorio **antes** de usar el módulo `ec.com.sidesoft.laboratory`.

**Actores:** consultor funcional / implementación.

**Alcance (`configScript.xml`):** `READONLYLOGIC` masivo en `C_ORDER` / `C_ORDERLINE` según `@Processed@`, `@EM_Slab_Isagreement@`, `@EM_Slab_Iscopayment@`, `@Slab_Cpaymntinvoice@`; campos obligatorios; callouts en líneas; `AD_TAB.AD_PROCESS_ID` → *Print Sales Order Laboratory*, *Print Ticket Line*.

**Dependencias:** Skin, **Core** ≥3.0.24089.

**No cubre:** ventanas Convenios, Diagnóstico, CIE-10 (módulo `laboratory`).
<!-- knowledge-manual-functional -->


## Technical

| Item | Location |
|------|----------|
| Module descriptor | `src-db/database/sourcedata/AD_MODULE.xml` |
| Dependencies | `src-db/database/sourcedata/AD_MODULE_DEPENDENCY.xml` |
| Application dictionary | `src-db/database/sourcedata/` |
| Physical model | `src-db/database/model/tables/`, `triggers/`, `functions/`, `views/` |
| Core extensions | `src-db/database/model/modifiedTables/` |
| Java | `src/ec/com/sidesoft/laboratory/template` |
| Web | `web/ec.com.sidesoft.laboratory.template/` |

### Declared dependencies

- 2.50 to 3.00 Compatibility Skin
- Core

### Version

**0.0.1** (from `AD_MODULE.xml`).

### DB prefix

*(sin prefijo en AD_MODULE_DBPREFIX)*
