# -*- coding: utf-8 -*-
"""
OLIVAR DEL SOL - ConsultaPrecioOliva.py (COMPLETO)
--------------------------------------------------
Consulta un SISTEMA EXTERNO (API publica de tipo de cambio) para
valorizar el inventario de aceite de oliva extra virgen.

El precio de referencia internacional del aceite de oliva extra virgen
se cotiza en EUR por litro; este script consulta el tipo de cambio
EUR -> USD y EUR -> PEN para expresar el precio en ambas monedas.

Sistema externo utilizado (ver rutas.txt):
    https://api.frankfurter.dev

Ejecucion:
    python ConsultaPrecioOliva.py
"""

import requests

# Precio de referencia internacional (EUR por litro, extra virgen premium)
PRECIO_REFERENCIA_EUR = 8.50

API_TIPO_CAMBIO = "https://api.frankfurter.dev/v1/latest?base=EUR&symbols=USD,PEN"


def main():
    print("=" * 60)
    print(" OLIVAR DEL SOL - Valorizacion de inventario")
    print("=" * 60)
    print(f"Consultando sistema externo: {API_TIPO_CAMBIO}\n")

    respuesta = requests.get(API_TIPO_CAMBIO, timeout=10)
    respuesta.raise_for_status()
    datos = respuesta.json()

    fecha = datos.get("date")
    tasas = datos.get("rates", {})
    usd = tasas.get("USD")
    pen = tasas.get("PEN")

    print(f"Fecha de cotizacion      : {fecha}")
    print(f"Tipo de cambio EUR->USD  : {usd}")
    print(f"Tipo de cambio EUR->PEN  : {pen}\n")

    print(f"Precio referencia (EUR/L): {PRECIO_REFERENCIA_EUR:.2f}")
    if usd:
        print(f"Precio en USD por litro  : {PRECIO_REFERENCIA_EUR * usd:.2f}")
    if pen:
        print(f"Precio en PEN por litro  : {PRECIO_REFERENCIA_EUR * pen:.2f}")

    print("\n>>> Consulta al sistema externo finalizada correctamente.")


if __name__ == "__main__":
    main()
