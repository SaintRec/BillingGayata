#!/usr/bin/env python3
"""Regenera tablas knowledge-extract. Ejecutar desde la raíz del repo."""
import subprocess
import sys
from pathlib import Path

REPO = Path(__file__).resolve().parents[4]
cmd = [sys.executable, str(REPO / "generate_module_docs.py"), "ec.com.sidesoft.advancedbilling.custominvoice.template", "--general"]
raise SystemExit(subprocess.call(cmd, cwd=REPO))
