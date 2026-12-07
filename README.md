# Zentralübung Woche 09 - Wolves and Sheep

Erstelle ein Programm, in dem auf rudimentäre Art und Weise Jagen und Gejagt werden anhand von Wölfen
und Schafen simuliert wird. Die Wölfe und Schafe werden durch Kreise simuliert, die sich innerhalb des
Canvas bewegen. Wenn sie aufeinandertreffen, fresse die Wölfe die Schafe. Wölfe können verhungern,
wenn sie lange kein Schaf gerissen haben und bleiben regungslos auf dem Canvas zurück.

### Hilfsmethoden:

Kollisionserkennung:
```java
private void handleCanvasBorderCollision() {
  float currentRadius = body.getRadius();

  if (body.getXPos() - currentRadius <= 0) {
    body.setXPos(currentRadius);
    movementX *= -1;
  } else if (body.getXPos() + currentRadius >= WolvesAndSheep.CANVAS_WIDTH) {
    body.setXPos(WolvesAndSheep.CANVAS_WIDTH - currentRadius);
    movementX *= -1;
  }

  if (body.getYPos() - currentRadius <= 0) {
    body.setYPos(currentRadius);
    movementY *= -1;
  } else if (body.getYPos() + currentRadius >= WolvesAndSheep.CANVAS_HEIGHT) {
    body.setYPos(WolvesAndSheep.CANVAS_HEIGHT - currentRadius);
    movementY *= -1;
  }
}
```

**Abstandserkennung zweier Kreise:**
Um festzustellen, ob zwei Bälle kollidieren, können wir den Satz des Pythagoras verwenden. Zwei Bälle kollidieren, wenn der Abstand zwischen ihren beiden Mittelpunkten kleiner als die Summe ihrer Radien ist
Ihr Code muss also zuerst den Abstand zwischen den beiden Kreisen auf der x- und y-Achse berechnen, hier dx und dy genannt.

```java
double dx = this.getXPos() - other.getXPos();
double dy = this.getYPos() - other.getYPos();
```

Verwenden Sie nun den Satz des Pythagoras, um die Länge der Diagonalen zwischen den beiden Mittelpunkten zu berechnen:
```java
double distance = Math.sqrt(dx * dx + dy * dy);
```
Nun vergleichen Sie den Abstand distance mit der Summe der beiden Radien, und geben Sie den
entsprechenden Wahrheitswert zurück.


**Zwischenziel 1**:

Auf dem Canvas erscheinen Schafe und Wölfe. Sie starten an zufälligen Positionen, bewegen sich mit zufälligen Geschwindigkeiten und prallen vom Canvas-Rand ab.

a) Sowohl Schafe als auch Wölfe sind Tiere. Implementiere eine Klasse Animal, von der die beiden weiteren Klassen Sheep und Wolf erben.

b) Tiere haben viele gemeinsame Eigenschaften: Eine zufällige initiale Position, eine initiale Größe, eine
Farbe, eine zufällige Geschwindigkeit und einen Status um anzugeben, ob sie noch leben oder bereits
tot sind.

c) Tiere haben außerdem viele gemeinsame Fähigkeiten: Sie bewegen sich umher und prallen am Canvas-Rand ab, sie werden als Kreis gezeichnet und sie können sterben. Jedes Tier soll in der Lage sein, eine Kollision mit einem anderen Tier zu erkennen - was genau bei der Kollision passiert, soll in
den Sub-Klassen für Schaf und Wolf implementiert werden. 
Tipp: Hierfür kannst du entweder den Scope der Methode im Animal leer lassen oder die Methode im Animal als abstract definieren.

d) Ein Schaf hat neben den Tier-Eigenschaften zwei weitere Eigenschaften: Seine Farbe und seine initiale
Größe. Diese sind für alle Schafe gleich, sie verändern sich nicht.

e) Ein Wolf hat neben den Tier-Eigenschaften weitere Eigenschaften: Seine Farbe und seine initiale Größe.
Diese sind für alle Wölfe gleich, sie verändern sich nicht.

**Zwischenziel 2:**

Die Kollision der Tiere wird erkannt. Treffen zwei Schafe aufeinander, gehen sie sich
aus dem Weg. Treffen zwei Wölfe aufeinander, kommt es zum Kampf: Der größere gewinnt, der kleinere
stirbt. Trifft ein Schaf auf einen Wolf, wird das Schaf gefressen und verschwindet vom Canvas, der Wolf
wird größer.

