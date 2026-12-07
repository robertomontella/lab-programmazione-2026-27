# SIMULAZIONE 5 — Laboratorio di Programmazione
**Prenotazioni di una clinica** (Argomenti L07 + L08)
Tempo a disposizione: 60 minuti | Punteggio massimo: 30 punti (+ lode)

## 1. Descrizione del problema
Realizzare un programma Java per gestire le prestazioni prenotate in una clinica, ciascuna caratterizzata da un `codice` (`String`, univoco), un `orario` (`Orario`) e uno stato `confermata` (`boolean`, inizialmente `false`):
- un **orario** (`Orario`), rappresentato da `ore` (`int`) e `minuti` (`int`);
- una **visita** (`Visita`), descritta dal `medico` (`String`) e dalla `tariffaBase` (`double`): il costo finale coincide con `tariffaBase`;
- un **esame** (`Esame`), descritto dal `tipo` (`String`) e da un array con i costi delle singole analisi (`costiSingoli`, `double[]`): il costo finale è la somma di `costiSingoli`.

Due orari sono uguali se hanno stesse `ore` e stessi `minuti`. Due prestazioni sono uguali se hanno lo stesso `codice`. Si assuma che i dati forniti siano sempre validi.

## 2. Package e gerarchia
- Package `clinica`: interfaccia `Fatturabile`, classe `Orario`, classe astratta `Prestazione` (implementa `Fatturabile`), `Visita` ed `Esame` (estendono `Prestazione`).
- Package `app`: `TestClinica`, `TestNascosto`, `TestLode` (**già scritti, non vanno modificati**).

## 3. Classi da implementare (`clinica/`)

### Interfaccia `Fatturabile` (3 punti)
- Dichiara tre metodi senza parametri: `double costoFinale()`, `String descrizione()` e `void conferma()`.

### Classe `Orario` (5 punti)
- Attributi privati immutabili (`final`): `ore` (`int`), `minuti` (`int`).
- Costruttore `Orario(int ore, int minuti)` e costruttore di copia `Orario(Orario altro)`.
- Getter: `int getOre()`, `int getMinuti()`.
- `toString()` nel formato `"HH:MM"` (`String.format("%02d:%02d", ore, minuti)`).
- `equals(Object o)` e `hashCode()` (uguali se hanno stesse `ore` e stessi `minuti`).

### Classe astratta `Prestazione` (10 punti)
- Implementa `Fatturabile`.
- Attributi privati: `codice` (`String`, `final`), `orario` (`Orario`), `confermata` (`boolean`), più attributo statico `contatore` (`int`).
- Costruttore `Prestazione(String codice, Orario orario)`: effettua una **copia difensiva** di `orario` (`new Orario(orario)`), imposta `confermata = false` e incrementa `contatore`.
- Metodi pubblici: `static int getContatore()`, `String getCodice()`, `Orario getOrario()` (copia difensiva!), `boolean isConfermata()`, `void conferma()` (imposta `confermata = true`).
- `equals(Object o)` e `hashCode()`: due prestazioni sono uguali se hanno lo stesso `codice` (con `.equals()`).
- `toString()` restituisce `descrizione()`.

### Classe `Visita` (4 punti)
- Estende `Prestazione`, aggiunge `private String medico` e `private double tariffaBase`.
- Costruttore `Visita(String codice, Orario orario, String medico, double tariffaBase)`.
- Metodi: `String getMedico()`, `@Override double costoFinale()`, `@Override String descrizione()` nel formato `codice + " - Visita con " + medico + " alle " + orario`.

### Classe `Esame` (5 punti)
- Estende `Prestazione`, aggiunge `private String tipo` e `private double[] costiSingoli`.
- Costruttore `Esame(String codice, Orario orario, String tipo, double[] costiSingoli)` con **copia difensiva** dell'array (`costiSingoli.clone()`).
- Metodi: `String getTipo()`, `int numeroVoci()`, `@Override double costoFinale()`, `@Override String descrizione()` nel formato `codice + " - Esame " + tipo + " (" + numeroVoci() + " voci) alle " + orario`.

*(3 punti per package, compilazione senza errori/warning e output corretto.)*

## 4. Parte facoltativa, per la lode
Aggiungere in `Prestazione`:
```java
public static int confermaSelezionate(Prestazione[] v)
```
Scorre `v` (senza errori se `v == null` e ignorando eventuali elementi `null`) e, usando `instanceof` e downcasting sicuro:
- se è una `Visita` con `medico` diverso da `"Guardia Medica"`, chiama `conferma()` e incrementa il conteggio;
- se è un `Esame` con `numeroVoci() >= 2`, chiama `conferma()` e incrementa il conteggio.

Restituisce il numero totale di prestazioni confermate dal metodo.

## 5. Compilazione ed esecuzione
Dalla cartella `simulazione_5/`:
```bash
javac app/TestClinica.java && java app.TestClinica
javac app/TestNascosto.java && java app.TestNascosto
javac app/TestLode.java && java app.TestLode
```
