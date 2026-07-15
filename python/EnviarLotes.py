# -*- coding: utf-8 -*-
"""
OLIVAR DEL SOL - EnviarLotes.py (BASE)
--------------------------------------
Envia eventos de lotes envasados a la cola de ActiveMQ
"cola.lotes.envasados" usando el protocolo STOMP.

La generacion de datos con la libreria Faker esta INCOMPLETA
(PREGUNTA 3): el alumno debe completar las partes marcadas con # TODO.

Requisitos:
    pip install -r requirements.txt
    (ActiveMQ levantado; puerto STOMP: 61613)

Ejecucion:
    python EnviarLotes.py
"""

import time
import stomp
from faker import Faker

# ------------------------------------------------------------------
# Configuracion
# ------------------------------------------------------------------
ACTIVEMQ_HOST = "localhost"
ACTIVEMQ_PORT = 61613                  # Puerto STOMP de ActiveMQ
COLA_DESTINO = "/queue/cola.lotes.envasados"
CANTIDAD_LOTES = 100                   # PREGUNTA 3: 100 lotes distintos

VARIEDADES = ["Arbequina", "Picual", "Hojiblanca",
              "Frantoio", "Coratina", "Sevillana"]

fake = Faker("es_ES")


def generar_lote(numero):
    """
    PREGUNTA 3
    Genera un diccionario con los datos de UN lote usando Faker.
    Cada lote debe tener productor, codigo de lote y volumen DISTINTOS.
    """
    lote = {}

    # TODO: Completar la generacion de datos con Faker:
    #
    #   lote["productor"]      -> fake.company()
    #   lote["lote"]           -> fake.numerify("OLI-2026-#####")
    #   lote["variedad"]       -> fake.random_element(VARIEDADES)
    #   lote["acidez"]         -> round(fake.pyfloat(min_value=0.1, max_value=0.8), 2)
    #   lote["volumen"]        -> round(fake.pyfloat(min_value=50, max_value=2000), 2)
    #   lote["fechaenvasado"]  -> fake.date_time_this_year().strftime("%d/%m/%Y %H:%M:%S")
    lote["productor"] = fake.company()
    lote["lote"] = fake.numerify("OLI-2026-#####")
    lote["variedad"] = fake.random_element(VARIEDADES)
    lote["acidez"] = round(fake.pyfloat(min_value=0.1, max_value=0.8), 2)
    lote["volumen"] = round(fake.pyfloat(min_value=50, max_value=2000), 2)
    lote["fechaenvasado"] = fake.date_time_this_year().strftime("%d/%m/%Y %H:%M:%S")


    return lote


def main():
    print(f">>> Conectando a ActiveMQ en {ACTIVEMQ_HOST}:{ACTIVEMQ_PORT} ...")
    conexion = stomp.Connection([(ACTIVEMQ_HOST, ACTIVEMQ_PORT)])
    conexion.connect("admin", "admin", wait=True)
    print(">>> Conexion establecida.")

    for i in range(1, CANTIDAD_LOTES + 1):
        lote = generar_lote(i)

        mensaje = (f"LOTE ENVASADO | productor={lote.get('productor')} | "
                   f"lote={lote.get('lote')} | variedad={lote.get('variedad')} | "
                   f"acidez={lote.get('acidez')} | volumen={lote.get('volumen')} L | "
                   f"fecha={lote.get('fechaenvasado')}")

        conexion.send(destination=COLA_DESTINO, body=mensaje)
        print(f"Enviado [{i}]: {mensaje}")
        time.sleep(0.05)

    conexion.disconnect()
    print(f">>> Se enviaron {CANTIDAD_LOTES} lotes a la cola {COLA_DESTINO}.")
    print(">>> Verifique la cola en la consola web: http://localhost:8161")


if __name__ == "__main__":
    main()
