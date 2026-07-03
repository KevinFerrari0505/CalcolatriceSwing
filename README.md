# 🧮 Calcolatrice Swing

Semplice applicazione desktop in **Java + Swing** realizzata come esercizio introduttivo alle interfacce grafiche.

## 📸 Screenshot
<img width="379" height="167" alt="image" src="https://github.com/user-attachments/assets/f728c0d6-d04a-4126-b002-fb8e93a1b66a" />

## ✨ Funzionalità

- Inserimento di due numeri tramite campo di testo
- Operazioni supportate: **addizione**, **sottrazione**, **moltiplicazione**, **divisione**
- Gestione errori: input non numerico e divisione per zero
- Risultato mostrato con etichetta in grassetto

## 🛠️ Tecnologie

| Tecnologia | Dettaglio |
|---|---|
| Java | 25 |
| GUI Framework | Java Swing (`javax.swing`) |
| Build tool | Gradle (Kotlin DSL) |
| IDE | IntelliJ IDEA |

## 📁 Struttura del progetto

```
CalcolatriceSwing/
├── src/
│   └── main/
│       └── java/
│           ├── Main.java               # Entry point
│           └── CalcolatriceFrame.java  # Finestra principale (estende JFrame)
├── build.gradle.kts
└── settings.gradle.kts
```

## 🚀 Come eseguire

**Con il Gradle Wrapper (consigliato, non serve Gradle installato):**
```bash
git clone https://github.com/KevinFerrari0505/CalcolatriceSwing.git
cd CalcolatriceSwing
.\gradlew build      # Windows
./gradlew build      # Linux/macOS
.\gradlew run        # Windows
./gradlew run         # Linux/macOS
```

**Con IntelliJ IDEA:**
1. Apri la cartella `CalcolatriceSwing` come progetto
2. Tasto destro su `Main.java` → **Run 'Main'**

## 🧱 Concetti Swing utilizzati

- **`JFrame`** — finestra principale (ereditarietà)
- **`JPanel`** — contenitori per raggruppare i componenti
- **`JTextField`** — campi di input testuale
- **`JButton`** — bottoni con `ActionListener` tramite lambda
- **`JLabel`** — etichetta per il risultato
- **`BorderLayout`** — layout principale (NORTH / CENTER / SOUTH)
- **`FlowLayout`** — layout per input e risultato
- **`GridLayout`** — griglia 1×4 per i bottoni

## 📚 Riferimenti

- [Java Swing Docs — Oracle](https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/javax/swing/package-summary.html)
- Slide del corso *Metodologie di Programmazione* — UNICAM A.A. 2025/2026

## 👤 Autore

[KevinFerrari0505](https://github.com/KevinFerrari0505)
