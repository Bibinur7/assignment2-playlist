# Assignment 2: Playlist

## 1. What the Program Does

This program builds the core of a simple music app with three classes: `Artist`, `Song`, and `Playlist`. An `Artist` object never changes after creation and stores a name, genre, and debut year, replacing invalid or blank inputs with unknown values so the program never crashes. Each `Song` belongs to one `Artist` and counts its plays and likes, allowing at most one like per play. A `Playlist` stores from 1 to 100 songs in a regular array without duplicates, supports moving and removing songs without gaps, and lets different playlists share the same `Song` object.

![UML Class Diagram](docs/classes.png)

## 2. How to Compile and Run

Requires **Java 17 or newer**. Run these commands from the `assignment2-playlist` folder:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### `Main` Output
![Main Output](docs/screenshots/main-output.png)

### `LabTests` Output
![LabTests Output](docs/screenshots/tests-output.png)

## 3. Questions and Bug Fix

### Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?
`Artist` is immutable: all of its fields (`name`, `genre`, `debutYear`) are `private` and `final`, and there are no setters. Even if outside code gets the `Artist` object from `getArtist()`, it cannot change anything inside it. An array in Java is different because its elements can still be modified even when the `songs` field is `final` (`final` only locks the array reference, not the cells inside). If `getSongs()` returned `songs` directly, code outside `Playlist` could set `songs[0] = null`, put duplicate songs into the array, or access the unused `null` cells after `count`, so `getSongs()` has to create and return a new array of length `count`.

### Why is the link between `Playlist` and `Song` an aggregation?
It is an aggregation because a `Song` exists independently of any `Playlist`. Songs are created outside `Playlist`, they still exist if we remove them from a playlist or stop using that playlist, and one `Song` object can be inside several playlists at the same time (for example, `"Reflections"` in `Main` is shared by two playlists and keeps the same play count in both).

### One bug I met and how I fixed it
When I first wrote `likeRate()` in `Song.java`, I wrote `return likes / plays;` without a cast. When I tested a song with `2` plays and `1` like, it returned `0.0` instead of `0.5` because both `likes` and `plays` are `int`, so Java performed integer division (`1 / 2 == 0`) first. I fixed it by casting to `double` (`return (double) likes / plays;`) and added a check for `0.5` in `LabTests`.

## 4. AI Use

- **Tool:** Gemini (chat)
- **What for:** Checking UML aggregation vs. association notation for the class diagram and checking English grammar in `README.md`.
- **Which parts of the code:** None (`Artist.java`, `Song.java`, `Playlist.java`, `Main.java`, and `LabTests.java` were written without AI code generation). AI code completion in the IDE was turned off.
