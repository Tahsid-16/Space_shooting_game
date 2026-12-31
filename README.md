# Galaxy Defender

A 2D space shooter written in Java and Java Swing. I made it for my Object Oriented Programming course at Metropolitan University, Sylhet, and it was my first game.

![Galaxy Defender gameplay](docs/screenshot.webp)

## How to play

| Key | Action |
| --- | --- |
| Arrow keys or W A S D | Move |
| Space | Fire (hold) |
| P | Pause |
| R | Play again after a game over |

Each enemy you destroy is worth 10 points. You have 5 lives: every enemy that gets past you costs one, and crashing into an enemy ends the game.

## Run it

You need a Java Development Kit (JDK), version 17 or newer.

```bash
javac -d out src/main/java/*.java
java -cp "out;src/main/resources" Game
```

On macOS or Linux, use `:` instead of `;` in the second command. You can also open the folder as a Maven project in NetBeans or IntelliJ (the `pom.xml` targets JDK 24) and run `Game`.

## How it's built

- `Game` runs the loop with a Swing timer, about 60 times a second, and draws the screen.
- `Player`, `Enemy` and `Projectile` all extend the abstract `GameObject` class.
- `WaveManager` spawns the enemies and `CollisionManager` checks hits.

## Author

Md Tahsid Jaman Mahid: [portfolio](https://mahids-world.netlify.app/projects/space-shooter/) · [LinkedIn](https://www.linkedin.com/in/tahsid-jaman-mahid/)
