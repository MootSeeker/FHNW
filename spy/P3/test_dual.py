# -*- coding: utf-8 -*-
"""
Datei: test_dual.py
Autor: Kevin Perillo
Datum: 04.12.2026

Beschreibung:
    Testet die Funktionen dual(a, b) und ausgabe_dual(result) aus
    der Bibliothek mathe mit verschiedenen Zahlenwerten.

Aufgabe: P3c

Copyright (c) 2026 Kevin Perillo
"""

# Die eigene Bibliothek importieren und mit dem Kürzel mt verwenden.
import mathe as mt

# Beide Funktionen gemeinsam mit verschiedenen Eingaben testen.
mt.ausgabe_dual(mt.dual(2, 5))  # Zwei positive Zahlen.
mt.ausgabe_dual(mt.dual(5, 2))  # Vertauschte Zahlen.
mt.ausgabe_dual(mt.dual(2, 0))  # Division durch null: Quotient ist NaN.
mt.ausgabe_dual(mt.dual(0, 5))  # Null als erste Zahl: Division ergibt 0.