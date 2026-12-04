# -*- coding: utf-8 -*-
"""
Datei: mathe.py
Autor: Kevin Perillo
Datum: 04.12.2026

Beschreibung:
    Bibliothek mit der Funktion dual(a, b) zur Berechnung von Summe,
    Differenz, Produkt, Quotient und Potenz. Bei Division durch null
    wird NaN zurückgegeben. Die Funktion ausgabe_dual(result) gibt
    die Ergebnisse auf der Konsole aus.

Aufgabe: P3c

Copyright (c) 2026 Kevin Perillo
"""

def dual(a, b):
    """
    Führt fünf mathematische Operationen mit a und b aus.

    Parameter:
        a: Erste Zahl (bei Division der Zähler, bei Potenz die Basis).
        b: Zweite Zahl (bei Division der Nenner, bei Potenz der Exponent).

    Rückgabe:
        Ein Tupel mit den Ergebnissen in dieser Reihenfolge:
            Summe, Differenz, Produkt, Quotient und Potenz (a hoch b).
        Bei Division durch null wird als Quotient NaN zurückgegeben.
        Die anderen Ergebnisse werden trotzdem berechnet.
    """

    add = a + b
    sub = a - b

    try:
        div = a / b
    except ZeroDivisionError:
        div = float("nan")

    mul = a * b
    pows = pow(a, b)

    return (add, sub, mul, div, pows)

def ausgabe_dual(result):
    """
    Gibt die fünf Ergebnisse von dual(a, b) auf der Konsole aus.

    Parameter:
        result: Tupel mit Summe, Differenz, Produkt, Quotient und Potenz
                in dieser Reihenfolge.

    Rückgabe:
        Keine, die Funktion dient nur der Ausgabe.
    """
    print('Die Summe ist                :', result[0])
    print('Die Differenz ist            :', result[1])
    print('Die Multiplikation ist       :', result[2])
    print('Die Division ist             :', result[3])
    print('Der potenzierte Wert lautet  :', result[4])
    return()
