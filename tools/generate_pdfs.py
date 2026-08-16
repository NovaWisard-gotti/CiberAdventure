#!/usr/bin/env python3
"""
Genera los PDF reales de la documentación principal de CiberAdventure.

Paso 1: convierte cada .md de docs/ a PDF con pandoc + wkhtmltopdf (motor
        HTML, con mejor soporte de UTF-8/emoji que una instalación mínima
        de LaTeX). Esta build de wkhtmltopdf (Qt sin parchear) NO soporta
        encabezados/pies de página nativos, así que:
Paso 2: se "estampa" la numeración de página real ("Página X de N") sobre
        el PDF ya generado, usando reportlab (genera la capa con los
        números) + pypdf (la combina con el contenido). Esto da numeración
        real embebida en el PDF final, no solo un ajuste del visor.

Uso:  python3 tools/generate_pdfs.py
Requiere (todo disponible localmente, sin red): pandoc, wkhtmltopdf,
pypdf, reportlab.
"""
import io
import os
import subprocess
import sys

from pypdf import PdfReader, PdfWriter
from reportlab.pdfgen import canvas
from reportlab.lib.pagesizes import A4

ROOT_DIR = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
DOCS_DIR = os.path.join(ROOT_DIR, "docs")
OUT_DIR = os.path.join(ROOT_DIR, "docs", "pdf")

DOCUMENTS = [
    ("MEMORIA_DESCRIPTIVA.md", "Memoria Descriptiva — CiberAdventure", "MEMORIA_DESCRIPTIVA.pdf"),
    ("MANUAL_USUARIO.md", "Manual de Usuario — CiberAdventure", "MANUAL_USUARIO.pdf"),
    ("MANUAL_TECNICO.md", "Manual Técnico — CiberAdventure", "MANUAL_TECNICO.pdf"),
]


def run_pandoc(src_path: str, title: str, tmp_pdf_path: str) -> None:
    env = dict(os.environ)
    env["LANG"] = "C.utf8"
    env["LC_ALL"] = "C.utf8"
    cmd = [
        "pandoc", src_path,
        "-o", tmp_pdf_path,
        "--pdf-engine=wkhtmltopdf",
        f"--metadata=title={title}",
        "--toc", "--toc-depth=2",
        "-V", "margin-top=18mm", "-V", "margin-bottom=20mm",
        "-V", "margin-left=16mm", "-V", "margin-right=16mm",
    ]
    subprocess.run(cmd, check=True, env=env, cwd=ROOT_DIR)


def stamp_page_numbers(src_pdf_path: str, dst_pdf_path: str) -> int:
    reader = PdfReader(src_pdf_path)
    total_pages = len(reader.pages)

    writer = PdfWriter()
    for index, page in enumerate(reader.pages, start=1):
        # Genera una página de overlay del mismo tamaño con el número.
        page_width = float(page.mediabox.width)
        page_height = float(page.mediabox.height)

        buffer = io.BytesIO()
        c = canvas.Canvas(buffer, pagesize=(page_width, page_height))
        c.setFont("Helvetica", 8)
        c.setFillGray(0.35)
        label = f"Página {index} de {total_pages}"
        c.drawCentredString(page_width / 2.0, 12, label)
        c.drawString(page_width - 90, 12, "CiberAdventure v1.0.0")
        c.save()
        buffer.seek(0)

        overlay_reader = PdfReader(buffer)
        page.merge_page(overlay_reader.pages[0])
        writer.add_page(page)

    with open(dst_pdf_path, "wb") as f:
        writer.write(f)
    return total_pages


def main() -> None:
    os.makedirs(OUT_DIR, exist_ok=True)
    for src_name, title, out_name in DOCUMENTS:
        src_path = os.path.join(DOCS_DIR, src_name)
        out_path = os.path.join(OUT_DIR, out_name)
        tmp_path = os.path.join(OUT_DIR, out_name.replace(".pdf", "_tmp.pdf"))

        print(f"Generando {out_name} ...")
        run_pandoc(src_path, title, tmp_path)
        pages = stamp_page_numbers(tmp_path, out_path)
        os.remove(tmp_path)
        size = os.path.getsize(out_path)
        print(f"  -> {out_name}: {pages} páginas, {size} bytes")

    print("Listo. Archivos generados en", OUT_DIR)


if __name__ == "__main__":
    sys.exit(main())
