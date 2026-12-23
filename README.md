# UDS Pac-Man (streda 12:00)

Hra Pac-Man v BlueJ s knižnicou ShapesGE (`shapesGE-SK-2.1.0.jar`).

## Spustenie
1. Otvoriť priečinok v BlueJ a skompilovať (Compile).
2. Pravým klikom na triedu `Hra` → `new Hra()` (alebo spustiť `Main.main`).

## Ovládanie
- Šípky – pohyb Pac-Mana
- Medzerník – nová hra

## Triedy (podľa UML diagramu)
- `Hra` – `spustiHru()`, `skontrolujKolizie()`, `koniecHry()`, herná slučka `tik()`, ovládanie
- `Hrac` – skóre a životy (`pridajBody`, `odoberZivot`), 3 životy
- `Pacman` – poloha `x`, `y`, `smer`; `pohyb()`, `zjedzBodku()`, `zmenSmer(Smer)`, animácia z `pics/`
- `Duch` – `pohyb()` náhodne, `prenasleduj()` ide za Pac-Manom (prvý duch prenasleduje, ostatní sa túlajú)
- `Bludisko` – `mapa: int[][]`, `nacitajMapu()`, `jeStena(x, y)`, `suBodky()`
- `Bodka` – `x`, `y`, `zjedena`; `zobraz()`, `zjedz(): boolean` (10 bodov)
- `Smer` – enum `HORE`, `DOLE`, `VLAVO`, `VPRAVO`

Mapa sa kreslí z textu v `Bludisko` (`#` stena, `.` bodka, `P` Pac-Man, `D` duch, `x` prázdne).

## Git
Pracujeme na `main`. Súbory `*.class` a `*.ctxt` generuje BlueJ, sú v `.gitignore` a necommitujú sa.

## Autori
- 
