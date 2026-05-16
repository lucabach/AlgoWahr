# AlgoWahr

Algorithms and Probability course at ETH Zurich. Combines probability theory (conditional probability, Markov chains, DP over distributions) with graph algorithms. Implemented in Java.

Uses a custom I/O library (`In.java` / `Out.java`) and a `Graph` class provided by ETH.

---

## Problems

| Problem | Concept |
|---------|---------|
| [Beer Pong](Beer_Pong/) | Conditional probability, Bayes' theorem |
| [Finite Slot Machine](Finite_Slot_Machine/) | DP over probability distributions |
| [Grand Theft Alligator](Grand_Theft_Alligator/) | Shortest paths on weighted graph |
| [Lottery](Lottery/) | DP — probability of drawing k balls |
| [Magician and the Coin](Magician_and_the_Coin/) | — |
| [Token Exchange](Token_Exchange/) | Max flow on odd/even graphs |

---

## How to Run

```bash
javac *.java algorithms/*.java
java Main < public/sample.in
```
