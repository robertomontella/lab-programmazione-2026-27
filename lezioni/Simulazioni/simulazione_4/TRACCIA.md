# SIMULAZIONE 4 — Laboratorio di Programmazione
**Flotta di veicoli a noleggio** (Argomenti L07 + L08)
Tempo a disposizione: 60 minuti | Punteggio massimo: 30 punti (+ lode)

## 1. Descrizione del problema
Realizzare un programma Java per gestire i veicoli di un autonoleggio, ciascuno identificato da una targa (`Targa`), una marca (`marca`) e una tariffa giornaliera (`tariffaGiornaliera`, `double`):
- una **targa** (`Targa`), descritta dal codice alfanumerico (`codice`, `String`) e dall'anno di immatricolazione (`anno`, `int`);
- un'**auto** (`Auto`), che oltre ai dati del veicolo ha il numero di posti (`posti`, `int`): il costo per `giorni` giorni è `tariffaGiornaliera * giorni`;
- un **furgone** (`Furgone`), che oltre ai dati del veicolo ha un array con i pedaggi autostradali extra (`pedaggi`, `double[]`): il costo per `giorni` giorni è `tariffaGiornaliera * giorni + somma(pedaggi)`.

Due targhe sono uguali se hanno lo stesso `codice`. Due veicoli sono uguali se hanno la stessa `targa`. Si assuma che i dati forniti siano sempre validi.

## 2. Package e gerarchia
- Package `noleggio`: `Targa`, `Veicolo` (astratta), `Auto`, `Furgone`.
- Package `app`: `TestFlotta`, `TestNascosto`, `TestLode` (**già scritti, non vanno modificati**).

## 3. Classi da implementare (`noleggio/`)

### Classe `Targa` (6 punti)
- Attributi privati immutabili (`final`): `codice` (`String`), `anno` (`int`).
- Costruttore pubblico `Targa(String codice, int anno)` e costruttore di copia `Targa(Targa altra)`.
- Metodi pubblici: `String getCodice()`, `int getAnno()`.
- Ridefinizione di `toString()`: `codice + " (" + anno + ")"`, es. `AB123CD (2022)`.
- Ridefinizione di `equals(Object o)` e `hashCode()`: due targhe sono uguali se hanno lo stesso `codice` (con `.equals()`).

### Classe astratta `Veicolo` (10 punti)
- Attributi privati: `targa` (`Targa`, immutabile), `marca` (`String`), `tariffaGiornaliera` (`double`).
- Attributo privato di classe `contatore` (`int`), che conta quanti veicoli sono stati creati.
- Costruttore pubblico `Veicolo(Targa targa, String marca, double tariffaGiornaliera)` che effettua una **copia difensiva** di `targa` (`new Targa(targa)`), inizializza gli attributi e incrementa `contatore`.
- Metodi pubblici: `static int getContatore()`, `Targa getTarga()` (copia difensiva!), `String getMarca()`, `double getTariffaGiornaliera()`.
- Metodo astratto `public abstract double calcolaCosto(int giorni)`.
- Ridefinizione di `toString()`: `marca + " [" + targa + "]"`, es. `Fiat Panda [AB123CD (2022)]`.
- Ridefinizione di `equals(Object o)` e `hashCode()`: due veicoli sono uguali se hanno la stessa `targa`.

### Classe `Auto` (5 punti)
- Estende `Veicolo`, aggiunge `private int posti`.
- Costruttore pubblico `Auto(Targa targa, String marca, double tariffaGiornaliera, int posti)`.
- Metodi pubblici: `int getPosti()` e `@Override public double calcolaCosto(int giorni)`.

### Classe `Furgone` (6 punti)
- Estende `Veicolo`, aggiunge `private double[] pedaggi`.
- Costruttore pubblico `Furgone(Targa targa, String marca, double tariffaGiornaliera, double[] pedaggi)` che effettua una **copia difensiva** dell'array (`pedaggi.clone()`).
- Metodi pubblici: `int numeroPedaggi()` e `@Override public double calcolaCosto(int giorni)`.

*(3 punti per package, compilazione senza errori/warning e output corretto.)*

## 4. Parte facoltativa, per la lode
Aggiungere in `Veicolo`:
```java
public static double totaleAutoConPosti(Veicolo[] flotta, int giorni, int minPosti)
```
Scorre `flotta` (senza errori se `flotta == null` e ignorando eventuali elementi `null`) e, usando `instanceof` e downcasting sicuro, somma `calcolaCosto(giorni)` per ogni elemento che è un'`Auto` con `getPosti() >= minPosti`.

## 5. Compilazione ed esecuzione
Dalla cartella `simulazione_4/`:
```bash
javac app/TestFlotta.java && java app.TestFlotta
javac app/TestNascosto.java && java app.TestNascosto
javac app/TestLode.java && java app.TestLode
```
