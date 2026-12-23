# Assignment 2. Playlist

## 1. What the program does
This program is the core of a music app written in Java.
It has three classes: Artist, Song and Playlist.
Each song belongs to one artist and counts its plays and likes.
A playlist keeps songs in a fixed order and can add, remove, move and play them.
The same song can be in several playlists at once.

![Class diagram](docs/classes.png)

## 2. How to compile and run
```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

![Main output](docs/screenshots/main.png)
![Tests](docs/screenshots/tests.png)

## 3. Questions

**Why may getArtist() return the object itself, while getSongs() must return a new array?**
An Artist cannot be changed: its fields are final and there are no setters, so sharing it is safe.
An array can be changed. If getSongs() returned the real array, someone outside could replace
or delete songs and break the playlist. So it returns a copy of the array with the same Song objects.

**Why is the link between Playlist and Song an aggregation?**
Songs are created outside the playlist and only added to it. A song still exists if it is removed
from the playlist, and one song can be in several playlists.

**One bug I met and how I fixed it**
In Artist.java, I forgot to declare the int year parameter in the isActiveIn() method, so the compiler could not find the year variable. I fixed it by changing the signature to public boolean isActiveIn(int year). (Also in Playlist.java, I removed final from count and added (capacity > 100) to else if.)

## 4. AI use
Used Gemini to clarify Java syntax concepts (getters, @Override, arrays and copying them), review class logic against the specification, and organize test cases. All code was written, compiled, and tested manually in IntelliJ IDEA with IDE AI code completion disabled.