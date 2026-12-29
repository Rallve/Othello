# Othello AI

This repository contains a Java implementation of an Othello (Reversi) game-playing program developed for the 5DV243 Artificial Intelligence course. The program receives a board position and a time limit, analyzes the available moves, and prints one move in the format `(row,column)` or `pass`.

The implementation uses an alpha-beta search combined with iterative deepening. It starts at a shallow search depth and repeatedly searches deeper, retaining the best move from the last completed iteration so that it respects the supplied time limit. The heuristic selects between player-specific evaluators that consider positional weight, mobility, tile difference, and corner stability.

The board model implements move generation, disc flipping, pass moves, terminal-state detection, and the 65-character position format:

- The first character identifies the player to move: `W` or `B`.
- The remaining 64 characters represent the board row by row.
- `E` is an empty square, `O` represents a white disc, and `X` represents a black disc.

## Project structure

- `Othello/Java/` - Java implementation and launcher script.
- `Othello/test_code/` - match harness and sample/naive opponents.
- `out/production/` - previously compiled Java classes.

## Running the Java implementation

Compile and run from the Java source directory:

```bash
cd Othello/Java
javac *.java
java Othello "<position-string>" <time-limit-seconds>
```

For example:

```bash
java Othello "WEEEEEEEEEEEEEEEEEEEEEEEEEEEOXEEEEEEXOEEEEEEEEEEEEEEEEEEEEEEEEEEE" 5
```

The launcher script can also compile or run the program:

```bash
cd Othello/Java
./othello.sh "<position-string>" <time-limit-seconds> 1
```

The final argument controls compilation: use `1` to compile or `0` to run an existing build.

## Playing matches

The test harness in `Othello/test_code/` can run two command-line players against each other. From that directory:

```bash
./othellostart <white-player-script> <black-player-script> <time-limit-seconds>
```

For example:

```bash
./othellostart ./othello_naive ../Java/othello.sh 5
```