f) Überschreibe die Methode zur Kollisionserkennung in deiner Klasse Sheep: Wenn zwei Schafe aufeinandertreffen, dann gehen sich beide aus dem Weg. Sie ändern also ihre Bewegungsrichtung in die entgegengesetzte Richtung.

g) Überschreibe die Methode zur Kollisionserkennung in deiner Klasse Wolf: Wenn ein Wolf und ein anderer Wolf aufeinandertreffen, kommt es zum Kampf, den der größere der beiden Wölfe überlebt und der kleinere nicht. Färbe hierfür den Kreis des unterlegenen Wolfes weiß und den Rand des Kreises (Border) rot. Der unterlegene Wolf kann sich daraufhin nicht mehr bewegen und interagieren. Wenn ein Wolf und ein Schaf aufeinandertreffen, frisst der Wolf das Schaf und wird größer (z.B. Radius des Kreises des Schafes auf den
Radius des Kreises des Wolfs aufaddieren).

h) Überschreibe die Methode zum Zeichnen in deiner Klasse Sheep: Wenn ein Schaf nicht mehr lebt, soll es nicht mehr auf dem Canvas erscheinen.

i) Überschreibe die Methode zum Sterben und Bewegen in der Klasse Wolf: Wenn ein Wolf nicht mehr lebt, soll sein Körper weiß gefärbt werden und einen roten Rand bekommen. Der Wolf erscheint noch auf dem Canvas, bewegt sich jedoch nicht mehr und kann nicht mehr interagieren/kollidieren.

**Zwischenziel 3**:

Wölfe werden durch Hunger kleiner und sterben, wenn sie verhungert sind. Verändere existierende Methoden oder schreibe neue Methoden für dieses Verhalten.

j) Innerhalb eines festen Zeitintervalls, werden Wölfe, die kein Schaf gerissen haben, wegen Hunger
kleiner (z.B. 10 % ihrer vorherigen Größe). Tipp: Nutze hierfür den draw-Loop, z.B.: Hat der Wolf 100
draw-Aufrufe lang nichts gerissen, wird er kleiner.

k) Wölfe, die zu lange kein Schaf gerissen haben, verhungern (z.B. Kreisradius ist kleiner als ein definierter Wert) und werden dann ebenfalls weiß gefärbt, mit einem roten Rand versehen und können sich weder bewegen noch interagieren.

**Allgemeines, Hinweise und Tipps**

* Erstelle wie beschrieben eine Klasse Animal, von der die Klassen Wolf und Sheep erben. Implementiere in der Klasse
  Animal das Verhalten, das Wolf und Sheep gemeinsam haben. Implementiere das
  Verhalten, das für Wölfe und Schafe spezifisch ist, jeweils in deren Klassen.
* Die Klasse WolvesAndSheep dient als Einstiegspunkt für dein Programm. Sie soll keine Funktionalität
  beinhalten außer: Sie sorgt dafür, dass Objekte der Klassen Wolf und Sheep beim Programm-Start
  erzeugt werden und im draw-Loop gezeichnet werden. Bei jedem draw-Aufruf werden zudem die
  Objekte aktualisiert und dabei durch einen simplen Methodenaufruf auf Kollision überprüft. Überlege
  dir eine sinnvolle Datenstruktur, um die Objekte des Programms zu verwalten. Tipp: in einem Array
  vom Typ Animal[] können Wölfe und Schafe gespeichert werden, sofern diese von Animal erben.
* Nutze getter-Methoden, um private Eigenschaften deiner Tiere auszulesen. Nutze setter-Methoden,
  um private Eigenschaften deiner Tiere von außerhalb einen neuen Wert zuzuweisen.

**Die Aufgabe ist korrekt gelöst wenn**

* Der Code funktioniert und sich ohne Fehler ausführen lässt.
* Wölfe und Schafe bewegen sich wie beschrieben innerhalb des Canvas.
* Die Kollision der Tiere wird korrekt erkannt. Das heißt wenn ein Schaf auf einen Wolf trifft wird das
  Schaf gefressen und stirbt und der Wolf wird größer. Wenn ein Wolf auf einen Wolf trifft, gewinnt der
  größere den Kampf und der kleinere stirbt.
* Ein Wolf hungert mit der Zeit (wird kleiner) und stirbt, wenn er zu klein ist.
* Das Prinzip der Vererbung wurde sinnvoll angewandt. Das Programm ist sinnvoll in eine Super-Klasse
  Animal und zwei Sub-Klassen Sheep und Wolf aufgeteilt. Methoden der Super-Klasse werden sinnvoll
  in den Sub-Klassen verwendet.